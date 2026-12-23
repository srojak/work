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
import srojak.core.excepts.TextLineParseException;
import srojak.mantle.text.CommentRemover;

/**
 * @author Stephen Rojak
 *
 */
public class QueryStatementFactory {
	
	private static final CharSequence _seqLineComment = "--";
	private static final CommentRemover _removerCmts
		= new CommentRemover(_seqLineComment);
	
	public QueryStatementFactory() {
		
	}
	
	private static boolean isIdentifierFirstCharacter(char c) {
		return c == '_' || Character.isLetter(c);
	}
	
	private static boolean isIdentifierCharacter(char c) {
		return c == '_' || Character.isLetterOrDigit(c);
	}
	
	public QueryStatementAndNamedParameters parseParameterizedQuery(String strInput) {
		Objects.requireNonNull(strInput, "strInput");
		if (strInput.isBlank()) {
			throw new IllegalArgumentException("strInput is blank");
		}
		String strPreproc = _removerCmts.removeCommentsFrom(strInput);
		OrderedLinkedList<String> listNames = new OrderedLinkedList<String>();
		StringBuilder sbQuery = new StringBuilder();
		StringBuilder sbName = null;
		int nLine = 1;
		for (int idx = 0; idx < strPreproc.length(); idx++) {
			char c = strPreproc.charAt(idx);
			if (c == '\n') {
				sbQuery.append(c);
				nLine++;
			} else if (c == '?') {
				sbQuery.append(c);
				char ci = strPreproc.charAt(++idx);
				if (isIdentifierFirstCharacter(ci)) {
					sbName = new StringBuilder();
					do {
						sbName.append(ci);
						ci = strPreproc.charAt(++idx);
						if (!isIdentifierCharacter(ci)) {
							// put it back, conceptually
							idx--;
							break;
						}
					} while (idx < strPreproc.length());
					String strName = sbName.toString();
					if (strName.equals("_")) {
						// I'm doing you a favor by excluding this
						throw new TextLineParseException(nLine, "_ is not an allowable name");
					}
					listNames.add(sbName.toString());
					sbName = null;
				} else {
					throw new TextLineParseException(nLine, "parameter has no name");
				}
			} else {
				sbQuery.append(c);
			}
		}
		return new QueryStatementAndNamedParameters(sbQuery.toString(), listNames);
	}
}
