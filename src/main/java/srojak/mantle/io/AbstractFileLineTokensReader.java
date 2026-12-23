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
package srojak.mantle.io;

import java.util.Objects;

import srojak.core.collections.OrderedLinkedList;
import srojak.core.collections.OrderedMutableList;
import srojak.core.excepts.TokenParseException;
import srojak.mantle.io.sessions.FileLineReaderSession;
import srojak.mantle.text.TextLineTokenizer;

/**
 * @author Stephen
 *
 */
public abstract class AbstractFileLineTokensReader
		extends FileLineReaderCore {
	protected final TextLineTokenizer _scanner;

	public AbstractFileLineTokensReader(TextLineTokenizer scanner) {
		super();
		Objects.requireNonNull(scanner, "scanner");
		_scanner = scanner;
	}

	@Override
	protected LineContent processLine(FileReaderSessionInfo infoSession, FileLineReaderSession session,
			String strLine) throws TokenParseException {
		OrderedMutableList<String> listTokens = new OrderedLinkedList<String>();
		_scanner.reset();
		if (_scanner.processLine(strLine, false, listTokens)) {
			return session.processLine(infoSession, listTokens);
		} else {
			return LineContent.ERROR;
		}
	}
}
