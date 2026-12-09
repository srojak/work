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

/**
 * @author Stephen
 *
 */
public class FileLineReaderSessionSite 
		implements FileReaderSession {
	private final Locale _locale;
	private final Charset _charset;
	private int _nLine;

	public FileLineReaderSessionSite(Locale lcl, Charset charset) {
		Objects.requireNonNull(lcl, "lcl");
		Objects.requireNonNull(charset, "charset");
		_locale = lcl;
		_charset = charset;
		_nLine = 0;
	}
	
	@Override
	public Locale locale() {
		return _locale;
	}
	
	@Override
	public Charset charset() {
		return _charset;
	}
	
	@Override
	public int lineNumber() {
		return _nLine;
	}
	
	public void nextLine() {
		_nLine++;
	}
}
