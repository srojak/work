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
package srojak.sqlserver.data;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import srojak.sql.valbind.AbstractJdbcValueBinding;

/**
 * @author Stephen Rojak
 *
 */
public class SqlGeometryValueBinding
		extends AbstractJdbcValueBinding {

	/**
	 * @param strName
	 * @param value
	 */
	public SqlGeometryValueBinding(String strName, Object value) {
		super(strName, value);
	}

	@Override
	protected void assignTo(PreparedStatement stmt, int ordinal) throws SQLException {
		SqlGeometry geo = getValueAs();
		if (geo.isNull()) {
			stmt.setNull(ordinal, microsoft.sql.Types.GEOMETRY);
		} else {
			stmt.setObject(ordinal, geo, microsoft.sql.Types.GEOMETRY);
		}

	}

}
