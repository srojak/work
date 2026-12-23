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
public class TokenParseException 
		extends Exception {
	private final String _token;

	/**
	 * 
	 */
	private static final long serialVersionUID = 5687612900297727286L;

	/**
	 * 
	 * @param strToken
	 */
	public TokenParseException(String strToken) {
		super();
		_token = strToken != null ? strToken : "?not given?";
	}

	/**
	 * @param strToken
	 * @param message
	 */
	public TokenParseException(String strToken, String message) {
		super(message);
		_token = strToken != null ? strToken : "?not given?";
	}

	/**
	 * @param strToken
	 * @param cause
	 */
	public TokenParseException(String strToken, Throwable cause) {
		super(cause);
		_token = strToken != null ? strToken : "?not given?";
	}

	/**
	 * @param strToken
	 * @param message
	 * @param cause
	 */
	public TokenParseException(String strToken, String message, Throwable cause) {
		super(message, cause);
		_token = strToken != null ? strToken : "?not given?";
	}

	/**
	 * @param strToken
	 * @param message
	 * @param cause
	 * @param enableSuppression
	 * @param writableStackTrace
	 */
	public TokenParseException(String strToken, String message, Throwable cause, 
			boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		_token = strToken != null ? strToken : "?not given?";
	}
	
	public String token() {
		return _token;
	}
}
