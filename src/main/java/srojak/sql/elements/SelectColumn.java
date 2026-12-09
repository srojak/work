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
package srojak.sql.elements;

import java.util.Objects;

import srojak.sql.names.SQLNamePart;

/**
 * @author Stephen
 *
 */
public class SelectColumn {
	private final FullyQualifiedColumnName _column;
	private final SQLNamePart _alias;
	
	public SelectColumn(FullyQualifiedColumnName fqColumn, SQLNamePart alias) {
		Objects.requireNonNull(fqColumn, "fqColumn");
		Objects.requireNonNull(alias, "alias");
		_column = fqColumn;
		_alias = alias;
	}
	
	public SelectColumn(FullyQualifiedColumnName fqColumn) {
		Objects.requireNonNull(fqColumn, "fqColumn");
		_column = fqColumn;
		_alias = null;
	}
	
	public FullyQualifiedColumnName getQueryColumn() {
		return _column;
	}
	
	public String getQueryText() {
		if (_alias == null) {
			return _column.fullName();
		} else {
			return _column.fullName() + " AS " + _alias.toString();
		}
	}
}
