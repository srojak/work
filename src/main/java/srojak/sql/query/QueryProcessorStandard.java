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

import srojak.core.collections.OrderedLinkedList;
import srojak.core.excepts.InvalidOperationException;
import srojak.core.excepts.TextLineParseException;
import srojak.mantle.text.CommentRemover;
import srojak.mantle.text.StringWalk;
import srojak.sql.DatabaseObject;
import srojak.sql.pstmt.QueryStatementAndNamedParameters;

/**
 * @author Stephen Rojak
 *
 */
public class QueryProcessorStandard
		implements QueryProcessor {
	
	private static final CharSequence _seqLineComment = "--";
	private static final CommentRemover _removerCmts
		= new CommentRemover(_seqLineComment);
	
	public QueryProcessorStandard() {
		
	}

	@Override
	public String removeComments(String strInput) {
		return _removerCmts.removeCommentsFrom(strInput);
	}

	@Override
	public QueryBuildSession createSession(DatabaseObject objPrimary, String strAlias) {
		return new QueryBuildSession(objPrimary, strAlias);
	}

	@Override
	public String getQueryText(QueryBuildSession session) {
		Objects.requireNonNull(session, "session");
		if (session.isParameterized()) {
			throw new InvalidOperationException("session", "is a parameterized query");
		}
		return session.getQueryText();
	}

	@Override
	public QueryStatementAndNamedParameters getQueryTextAndParameters(QueryBuildSession session) {
		Objects.requireNonNull(session, "session");
		if (!session.isParameterized()) {
			throw new InvalidOperationException("session", "is not a parameterized query");
		}
		String strInput = session.getQueryText();
		OrderedLinkedList<String> listNames = new OrderedLinkedList<String>();
		String strQuery = QueryProcessingMethods.extractParameterNames(strInput, listNames);
		return new QueryStatementAndNamedParameters(strQuery, listNames);
	}

}
