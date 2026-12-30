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
import srojak.core.excepts.TextLineParseException;
import srojak.mantle.text.StringWalk;

/**
 * @author Stephen Rojak
 *
 */
public class QueryProcessingMethods {
	
	private static boolean isIdentifierFirstCharacter(char c) {
		return c == '_' || Character.isLetter(c);
	}
	
	private static boolean isIdentifierCharacter(char c) {
		return c == '_' || Character.isLetterOrDigit(c);
	}

	public static String extractParameterNames(String strInput, OrderedLinkedList<String> listNames) {
		Objects.requireNonNull(strInput, "strInput");
		Objects.requireNonNull(listNames, "listNames");
		StringBuilder sbQuery = new StringBuilder();
		StringBuilder sbName = null;
		StringWalk sw = new StringWalk(strInput);
		boolean bExpectIdentifier = false;
		while (sw.more()) {
			char c = sw.next();
			if (bExpectIdentifier) {
				if (isIdentifierFirstCharacter(c)) {
					sbName = new StringBuilder();
					sbName.append(c);
					while (sw.more()) {
						c = sw.next();
						if (!isIdentifierCharacter(c)) {
							// put it back, conceptually
							sw.back();
							break;
						}
						sbName.append(c);
					}
					String strName = sbName.toString();
					if (strName.equals("_")) {
						// I'm doing you a favor by excluding this
						throw new TextLineParseException(sw.lineNumber(), "_ is not an allowable name");
					}
					listNames.add(sbName.toString());
					sbName = null;
					bExpectIdentifier = false;
				} else {
					throw new TextLineParseException(sw.lineNumber(), "parameter has no name");
				}
			} else if (c == '?') {
				sbQuery.append(c);
				bExpectIdentifier = true;
			} else {
				sbQuery.append(c);
			}
		}
		return sbQuery.toString();
	}
}
