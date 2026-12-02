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

import java.time.OffsetDateTime;
import java.util.Objects;

import com.microsoft.sqlserver.jdbc.Geography;

import srojak.core.excepts.NullValueException;
import srojak.numerics.nullable.NullablePropertyClassCts;
import srojak.numerics.nullable.NullableValueBase;

/**
 * @author Stephen
 *
 */
public final class SqlGeographyValue 
		extends NullableValueBase 
		implements SqlGeography {
	private final Geography _value;
	
	private static final NullablePropertyClassCts N_GEOGRAPHY 
			= new SqlGeographyCts();
	
	SqlGeographyValue(Geography geoValue) {
		super(false);
		Objects.requireNonNull(geoValue, "geoValue");
		_value = geoValue;
	}

	SqlGeographyValue() {
		super(true);
		_value = null;
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return N_GEOGRAPHY;
	}

	@Override
	public Geography value() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _value;
	}

	@Override
	public boolean isEqual(SqlGeography obj) {
		if (_isNull || obj.isNull()) {
			return false;
		} else if (this == obj) {
			return true;
		} else {
			return _value.equals(obj.value());
		}
	}

}
