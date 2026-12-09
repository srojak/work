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
package srojak.sql;

import srojak.core.excepts.NameBearingRuntimeException;
import srojak.core.faults.ExceptionFormatter;
import srojak.core.faults.FaultMethods;

/**
 * @author Stephen Rojak
 *
 */
public class InvalidSQLIdentifierException
		extends NameBearingRuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1561734498930170923L;
	
	static {
		ExceptionFormatter formatter = new CommonExceptionFormatter(InvalidSQLIdentifierException.class);
		FaultMethods.useFormatter(formatter);
	}

	/**
	 * @param strName
	 */
	public InvalidSQLIdentifierException(String strName) {
		super(strName);
	}

	/**
	 * @param strName
	 * @param message
	 */
	public InvalidSQLIdentifierException(String strName, String message) {
		super(strName, message);
	}

	/**
	 * @param strName
	 * @param cause
	 */
	public InvalidSQLIdentifierException(String strName, Throwable cause) {
		super(strName, cause);
	}

	/**
	 * @param strName
	 * @param message
	 * @param cause
	 */
	public InvalidSQLIdentifierException(String strName, String message, Throwable cause) {
		super(strName, message, cause);
	}

	/**
	 * @param strName
	 * @param message
	 * @param cause
	 * @param enableSuppression
	 * @param writableStackTrace
	 */
	public InvalidSQLIdentifierException(String strName, String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(strName, message, cause, enableSuppression, writableStackTrace);
	}

}
