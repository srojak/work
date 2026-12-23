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
package srojak.sql.mapobj.sources;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import srojak.sql.ConnectionFacade;
import srojak.sql.DataObjectException;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.pstmt.DeleteStatementAndColumns;
import srojak.sql.pstmt.InsertStatementAndColumns;
import srojak.sql.pstmt.StatementWithColumnNames;
import srojak.sql.pstmt.UpdateStatementAndColumns;

/**
 * @author Stephen Rojak
 *
 * Requires the ObjectMapping and the MappedObjectDataSource
 */
public interface ObjectDatabaseSource {

	String[] columnReferenceNames();
	SelectColumn[] columnNames();
	boolean queryRequiresPreparedStatement();
	ResultSet executeQuery(Statement stmt) 
			throws SQLException;
	boolean canInsert();
	boolean canUpdate();
	boolean canDelete();
	InsertStatementAndColumns generateInsert();
	UpdateStatementAndColumns generateUpdate();
	DeleteStatementAndColumns generateDelete();
	PreparedStatement prepareStatementFrom(ConnectionFacade connection, 
				StatementWithColumnNames genStmt)
			throws SQLException;
	<M extends MappedObject> void applyBindings(PreparedStatement stmt, 
				StatementWithColumnNames genStmt, M instance)
			throws SQLException, ValueBindingException, DataObjectException;
	<M extends MappedObject> int applyInsert(ConnectionFacade connection,
			List<M> listObjects)
		throws SQLException, ValueBindingException, DataObjectException;
	<M extends MappedObject> int applyUpdate(ConnectionFacade connection,
				List<M> listObjects)
			throws SQLException, ValueBindingException, DataObjectException;
	<M extends MappedObject> int applyUpdate(ConnectionFacade connection,
			List<M> listObjects, List<M> listUpdated)
		throws SQLException, ValueBindingException, DataObjectException;
	<M extends MappedObject> int applyDelete(ConnectionFacade connection,
			List<M> listObjects)
		throws SQLException, ValueBindingException, DataObjectException;
	<M extends MappedObject> int applyDelete(ConnectionFacade connection,
			List<M> listObjects, List<M> listDeleted)
		throws SQLException, ValueBindingException, DataObjectException;
}
