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

import srojak.sql.InvalidSQLOperationException;
import srojak.sql.SQLCommon;
import srojak.sql.elements.SQLJoinType;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractQueryJoinExpr 
		implements QueryJoinExpr {
	protected final SQLJoinType _joinType;
	protected final String _alias;
	protected final LinkedList<String> _listExprs;
	
	protected AbstractQueryJoinExpr(SQLJoinType joinType, String strAlias) {
		Objects.requireNonNull(joinType, "joinType");
		SQLCommon.validateIdentifier(strAlias);
		_joinType = joinType;
		_alias = strAlias;
		_listExprs = new LinkedList<String>();
	}

	@Override
	public SQLJoinType joinType() {
		return _joinType;
	}

	@Override
	public abstract String joinSource();

	@Override
	public String joinAlias() {
		return _alias;
	}

	@Override
	public Stream<String> conditions() {
		return _listExprs.stream();
	}
	
	public void addCondition(String strExpr) {
		Objects.requireNonNull(strExpr, "strExpr");
		_listExprs.add(strExpr);
	}

	@Override
	public void writeTo(SQLDialect dialect, StringBuilder sb) {
		sb.append('\n');
		sb.append(dialect.textFor(_joinType));
		sb.append(' ');
		sb.append(joinSource());
		sb.append(" AS ");
		sb.append(_alias);
		if (_joinType.usesConditions()) {
			if (_listExprs.isEmpty()) {
				throw new InvalidSQLOperationException(_alias, "no join conditions given");
			}
			sb.append("\n\tON ");
			StringJoiner joiner = new StringJoiner("\n\tAND ");
			for (String strExpr : _listExprs) {
				joiner.add(strExpr);
			}
			sb.append(joiner.toString());
		}
	}
}
