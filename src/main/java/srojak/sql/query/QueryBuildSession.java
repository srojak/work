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

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Stream;

import srojak.core.logic.BooleanFlag;
import srojak.sql.DatabaseObject;
import srojak.sql.InvalidSQLOperationException;
import srojak.sql.SQLCommon;
import srojak.sql.elements.FullyQualifiedColumnName;
import srojak.sql.elements.SelectColumn;

/**
 * @author Stephen Rojak
 *
 */
public class QueryBuildSession {
	private final LinkedList<SelectColumn> _listSelectColumns;
	private final LinkedList<CommonTableExpr> _listCTEs;
	private final DatabaseObject _objPrimary;
	private final String _aliasPrimary;
	private final LinkedList<QueryJoinExpr> _listJoins;
	private final LinkedList<String> _listWhere;
	private final LinkedList<FullyQualifiedColumnName> _listGroups;
	private final BooleanFlag _fParams;
	private String _having;
	private StringBuilder _sbQuery;
	
	public QueryBuildSession(DatabaseObject objPrimary, String strAlias) {
		Objects.requireNonNull(objPrimary, "objPrimary");
		SQLCommon.isValidIdentifier(strAlias);
		_objPrimary = objPrimary;
		_aliasPrimary = strAlias;
		_listSelectColumns = new LinkedList<SelectColumn>();
		_listCTEs = new LinkedList<CommonTableExpr>();
		_listJoins = new LinkedList<QueryJoinExpr>();
		_listWhere = new LinkedList<String>();
		_listGroups = new LinkedList<FullyQualifiedColumnName>();
		_fParams = new BooleanFlag(false);
		_having = "";
		_sbQuery = null;
	}
	
	public void addSelectColumn(SelectColumn column) {
		Objects.requireNonNull(column, "column");
		_listSelectColumns.add(column);
	}
	
	public void addSelectColumns(Stream<SelectColumn> streamColumns) {
		Objects.requireNonNull(streamColumns, "streamColumns");
		streamColumns.forEach(c -> _listSelectColumns.add(c));
	}
	
	public void addSelectColumnAndGroupBy(SelectColumn column) {
		Objects.requireNonNull(column, "column");
		_listSelectColumns.add(column);
		_listGroups.add(column.getQueryColumn());
	}
	
	public void addCommonTableExpr(CommonTableExpr cte) {
		Objects.requireNonNull(cte, "cte");
		_listCTEs.add(cte);
	}
	
	public void addJoinExpr(QueryJoinExpr join) {
		Objects.requireNonNull(join, "join");
		_listJoins.add(join);
	}
	
	public void addWhereExpr(String strExpr) {
		Objects.requireNonNull(strExpr, "strExpr");
		_listWhere.add(strExpr);
	}
	
	public boolean isParameterized() {
		// only valid after assemble()
		return _fParams.isSet();
	}
	
	public void assemble(SQLDialect dialect) {
		_sbQuery = new StringBuilder();
		if (!_listCTEs.isEmpty()) {
			if (!dialect.supportsCTEs()) {
				throw new InvalidSQLOperationException("CTE", "not supported");
			}
			Iterator<CommonTableExpr> iterCTE = _listCTEs.iterator();
			CommonTableExpr cte = iterCTE.next();
			_sbQuery.append("WITH ");
			cte.writeTo(dialect, _sbQuery);
			while (iterCTE.hasNext()) {
				cte = iterCTE.next();
				_sbQuery.append("\n, ");
				cte.writeTo(dialect, _sbQuery);
			}
			_sbQuery.append('\n');
		}
		_sbQuery.append("SELECT ");
		StringJoiner joinerColumns = new StringJoiner(", ");
		_listSelectColumns.stream().forEach(c -> joinerColumns.add(c.getQueryText()));
		_sbQuery.append(joinerColumns.toString());
		_sbQuery.append("\nFROM ");
		_sbQuery.append(_objPrimary.fullName());
		if (!_aliasPrimary.isBlank()) {
			_sbQuery.append(" AS ");
			_sbQuery.append(_aliasPrimary);
		}
		for (QueryJoinExpr joinExpr : _listJoins) {
			joinExpr.writeTo(dialect, _sbQuery);
		}
		if (!_listWhere.isEmpty()) {
			_sbQuery.append("\nWHERE ");
			StringJoiner joinerWhere = new StringJoiner("\n\tAND ");
			_listWhere.stream().forEach(w -> joinerWhere.add(w));
			_sbQuery.append(joinerWhere.toString());
		}
		if (!_listGroups.isEmpty()) {
			_sbQuery.append("\nGROUP BY ");
			StringJoiner joinerGroups =  new StringJoiner(", ");
			_listGroups.stream().forEach(fqcn -> joinerGroups.add(fqcn.fullName()));
			_sbQuery.append(joinerGroups.toString());
		}
		if (!_having.isEmpty()) {
			_sbQuery.append("\nHAVING ");
			_sbQuery.append(_having);
		}
		for (int idx = 0; idx < _sbQuery.length(); idx++) {
			if (_sbQuery.charAt(idx) == '?') {
				_fParams.set();
			}
		}
	}
	
	public String getQueryText() {
		if (_sbQuery == null) {
			throw new IllegalStateException("query not ready");
		}
		return _sbQuery.toString();
	}
}
