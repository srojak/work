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

import java.util.Objects;

import srojak.core.collections.OrderedLinkedList;
import srojak.mantle.text.CommentRemover;
import srojak.sql.query.QueryProcessingMethods;

/**
 * @author Stephen Rojak
 *
 */
public class QueryStatementFactory1 {
	
	private static final CharSequence _seqLineComment = "--";
	private static final CommentRemover _removerCmts
		= new CommentRemover(_seqLineComment);
	
	public QueryStatementFactory1() {
		
	}
	
	public QueryStatementAndNamedParameters parseParameterizedQuery(String strInput) {
		Objects.requireNonNull(strInput, "strInput");
		if (strInput.isBlank()) {
			throw new IllegalArgumentException("strInput is blank");
		}
		String strPreproc = _removerCmts.removeCommentsFrom(strInput);
		OrderedLinkedList<String> listNames = new OrderedLinkedList<String>();
		String strQuery = QueryProcessingMethods.extractParameterNames(strPreproc, listNames);
		return new QueryStatementAndNamedParameters(strQuery, listNames);
	}
}
