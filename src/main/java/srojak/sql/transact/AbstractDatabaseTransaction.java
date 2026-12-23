/**
 * Copyright © 2026 Stephen Rojak.
 * 
 * This file is part of the srojak Java portfolio.
 * 
 * The srojak Java portfolio is free software: you can redistribute it and/or modify it
 * under the terms of the GNU General Public License as published by the Free Software Foundation,
 * version 3 of the License.
 * 
 * The srojak Java portfolio is distributed in the hope that it will be useful, 
 * but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License along with this portfolio.
 * If not, see <https://www.gnu.org/licenses/>.
 */
package srojak.sql.transact;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.LinkedList;
import java.util.Objects;

import srojak.change.ObjectCapture;
import srojak.change.ObjectSnapshot;
import srojak.change.UndoAction;
import srojak.core.events.LifeCycleEvent;
import srojak.core.events.LifeCycleEventValues;
import srojak.core.events.LifeCycleListener;
import srojak.core.events.SingleEventListenerList;
import srojak.core.events.SingleEventListenerStore;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObservationCollectorCore;
import srojak.core.observe.TraceLevel;
import srojak.mantle.OptionalName;
import srojak.sql.DatabaseTransaction;
import srojak.sql.impl.TransactSaveContext;
import srojak.sql.impl.TransactionChannelLink;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractDatabaseTransaction
		implements DatabaseTransaction {
	private final TransactionChannelLink _channel;
	private final TransactionCapabilities _capabilities;
	private final LinkedList<TransactSavepoint> _stackSave;
	private final TransactionData _txnData;
	private final SingleEventListenerStore<LifeCycleListener> _listeners;
	private ObservationCollectorCore _collectObs;
	
	protected AbstractDatabaseTransaction(Connection baseConnection, OptionalName name,
			TransactionCapabilities capsTran) {
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(capsTran, "capsTran");
		_channel = new TransactionChannelLink(this, name, baseConnection);
		_capabilities = capsTran;
		_stackSave = new LinkedList<TransactSavepoint>();
		_txnData = new TransactionData();
		_listeners = new SingleEventListenerList<LifeCycleListener>();
		_collectObs = CoreObservers.OBS_NULL;
	}

	@Override
	public boolean isValid() {
		return _channel.isValid();
	}

	@Override
	public boolean isRollingBack() {
		return _channel.isRollbackOnly();
	}

	@Override
	public OptionalName getName() {
		return _channel.getName();
	}
	
	@Override
	public void setObservationCollector(ObservationCollectorCore collector) {
		Objects.requireNonNull(collector, "collector");
		_collectObs = collector;		
	}

	@Override
	public ObservationCollectorCore getObservationCollector() {
		return _collectObs;
	}
	
	protected void begin(TransactionChannel channel) throws SQLException {
		Connection connect = channel.baseConnection();
		connect.setAutoCommit(false);
	}
	
	protected void commit(TransactionChannel channel) throws SQLException {
		Connection connect = channel.baseConnection();
		connect.commit();
		connect.setAutoCommit(true);
	}
	
	protected void rollback(TransactionChannel channel) throws SQLException {
		Connection connect = channel.baseConnection();
		connect.rollback();
		connect.setAutoCommit(true);
	}
	
	protected void save(TransactionChannel channel, TransactSavepoint txnSavepoint) throws SQLException {
		Connection connect = channel.baseConnection();
		Savepoint savepoint = connect.setSavepoint(txnSavepoint.getName());
		txnSavepoint.assignSavepoint(savepoint);
	}
	
	protected void rollbackTo(TransactionChannel channel, TransactSavepoint txnSavepoint) throws SQLException {
		Connection connect = channel.baseConnection();
		connect.rollback(txnSavepoint.getSavepoint());
	}

	@Override
	public final void beginSelf() throws SQLException {
		if (_channel.hasBegun()) {
			throw new IllegalStateException("transaction " + _channel.getName() + " has already begun");
		}
		begin(_channel);
		_channel.setBegin();
	}

	@Override
	public final void commit() throws SQLException {
		_collectObs.traceEnter(TraceLevel.HIGH);
		_channel.throwIfNotValid(false);
		commit(_channel);
		_channel.invalidate();
		_stackSave.clear();
		LifeCycleEvent event = new LifeCycleEvent(this, LifeCycleEventValues.ID_TRAN_COMMIT);
		_listeners.forEach(ls -> ls.receive(event));
		_txnData.commitPending();
	}

	@Override
	public final void rollback() throws SQLException {
		_collectObs.traceEnter(TraceLevel.HIGH);
		_channel.throwIfNotValid(true);
		rollback(_channel);
		_channel.invalidate();
		_stackSave.clear();
		_txnData.rollbackToLevel(-1);
		LifeCycleEvent event = new LifeCycleEvent(this, LifeCycleEventValues.ID_TRAN_ROLLBACK);
		_listeners.forEach(ls -> ls.receive(event));
	}

	@Override
	public final void save(String strName) throws SQLException {
		if (!_capabilities.hasSavepoints()) {
			throw new UnsupportedOperationException("database does not support savepoints");
		}
		Objects.requireNonNull(strName, "strName");
		if (strName.isBlank()) {
			throw new IllegalArgumentException("strName is blank");
		}
		_collectObs.traceEnter(TraceLevel.HIGH, () -> "savepoint name \"" + strName + "\"");
		_capabilities.validateSavepointName(strName);
		_channel.throwIfNotValid(true);
		TransactSavepoint txnSavept = new TransactSavepoint(strName, _txnData.contextDepth());
		save(_channel, txnSavept);
		_stackSave.push(txnSavept);
		_txnData.openNewContext(txnSavept.level());
	}

	@Override
	public final void rollbackTo(String strName) throws SQLException {
		if (!_capabilities.hasSavepoints()) {
			throw new UnsupportedOperationException("database does not support savepoints");
		}
		Objects.requireNonNull(strName, "strName");
		_collectObs.traceEnter(TraceLevel.HIGH, () -> "rollback to savepoint \"" + strName + "\"");
		_channel.throwIfNotValid(true);
		TransactSavepoint txnSavept = null;
		for (TransactSavepoint tsp : _stackSave) {
			if (tsp.isNameEqual(strName)) {
				txnSavept = tsp;
				break;
			}
		}
		if (txnSavept == null) {
			throw new IllegalArgumentException("no savepoint named \"" + strName + "\"");
		}
		while (!_stackSave.isEmpty()) {
			TransactSavepoint tsp = _stackSave.peek();
			if (tsp == txnSavept) {
				break;
			}
			_stackSave.pop();
		}
		rollbackTo(_channel, txnSavept);
		_txnData.rollbackToLevel(txnSavept.level());
	}

	@Override
	public void takeSnapshot(ObjectCapture obj) {
		Objects.requireNonNull(obj, "obj");
		ObjectSnapshot snapshot = obj.save();
		TransactSaveContext context = _txnData.currentContext();
		context.enterSnapshot(snapshot);
	}

	@Override
	public void enterUndoOperation(UndoAction undo) {
		Objects.requireNonNull(undo, "undo");
		TransactSaveContext context = _txnData.currentContext();
		context.enterUndo(undo);
	}

	@Override
	public void close() throws Exception {
		int idEvent = LifeCycleEventValues.ID_TRAN_ROLLBACK;
		if (_channel.isValid()) {
			// never rolled back
			try {
				// the connection may not even be open any more
				rollback(_channel);
			} catch (SQLException exc) {
				idEvent = LifeCycleEventValues.ID_CLOSED;
			}
			_txnData.rollbackToLevel(-1);
		} else {
			idEvent = LifeCycleEventValues.ID_CLOSED;
		}
		LifeCycleEvent event = new LifeCycleEvent(this, idEvent);
		_listeners.forEach(ls -> ls.receive(event));
	}

	@Override
	public void addLifeCycleListener(LifeCycleListener listener) {
		_listeners.add(listener);
	}

	@Override
	public void removeLifeCycleListener(LifeCycleListener listener) {
		_listeners.remove(listener);
	}
}
