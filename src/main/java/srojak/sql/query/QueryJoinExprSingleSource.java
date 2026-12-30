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

import java.util.Objects;

import srojak.sql.DatabaseObject;
import srojak.sql.elements.SQLJoinType;

/**
 * @author Stephen Rojak
 *
 */
public class QueryJoinExprSingleSource 
		extends AbstractQueryJoinExpr {
	private final DatabaseObject _objSource;

	/**
	 * @param joinType
	 * @param strAlias
	 */
	public QueryJoinExprSingleSource(SQLJoinType joinType, DatabaseObject objSource, String strAlias) {
		super(joinType, strAlias);
		Objects.requireNonNull(objSource, "objSource");
		_objSource = objSource;
	}

	@Override
	public String joinSource() {
		return _objSource.fullName();
	}
}
