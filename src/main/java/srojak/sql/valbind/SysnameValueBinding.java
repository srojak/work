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
package srojak.sql.valbind;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * @author Stephen Rojak
 *
 */
public final class SysnameValueBinding
		extends AbstractJdbcVarLengthValueBinding {

	/**
	 * @param strName
	 * @param value
	 * @param maxLength
	 */
	public SysnameValueBinding(String strName, Object value) {
		super(strName, value, 128);
	}

	@Override
	protected void assignTo(PreparedStatement stmt, int ordinal) throws SQLException {
		String strValue = getValueAs();
		checkStringLength(strValue);
		stmt.setNString(ordinal, strValue);
	}

}
