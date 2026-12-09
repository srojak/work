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
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import srojak.core.collections.OrderedArrayList;
import srojak.core.collections.OrderedList;
import srojak.core.tools.ListMethods;
import srojak.sql.DatabaseAction;
import srojak.sql.DatabaseObject;
import srojak.sql.ValueBindingException;
import srojak.sql.names.SQLNamePart;
import srojak.sql.valbind.JdbcValueBinding;

/**
 * @author Stephen Rojak
 *
 */
public class UpdateStatementAndColumns 
		extends AbstractStatementAndColumns {
	private final OrderedList<SQLNamePart> _columnsKey;
	private final OrderedList<SQLNamePart> _columnsNonKey;
	private final String _alias;

	/**
	 * @param objdb
	 */
	public UpdateStatementAndColumns(DatabaseObject updateTo, String strAlias,
			Collection<SQLNamePart> namesKey, Collection<SQLNamePart> namesNonKey) {
		super(updateTo);
		Objects.requireNonNull(strAlias, "strAlias");
		Objects.requireNonNull(namesKey, "namesKey");
		Objects.requireNonNull(namesNonKey, "namesNonKey");
		validateObjectAlias(strAlias);
		_alias = strAlias;
		_columnsKey = new OrderedArrayList<SQLNamePart>(namesKey);
		if (_columnsKey.isEmpty()) {
			throw new IllegalArgumentException("namesKey is empty");
		}
		_columnsNonKey = new OrderedArrayList<SQLNamePart>(namesNonKey);
		if (_columnsNonKey.isEmpty()) {
			throw new IllegalArgumentException("namesNonKey is empty");
		}
	}

	@Override
	public DatabaseAction DBAction() {
		return DatabaseAction.UPDATE;
	}

	@Override
	public void generateText() {
		StringBuilder sbStmt = new StringBuilder("UPDATE ");
		sbStmt.append(_alias);
		sbStmt.append("\nSET ");
		Iterator<SQLNamePart> iterator = _columnsNonKey.iterator();
		SQLNamePart name = iterator.next();
		sbStmt.append(name);
		sbStmt.append(" = ?");
		while (iterator.hasNext()) {
			name = iterator.next();
			sbStmt.append(",\n ");
			sbStmt.append(name);
			sbStmt.append(" = ?");
		}
		sbStmt.append("\nFROM ");
		sbStmt.append(getDBObject().fullName());
		sbStmt.append(' ');
		sbStmt.append(_alias);
		sbStmt.append("\nWHERE ");
		iterator = _columnsKey.iterator();
		name = iterator.next();
		sbStmt.append(name);
		while (iterator.hasNext()) {
			name = iterator.next();
			sbStmt.append("\nAND ");
			sbStmt.append(name);
			sbStmt.append(" = ?");
		}
		setStatementText(sbStmt.toString());
	}

	@Override
	public Stream<SQLNamePart> columns() {
		return Stream.concat(_columnsNonKey.stream(), _columnsKey.stream());
	}

	@Override
	public void applyBindings(PreparedStatement stmt, List<JdbcValueBinding> listBindings)
			throws SQLException, ValueBindingException {
		Objects.requireNonNull(stmt, "stmt");
		Objects.requireNonNull(listBindings, "listBindings");
		int idx = 1;
		for (SQLNamePart name : _columnsNonKey) {
			JdbcValueBinding binding 
				= ListMethods.findFirstInList(listBindings, b -> b.getName().equals(name.text()));
			if (binding == null) {
				throw new ValueBindingException(name.text(), "no matching binding");
			}
			binding.setData(stmt, idx++);
		}
		for (SQLNamePart name : _columnsKey) {
			JdbcValueBinding binding 
				= ListMethods.findFirstInList(listBindings, b -> b.getName().equals(name.text()));
			if (binding == null) {
				throw new ValueBindingException(name.text(), "no matching binding");
			}
			binding.setData(stmt, idx++);
		}
	}

}
