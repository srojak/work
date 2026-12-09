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

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;

import srojak.mantle.text.TextLineTokenizer;

/**
 * @author Stephen
 *
 */
public abstract class AbstractFileLineTokensReader
		extends FileLineReaderCore {
	protected final TextLineTokenizer _scanner;
	private final char _charComment;

	public AbstractFileLineTokensReader(TextLineTokenizer scanner, char charComment) {
		super();
		Objects.requireNonNull(scanner, "scanner");
		_scanner = scanner;
		_charComment = charComment;
	}
	
	public AbstractFileLineTokensReader(TextLineTokenizer scanner) {
		this(scanner, '#');
	}

	@Override
	protected boolean isLineComment(String strLine) {
		return strLine.charAt(0) == _charComment;
	}
}
