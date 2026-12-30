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
package srojak.sql.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;

import srojak.core.logic.FlagsShort;
import srojak.core.logic.FlagsShortTest;
import srojak.core.observe.SourceLocation;
import srojak.mantle.OptionalName;
import srojak.sql.DatabaseAction;
import srojak.sql.SQLLogger;
import srojak.sql.transact.AbstractDatabaseTransaction;
import srojak.sql.transact.TransactionChannel;

/**
 * @author Stephen Rojak
 *
 */
public class TransactionChannelLink
		implements TransactionChannel {
	protected final FlagsShort _flags;
	protected final OptionalName _name;
	protected final AbstractDatabaseTransaction _transaction;
	protected Connection _connectBase;
	
	public TransactionChannelLink(AbstractDatabaseTransaction transaction,
			OptionalName name, Connection connect) {
		Objects.requireNonNull(transaction, "transaction");
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(connect, "connect");
		_transaction = transaction;
		_name = name;
		_flags = new FlagsShort();
		_flags.set(FLAGS_IS_ACTIVE);
		_connectBase = connect;
	}

	@Override
	public FlagsShortTest flags() {
		return _flags;
	}

	@Override
	public boolean isValid() {
		return _flags.test(FLAGS_IS_ACTIVE);
	}

	@Override
	public boolean hasBegun() {
		return _flags.test(FLAGS_HAS_BEGUN);
	}

	@Override
	public boolean isRollbackOnly() {
		return _flags.test(FLAGS_CAN_ONLY_ROLL_BACK);
	}
	
	public void setBegin() {
		_flags.set(FLAGS_HAS_BEGUN);
	}
	
	public void setRollbackOnly() {
		_flags.set(FLAGS_CAN_ONLY_ROLL_BACK);
	}

	@Override
	public OptionalName getName() {
		return _name;
	}

	@Override
	public void throwIfNotValid(boolean bForRollback) {
		if (!isValid()) {
			throw new IllegalStateException("transaction " + _name + " is not valid");
		}
		if (!bForRollback && isRollbackOnly()) {
			throw new IllegalStateException("transaction " + _name + " can only roll back");
		}
	}

	@Override
	public void invalidate() {
		_flags.clear(FLAGS_IS_ACTIVE);
		_connectBase = null;
	}

	@Override
	public Connection baseConnection() {
		return _connectBase;
	}

	@Override
	public void ExecuteStatement(String strStatement) throws SQLException {
		if (!isValid()) {
			throw new IllegalStateException("transaction is not valid");
		}
		try (Statement stmt = _connectBase.createStatement()) {
			SQLLogger.logSQL(SourceLocation.caller(), DatabaseAction.CONTROL, strStatement);
			stmt.execute(strStatement);
		}
	}
}
