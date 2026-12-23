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

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import srojak.core.collections.OrderedList;
import srojak.sql.ValueBindingException;
import srojak.sql.valbind.JdbcValueBinding;

/**
 * @author Stephen Rojak
 *
 */
public class QueryStatementAndNamedParameters {
	private final String _text;
	private final OrderedList<String> _listParams;
	
	public QueryStatementAndNamedParameters(String strQuery, OrderedList<String> listParameters) {
		Objects.requireNonNull(strQuery, "strQuery");
		if (strQuery.isBlank()) {
			throw new IllegalArgumentException("strQuery is blank");
		}
		Objects.requireNonNull(listParameters, "listParameters");
		_text = strQuery;
		_listParams = listParameters;
	}
	
	public String queryText() {
		return _text;
	}
	
	private void bindStatement(PreparedStatement pstmt, List<JdbcValueBinding> listBindings) 
			throws SQLException {
		int ordinal = 1;
		for (String strParam : _listParams) {
			Optional<JdbcValueBinding> optBinding = listBindings.stream()
					.filter(b -> b.isNameEqual(strParam)).findFirst();
			if (optBinding.isEmpty()) {
				throw new ValueBindingException(strParam, "parameter binding not found");
			}
			optBinding.get().setData(pstmt, ordinal++);
		}
	}
	
	public PreparedStatement prepare(Connection connect, int typeResultSet, int concurrency,
			List<JdbcValueBinding> listBindings) throws SQLException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(listBindings, "listBindings");
		PreparedStatement pstmt = connect.prepareStatement(_text, typeResultSet, concurrency);
		bindStatement(pstmt, listBindings);
		return pstmt;
	}
}
