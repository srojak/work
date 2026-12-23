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
package srojak.core.excepts;

/**
 * @author Stephen Rojak
 *
 */
public class TextLineParseException
		extends RuntimeException {
	private final int _nLine;
	
	// TODO create a formatter
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5088543979338197107L;

	/**
	 * 
	 */
	public TextLineParseException(int nLine) {
		super();
		_nLine = nLine;
	}

	/**
	 * @param message
	 */
	public TextLineParseException(int nLine, String message) {
		super(message);
		_nLine = nLine;
	}

	/**
	 * @param cause
	 */
	public TextLineParseException(int nLine, Throwable cause) {
		super(cause);
		_nLine = nLine;
	}

	/**
	 * @param message
	 * @param cause
	 */
	public TextLineParseException(int nLine, String message, Throwable cause) {
		super(message, cause);
		_nLine = nLine;
	}

	/**
	 * @param message
	 * @param cause
	 * @param enableSuppression
	 * @param writableStackTrace
	 */
	public TextLineParseException(int nLine, String message, Throwable cause, 
			boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		_nLine = nLine;
	}

	public int lineNumber() {
		return _nLine;
	}
}
