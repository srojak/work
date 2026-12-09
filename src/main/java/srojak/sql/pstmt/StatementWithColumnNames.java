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
package srojak.sql.pstmt;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Stream;

import srojak.sql.DatabaseAction;
import srojak.sql.DatabaseObject;
import srojak.sql.ValueBindingException;
import srojak.sql.names.SQLNamePart;
import srojak.sql.valbind.JdbcValueBinding;

/**
 * @author Stephen Rojak
 *
 */
public interface StatementWithColumnNames {

	DatabaseAction DBAction();
	void generateText();
	String text();
	DatabaseObject getDBObject();
	Stream<SQLNamePart> columns();
	void applyBindings(PreparedStatement stmt, List<JdbcValueBinding> listBindings)
			throws SQLException, ValueBindingException;
}
