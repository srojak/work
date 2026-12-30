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

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;

import srojak.core.observe.SourceLocation;
import srojak.mantle.OptionalName;
import srojak.sql.DatabaseAction;
import srojak.sql.DatabaseTransaction;
import srojak.sql.SQLLogger;
import srojak.sql.connect.AbstractConnectionFacade;

/**
 * @author Stephen Rojak
 *
 */
public class SQLServerConnectionFacade
		extends AbstractConnectionFacade {
	private long _idSession;
	
	private static final SQLServerTransactionCapabilities TRAN_CAPS
		= new SQLServerTransactionCapabilities();
	
	private static final String STR_SELECT_SPID = "SELECT @@SPID";
	private static final String STR_SET_CONTEXT_INFO
		= "SET CONTEXT_INFO ?";

	/**
	 * @param connect
	 */
	public SQLServerConnectionFacade(Connection connect) {
		super(connect);
		super.setTransactionCapabilities(TRAN_CAPS);
		_idSession = -1L;
	}

	@Override
	protected DatabaseTransaction createTransaction(OptionalName name) {
		return new SQLServerDatabaseTransaction(_connectBase, name, TRAN_CAPS);
	}

	@Override
	public boolean canGetSessionID() {
		return true;
	}

	@Override
	public long getSessionID() throws SQLException {
		if (_idSession < 0L) {
			try (Statement stmt = _connectBase.createStatement()) {
				SQLLogger.logSQL(SourceLocation.here(), DatabaseAction.QUERY, STR_SELECT_SPID);
				ResultSet rset = stmt.executeQuery(STR_SELECT_SPID);
				rset.next();
				_idSession = rset.getLong(1);
			}
		}
		return _idSession;
	}

	@Override
	public boolean canSetConnectionIdentifier() {
		return true;
	}

	@Override
	public void setConnectionIdentifier(String strIdentifier) throws SQLException {
		Objects.requireNonNull(strIdentifier, "strIdentifier");
		if (strIdentifier.isBlank()) {
			throw new IllegalArgumentException("strIdentifier is blank");
		}
		
		SQLLogger.logSQL(SourceLocation.here(), DatabaseAction.CONTROL, STR_SET_CONTEXT_INFO);
		try (PreparedStatement pstmt = _connectBase.prepareStatement(STR_SET_CONTEXT_INFO)) {
			byte[] bytes = strIdentifier.getBytes(StandardCharsets.UTF_16LE);
			pstmt.setBytes(1, bytes);
			pstmt.execute();
		}
	}

}
