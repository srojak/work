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
package srojak.sql.connect;

import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Savepoint;
import java.sql.ShardingKey;
import java.sql.Statement;
import java.sql.Struct;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import java.util.concurrent.Executor;

import srojak.core.containers.SingletonContainer;
import srojak.core.events.LifeCycleEvent;
import srojak.core.events.LifeCycleListener;
import srojak.core.field.SetOnceValue;
import srojak.core.logic.FlagsInt;
import srojak.core.logic.FlagsIntTest;
import srojak.mantle.OptionalName;
import srojak.sql.ConnectionFacade;
import srojak.sql.DatabaseTransaction;
import srojak.sql.impl.TransactCapsFromMetaData;
import srojak.sql.transact.TransactionCapabilities;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractConnectionFacade 
		implements ConnectionFacade {
	protected final Connection _connectBase;
	protected final FlagsInt _flags;
	protected final SetOnceValue<TransactionCapabilities> _capsTran;
	protected final SingletonContainer<DatabaseTransaction> _txnOpen;

	/**
	 * 
	 */
	public AbstractConnectionFacade(Connection connect) {
		Objects.requireNonNull(connect, "connect");
		_connectBase = connect;
		_flags = new FlagsInt();
		_capsTran = new SetOnceValue<TransactionCapabilities>(SetOnceValue.DEFAULT);
		_txnOpen = new SingletonContainer<DatabaseTransaction>();
	}
	
	protected void setTransactionCapabilities(TransactionCapabilities capabilities) {
		Objects.requireNonNull(capabilities, "capabilities");
		_capsTran.set(capabilities);
	}

	@Override
	public FlagsIntTest flags() {
		return _flags;
	}
	
	protected abstract DatabaseTransaction createTransaction(OptionalName name);

	@Override
	public DatabaseTransaction beginTransaction(OptionalName nameTransaction) throws SQLException {
		Objects.requireNonNull(nameTransaction, "nameTransaction");
		if (_capsTran.isEmpty()) {
			DatabaseMetaData metadata = _connectBase.getMetaData();
			TransactCapsFromMetaData capabilities = new TransactCapsFromMetaData(metadata);
			_capsTran.set(capabilities);
		}
		if (!_capsTran.get().hasTransactions()) {
			throw new UnsupportedOperationException("database does not support transactions");
		}
		if (!_txnOpen.isEmpty()) {
			throw new IllegalStateException("connection has an open transaction named " + _txnOpen.get().getName());
		}
		DatabaseTransaction transaction = createTransaction(nameTransaction);
		transaction.addLifeCycleListener(new TransactionLifeCycleListener());
		transaction.beginSelf();
		_txnOpen.set(transaction);
		return transaction;
	}

	@Override
	public Optional<DatabaseTransaction> currentTransaction() {
		if (_txnOpen.isEmpty()) {
			return Optional.empty();
		} else {
			return Optional.of(_txnOpen.get());
		}
	}

	@Override
	public boolean canGetSessionID() {
		return false;
	}

	@Override
	public long getSessionID() throws SQLException {
		throw new UnsupportedOperationException("database does not provide session identifiers");		
	}

	@Override
	public boolean canSetConnectionIdentifier() {
		return false;
	}

	@Override
	public void setConnectionIdentifier(String strIdentifier) throws SQLException {
		throw new UnsupportedOperationException("database does not provide a means to set the connection identifier");		
	}

	public <T> T unwrap(Class<T> iface) throws SQLException {
		return _connectBase.unwrap(iface);
	}

	public boolean isWrapperFor(Class<?> iface) throws SQLException {
		return _connectBase.isWrapperFor(iface);
	}

	public Statement createStatement() throws SQLException {
		return _connectBase.createStatement();
	}

	public PreparedStatement prepareStatement(String sql) throws SQLException {
		return _connectBase.prepareStatement(sql);
	}

	public CallableStatement prepareCall(String sql) throws SQLException {
		return _connectBase.prepareCall(sql);
	}

	public String nativeSQL(String sql) throws SQLException {
		return _connectBase.nativeSQL(sql);
	}

	public void setAutoCommit(boolean autoCommit) throws SQLException {
		if (!autoCommit) {
			throw new UnsupportedOperationException("use database transactions");
		}
	}

	public boolean getAutoCommit() throws SQLException {
		return _connectBase.getAutoCommit();
	}

	public void commit() throws SQLException {
		throw new UnsupportedOperationException("use database transactions");
	}

	public void rollback() throws SQLException {
		throw new UnsupportedOperationException("use database transactions");
	}

	public void close() throws SQLException {
		_connectBase.close();
	}

	public boolean isClosed() throws SQLException {
		return _connectBase.isClosed();
	}

	public DatabaseMetaData getMetaData() throws SQLException {
		return _connectBase.getMetaData();
	}

	public void setReadOnly(boolean readOnly) throws SQLException {
		_connectBase.setReadOnly(readOnly);
	}

	public boolean isReadOnly() throws SQLException {
		return _connectBase.isReadOnly();
	}

	public void setCatalog(String catalog) throws SQLException {
		_connectBase.setCatalog(catalog);
	}

	public String getCatalog() throws SQLException {
		return _connectBase.getCatalog();
	}

	public void setTransactionIsolation(int level) throws SQLException {
		_connectBase.setTransactionIsolation(level);
	}

	public int getTransactionIsolation() throws SQLException {
		return _connectBase.getTransactionIsolation();
	}

	public SQLWarning getWarnings() throws SQLException {
		return _connectBase.getWarnings();
	}

	public void clearWarnings() throws SQLException {
		_connectBase.clearWarnings();
	}

	public Statement createStatement(int resultSetType, int resultSetConcurrency) throws SQLException {
		return _connectBase.createStatement(resultSetType, resultSetConcurrency);
	}

	public PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency) throws SQLException {
		return _connectBase.prepareStatement(sql, resultSetType, resultSetConcurrency);
	}

	public CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency) throws SQLException {
		return _connectBase.prepareCall(sql, resultSetType, resultSetConcurrency);
	}

	public Map<String, Class<?>> getTypeMap() throws SQLException {
		return _connectBase.getTypeMap();
	}

	public void setTypeMap(Map<String, Class<?>> map) throws SQLException {
		_connectBase.setTypeMap(map);
	}

	public void setHoldability(int holdability) throws SQLException {
		_connectBase.setHoldability(holdability);
	}

	public int getHoldability() throws SQLException {
		return _connectBase.getHoldability();
	}

	public Savepoint setSavepoint() throws SQLException {
		throw new UnsupportedOperationException("use database transactions");
	}

	public Savepoint setSavepoint(String name) throws SQLException {
		throw new UnsupportedOperationException("use database transactions");
	}

	public void rollback(Savepoint savepoint) throws SQLException {
		throw new UnsupportedOperationException("use database transactions");
	}

	public void releaseSavepoint(Savepoint savepoint) throws SQLException {
		throw new UnsupportedOperationException("use database transactions");
	}

	public Statement createStatement(int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
		return _connectBase.createStatement(resultSetType, resultSetConcurrency, resultSetHoldability);
	}

	public PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
		return _connectBase.prepareStatement(sql, resultSetType, resultSetConcurrency, resultSetHoldability);
	}

	public CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
		return _connectBase.prepareCall(sql, resultSetType, resultSetConcurrency, resultSetHoldability);
	}

	public PreparedStatement prepareStatement(String sql, int autoGeneratedKeys) throws SQLException {
		return _connectBase.prepareStatement(sql, autoGeneratedKeys);
	}

	public PreparedStatement prepareStatement(String sql, int[] columnIndexes) throws SQLException {
		return _connectBase.prepareStatement(sql, columnIndexes);
	}

	public PreparedStatement prepareStatement(String sql, String[] columnNames) throws SQLException {
		return _connectBase.prepareStatement(sql, columnNames);
	}

	public Clob createClob() throws SQLException {
		return _connectBase.createClob();
	}

	public Blob createBlob() throws SQLException {
		return _connectBase.createBlob();
	}

	public NClob createNClob() throws SQLException {
		return _connectBase.createNClob();
	}

	public SQLXML createSQLXML() throws SQLException {
		return _connectBase.createSQLXML();
	}

	public boolean isValid(int timeout) throws SQLException {
		return _connectBase.isValid(timeout);
	}

	public void setClientInfo(String name, String value) throws SQLClientInfoException {
		_connectBase.setClientInfo(name, value);
	}

	public void setClientInfo(Properties properties) throws SQLClientInfoException {
		_connectBase.setClientInfo(properties);
	}

	public String getClientInfo(String name) throws SQLException {
		return _connectBase.getClientInfo(name);
	}

	public Properties getClientInfo() throws SQLException {
		return _connectBase.getClientInfo();
	}

	public Array createArrayOf(String typeName, Object[] elements) throws SQLException {
		return _connectBase.createArrayOf(typeName, elements);
	}

	public Struct createStruct(String typeName, Object[] attributes) throws SQLException {
		return _connectBase.createStruct(typeName, attributes);
	}

	public void setSchema(String schema) throws SQLException {
		_connectBase.setSchema(schema);
	}

	public String getSchema() throws SQLException {
		return _connectBase.getSchema();
	}

	public void abort(Executor executor) throws SQLException {
		_connectBase.abort(executor);
	}

	public void setNetworkTimeout(Executor executor, int milliseconds) throws SQLException {
		_connectBase.setNetworkTimeout(executor, milliseconds);
	}

	public int getNetworkTimeout() throws SQLException {
		return _connectBase.getNetworkTimeout();
	}

	public void beginRequest() throws SQLException {
		_connectBase.beginRequest();
	}

	public void endRequest() throws SQLException {
		_connectBase.endRequest();
	}

	public boolean setShardingKeyIfValid(ShardingKey shardingKey, ShardingKey superShardingKey, int timeout) throws SQLException {
		return _connectBase.setShardingKeyIfValid(shardingKey, superShardingKey, timeout);
	}

	public boolean setShardingKeyIfValid(ShardingKey shardingKey, int timeout) throws SQLException {
		return _connectBase.setShardingKeyIfValid(shardingKey, timeout);
	}

	public void setShardingKey(ShardingKey shardingKey, ShardingKey superShardingKey) throws SQLException {
		_connectBase.setShardingKey(shardingKey, superShardingKey);
	}

	public void setShardingKey(ShardingKey shardingKey) throws SQLException {
		_connectBase.setShardingKey(shardingKey);
	}

	private class TransactionLifeCycleListener
			implements LifeCycleListener {

		@Override
		public void receive(LifeCycleEvent event) {
			if (!_txnOpen.isEmpty()) {
				if (event.getSource() == _txnOpen.get()) {
					_txnOpen.clear();
				}
			}			
		}
		
	}
}