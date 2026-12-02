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

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

import srojak.core.Equatable;
import srojak.numerics.NullableValue;

/**
 * @author Stephen
 *
 */
public sealed interface SqlVariant 
		extends NullableValue, Equatable<SqlVariant>
		permits SqlVariantValue {

	Class<?> valueClass();
	
	Object value();
	
	static SqlVariant from(Object objValue) {
		if (objValue == null) {
			return new SqlVariantValue();
		} else {
			return new SqlVariantValue(objValue);
		}
	}
	
	static SqlVariant fromNonNull(Object objValue) {
		Objects.requireNonNull(objValue, "objValue");
		return new SqlVariantValue(objValue);
	}
	
	static SqlVariant fromNull() {
		return new SqlVariantValue();
	}
	
	static SqlVariant fromResultSet(ResultSet rset, int columnIndex)
				throws SQLException {
		return SqlVariantValue.fromResultSet(rset, columnIndex); 
	}
	
	static SqlVariant fromResultSet(ResultSet rset, String columnLabel)
				throws SQLException {
		return SqlVariantValue.fromResultSet(rset, columnLabel); 
	}
}
