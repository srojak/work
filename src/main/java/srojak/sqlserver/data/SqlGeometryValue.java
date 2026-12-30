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

import java.util.Objects;

import com.microsoft.sqlserver.jdbc.Geometry;
import com.microsoft.sqlserver.jdbc.SQLServerException;

import srojak.core.excepts.NullValueException;
import srojak.numerics.nullable.NullablePropertyClassCts;
import srojak.numerics.nullable.NullableValueBase;
import srojak.sqlserver.impl.SqlGeometryCts;

/**
 * @author Stephen Rojak
 *
 */
public final class SqlGeometryValue 
		extends NullableValueBase 
		implements SqlGeometry {
	private final Geometry _value;
	
	private static final NullablePropertyClassCts N_GEOMETRY 
			= new SqlGeometryCts();
	
	SqlGeometryValue(Geometry geoValue) {
		super(false);
		Objects.requireNonNull(geoValue, "geoValue");
		_value = geoValue;
	}

	SqlGeometryValue() {
		super(true);
		_value = null;
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return N_GEOMETRY;
	}

	@Override
	public boolean isEqual(SqlGeometry obj) {
		if (_isNull || obj.isNull()) {
			return false;
		} else if (this == obj) {
			return true;
		} else {
			return _value.equals(obj.value());
		}
	}

	@Override
	public Geometry value() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _value;
	}

	@Override
	public int hashCode() {
		if (_isNull) {
			return 0;
		} else {
			return _value.hashCode();
		}
	}

	@Override
	public boolean equals(Object obj) {
		if (_isNull || obj == null) {
			return false;
		} else if (obj instanceof SqlGeometry other) {
			return _value.equals(other.value());
		} else if (obj instanceof Geometry other) {
			return _value.equals(other);
		} else {
			return false;
		}
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		if (_isNull) {
			return new SqlGeometryValue();
		} else {
			return new SqlGeometryValue(_value);
		}
	}

	@Override
	public String toString() {
		if (_isNull) {
			return STR_NULL;
		} else {
			return _value.asTextZM();
		}
	}

	static SqlGeometry parseWKT(String strWKT) {
		if (isInputStringNull(strWKT)) {
			return new SqlGeometryValue();
		} else {
			try {
				Geometry geo = Geometry.parse(strWKT);
				return new SqlGeometryValue(geo);
			} catch (SQLServerException exc) {
				throw new IllegalArgumentException("cannot parse input", exc);
			}
		}
	}
}
