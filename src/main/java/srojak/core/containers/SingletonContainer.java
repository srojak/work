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
package srojak.core.containers;

import java.util.LinkedList;
import java.util.Objects;

import srojak.core.SingletonReadOnly;
import srojak.core.events.StateChangeCodes;
import srojak.core.events.StateChangeEvent;
import srojak.core.events.StateChangeListener;
import srojak.core.excepts.EmptyCollectionException;
import srojak.core.logic.BooleanFlag;
import srojak.core.observe.ObservationCollector;
import srojak.core.observe.ObservationCollectorCore;

/**
 * @author Stephen Rojak
 *
 */
public class SingletonContainer<T>
		implements SingletonReadOnly<T> {
	private final LinkedList<StateChangeListener> _listenersState;
	private final BooleanFlag _fReleasing;
	private T _obj;
	
	private static ObservationCollectorCore _obsErr = ObservationCollector.create();
	
	public static ObservationCollectorCore getObservationCollector() {
		return _obsErr;
	}
	
	public SingletonContainer() {
		_listenersState = new LinkedList<StateChangeListener>();
		_fReleasing = new BooleanFlag(false);
		_obj = null;
	}
	
	@Override
	public boolean isEmpty() {
		return _obj == null;
	}
	
	@Override
	public void faultIfEmpty(String strMessage) {
		if (_obj == null) {
			if (strMessage == null || strMessage.isEmpty()) {
				strMessage = "container is empty";
			}
			throw new EmptyCollectionException(strMessage);
		}
		
	}
	
	@Override
	public T get() {
		return _obj;
	}
	
	protected void release(T obj) {
		// base class method does nothing
	}
	
	protected void receive(T objNew) {
		// base class method does nothing
	}
	
	protected void releaseCurrent() {
		if (_obj != null && !_fReleasing.isSet()) {
			_fReleasing.set();
			if (!_listenersState.isEmpty()) {
				StateChangeEvent event = new StateChangeEvent(this, StateChangeCodes.SC_SELF, false);
				_listenersState.forEach(ls -> ls.stateChanged(event));
			}
			release(_obj);
			_fReleasing.clear();
		}
	}
	
	protected synchronized void vacate(Object objClosed) {
		if (_obj == objClosed) {
			releaseCurrent();
			_obj = null;
		}
	}

	public synchronized void clear() {
		releaseCurrent();
		_obj = null;
	}
	
	public synchronized void set(T objNew) {
		Objects.requireNonNull(objNew, "objNew");
		releaseCurrent();
		receive(objNew);
		_obj = objNew;
		if (!_listenersState.isEmpty()) {
			StateChangeEvent event = new StateChangeEvent(this, StateChangeCodes.SC_SELF, true);
			_listenersState.forEach(ls -> ls.stateChanged(event));
		}
	}
	
	public synchronized T take() {
		if (_obj != null) {
			T obj = _obj;
			releaseCurrent();
			_obj = null;
			return obj;
		} else {
			return null;
		}
	}
	
	@Override
	public void addStateChangeListener(StateChangeListener listener) {
		Objects.requireNonNull(listener, "listener");
		_listenersState.add(listener);
	}

	@Override
	public void removeStateChangeListener(StateChangeListener listener) {
		Objects.requireNonNull(listener, "listener");
		_listenersState.remove(listener);
	}
}
