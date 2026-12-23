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
package srojak.sql.mapobj;

import srojak.core.excepts.TokenParseException;

/**
 * @author Stephen Rojak
 *
 */
public class PropertyTokenParseException
		extends TokenParseException {
	private final String _nameProperty;

	/**
	 * 
	 */
	private static final long serialVersionUID = 164499523875779724L;

	/**
	 * @param strToken
	 */
	public PropertyTokenParseException(String strProperty, String strToken) {
		super(strToken);
		_nameProperty = strProperty != null ? strProperty : "??";
	}

	/**
	 * @param strToken
	 * @param message
	 */
	public PropertyTokenParseException(String strProperty, String strToken, 
			String message) {
		super(strToken, message);
		_nameProperty = strProperty != null ? strProperty : "??";
	}

	/**
	 * @param strToken
	 * @param cause
	 */
	public PropertyTokenParseException(String strProperty, String strToken, 
			Throwable cause) {
		super(strToken, cause);
		_nameProperty = strProperty != null ? strProperty : "??";
	}

	/**
	 * @param strToken
	 * @param message
	 * @param cause
	 */
	public PropertyTokenParseException(String strProperty, String strToken, 
			String message, Throwable cause) {
		super(strToken, message, cause);
		_nameProperty = strProperty != null ? strProperty : "??";
	}

	/**
	 * @param strToken
	 * @param message
	 * @param cause
	 * @param enableSuppression
	 * @param writableStackTrace
	 */
	public PropertyTokenParseException(String strProperty, String strToken, 
			String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(strToken, message, cause, enableSuppression, writableStackTrace);
		_nameProperty = strProperty != null ? strProperty : "??";
	}

	public String propertyName() {
		return _nameProperty;
	}
}
