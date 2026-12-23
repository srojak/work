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
package srojak.sql;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

import srojak.mantle.OptionalName;
import srojak.sql.connect.ConnectionSource;

/**
 * @author Stephen Rojak
 *
 */
public interface ConnectionFacade
		extends Connection, ConnectionStatus {
	
	boolean canGetSessionID();
	
	long getSessionID() throws SQLException;
	
	boolean canSetConnectionIdentifier();
	
	void setConnectionIdentifier(String strIdentifier)
			throws SQLException;
	
	DatabaseTransaction beginTransaction(OptionalName nameTransaction)
			throws SQLException;
	
	Optional<DatabaseTransaction> currentTransaction();

	static ConnectionFacade wrap(Connection connection) throws SQLException {
		return ConnectionSource.wrapConnection(connection);
	}
}
