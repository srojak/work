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

import com.microsoft.sqlserver.jdbc.Geography;
import com.microsoft.sqlserver.jdbc.Geometry;

import srojak.core.Equatable;
import srojak.numerics.NullableValue;

/**
 * @author Stephen Rojak
 *
 */
public sealed interface SqlGeometry
		extends NullableValue, Equatable<SqlGeometry>
		permits SqlGeometryValue {

	Geometry value();
	
	static SqlGeometry from(Geometry value) {
		return new SqlGeometryValue(value);
	}
	
	static SqlGeometry fromNull() {
		return new SqlGeometryValue();
	}
	
	static SqlGeometry parseWellKnownText(String strWKT) {
		return SqlGeometryValue.parseWKT(strWKT);
	}
}
