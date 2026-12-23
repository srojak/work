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
package srojak.sqlserver.impl;

import java.sql.Connection;
import java.sql.SQLException;

import srojak.mantle.OptionalName;
import srojak.sql.transact.AbstractDatabaseTransaction;
import srojak.sql.transact.TransactSavepoint;
import srojak.sql.transact.TransactionCapabilities;
import srojak.sql.transact.TransactionChannel;

/**
 * @author Stephen Rojak
 *
 */
public class SQLServerDatabaseTransaction
		extends AbstractDatabaseTransaction {
	
	private static final String BEGIN_TRAN = "BEGIN TRAN ";
	private static final String COMMIT = "COMMIT";
	private static final String ROLLBACK = "ROLLBACK";
	private static final String SAVE = "SAVE TRAN ";
	private static final String TRAN = " TRAN ";
	

	/**
	 * @param baseConnection
	 * @param name
	 * @param capsTran
	 */
	public SQLServerDatabaseTransaction(Connection baseConnection, OptionalName name,
			TransactionCapabilities capsTran) {
		super(baseConnection, name, capsTran);
	}


	@Override
	protected void begin(TransactionChannel channel) throws SQLException {
		OptionalName name = channel.getName();
		StringBuilder sbText = new StringBuilder(BEGIN_TRAN);
		if (name.isNamed()) {
			sbText.append(name.getName());
		}
		channel.ExecuteStatement(sbText.toString());
	}


	@Override
	protected void commit(TransactionChannel channel) throws SQLException {
		channel.ExecuteStatement(COMMIT);
	}


	@Override
	protected void rollback(TransactionChannel channel) throws SQLException {
		channel.ExecuteStatement(ROLLBACK);
	}


	@Override
	protected void save(TransactionChannel channel, TransactSavepoint txnSavepoint) throws SQLException {
		channel.ExecuteStatement(SAVE + txnSavepoint.getName());
	}


	@Override
	protected void rollbackTo(TransactionChannel channel, TransactSavepoint txnSavepoint) throws SQLException {
		channel.ExecuteStatement(ROLLBACK + TRAN + txnSavepoint.getName());
	}

}
