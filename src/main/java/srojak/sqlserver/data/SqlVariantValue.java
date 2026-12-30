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

import srojak.core.excepts.NullValueException;
import srojak.numerics.nullable.NullObject;
import srojak.numerics.nullable.NullablePropertyClassCts;
import srojak.numerics.nullable.NullableValueBase;
import srojak.sqlserver.impl.SqlVariantCts;

/**
 * @author Stephen
 *
 */
public final class SqlVariantValue 
		extends NullableValueBase 
		implements SqlVariant {
	private final Object _value;
	
	private static final NullablePropertyClassCts N_SQL_VARIANT
			= new SqlVariantCts();
	
	SqlVariantValue(Object objValue) {
		super(false);
		Objects.requireNonNull(objValue, "objValue");
		_value = objValue;
	}

	SqlVariantValue() {
		super(true);
		_value = null;
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return N_SQL_VARIANT;
	}

	@Override
	public Class<?> valueClass() {
		if (_value == null) {
			return NullObject.class;
		} else {
			return _value.getClass();
		}
	}

	/**
	 * Get the value of the object, if it is not {@code null}.
	 * @return the value of the object.
	 * @throws NullValueException if the object is {@code null}.
	 */
	@Override
	public Object value() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _value;
	}

	@Override
	public boolean isEqual(SqlVariant obj) {
		if (obj == null) {
			return false;
		} else if (_isNull || obj.isNull()) {
			return false;
		} else {
			return _value.equals(obj.value());
		}
	}

	/**
	 * Return a hash code for the object.
	 * @return A hash code for the instance.
	 * @see Object#hashCode()
	 */
	@Override
	public int hashCode() {
		if (_value == null) {
			return 0;
		} else {	
			return _value.hashCode();
		}
	}

	/**
	 * Test another object for equality to the current object.
	 * @return {@code true} if the other object should be considered equal.
	 *  
	 * This will not return {@code true} if {@code obj} is the same as {@code this}
	 *  and the object is {@code null}.
	 */
	@Override
	public boolean equals(Object obj) {
		if (_isNull || obj == null) {
			return false;
		} else if (obj instanceof SqlVariantValue other) {
			return isEqual(other);
		} else {
			return false;
		}
	}

	@Override
	protected Object clone() throws 
			CloneNotSupportedException {
		if (_isNull) {
			return new SqlVariantValue();
		} else {
			return new SqlVariantValue(_value);
		}
	}

	@Override
	public String toString() {
		return _isNull ? STR_NULL : _value.toString();
	}
	
	static SqlVariant fromResultSet(ResultSet rset, int columnIndex)
			throws SQLException {
		Objects.requireNonNull(rset, "rset");
		Object objValue = rset.getObject(columnIndex);
		if (rset.wasNull()) {
			return new SqlVariantValue();			
		} else {
			return new SqlVariantValue(objValue);
		}
	}
	
	static SqlVariant fromResultSet(ResultSet rset, String columnLabel)
			throws SQLException {
		Objects.requireNonNull(rset, "rset");
		Objects.requireNonNull(columnLabel, "columnLabel");
		Object objValue = rset.getObject(columnLabel);
		if (rset.wasNull()) {
			return new SqlVariantValue();			
		} else {
			return new SqlVariantValue(objValue);
		}
	}
}
