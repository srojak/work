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
package srojak.sql.query;

import java.util.LinkedList;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Stream;

import srojak.sql.SQLCommon;
import srojak.sql.names.SQLNamePart;

/**
 * @author Stephen Rojak
 *
 */
public class CommonTableExprDirect
		implements CommonTableExpr {
	private final String _alias;
	private final String _body;
	private final LinkedList<SQLNamePart> _listColumns;
	
	public CommonTableExprDirect(String strAlias, String strBody) {
		SQLCommon.validateIdentifier(strAlias);
		Objects.requireNonNull(strBody, "strBody");
		if (strBody.isBlank()) {
			throw new IllegalArgumentException("strBody is blank");
		}
		_alias = strAlias;
		_body = strBody;
		_listColumns = new LinkedList<SQLNamePart>();
	}
	
	public void addColumn(SQLNamePart nameColumn) {
		Objects.requireNonNull(nameColumn, "nameColumn");
		_listColumns.add(nameColumn);
	}

	@Override
	public String alias() {
		return _alias;
	}

	@Override
	public boolean hasExplicitColumns() {
		return !_listColumns.isEmpty();
	}

	@Override
	public Stream<SQLNamePart> columns() {
		return _listColumns.stream();
	}

	@Override
	public void writeTo(SQLDialect dialect, StringBuilder sb) {
		// the caller is responsible for connecting CTEs
		sb.append(_alias);
		if (!_listColumns.isEmpty()) {
			StringJoiner joiner = new StringJoiner(", ", " (", ")");
			for (SQLNamePart nameColumn : _listColumns) {
				joiner.add(nameColumn.toString());
			}
			sb.append(joiner.toString());
		}
		sb.append("\nAS (\n");
		sb.append(_body);
		sb.append("\n)");
	}
}
