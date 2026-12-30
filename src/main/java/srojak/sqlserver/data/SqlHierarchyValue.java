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
import java.util.Arrays;
import java.util.Objects;

import srojak.core.excepts.IncommensurableValuesException;
import srojak.core.excepts.NullValueException;
import srojak.numerics.NullableComparableValue;
import srojak.numerics.OrderedComparison;
import srojak.numerics.nullable.AbstractNullableComparableValue;
import srojak.numerics.nullable.NullableBoolean;
import srojak.numerics.nullable.NullablePropertyClassCts;
import srojak.sqlserver.impl.HierarchyEncoderDecoder;
import srojak.sqlserver.impl.SqlHierarchyCts;

/**
 * @author Stephen
 *
 */
public final class SqlHierarchyValue 
		extends AbstractNullableComparableValue 
		implements SqlHierarchy {
	private final String _value;
	
	private static final NullablePropertyClassCts N_HIERARCHY
		= new SqlHierarchyCts();
	
	SqlHierarchyValue(String value) {
		super(false);
		Objects.requireNonNull(value, "value");
		_value = value;
	}

	public SqlHierarchyValue() {
		super(true);
		_value = "";
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return N_HIERARCHY;
	}

	/**
	 * Get the value of the object, if it is not {@code null}.
	 * @return the value of the object.
	 * @throws NullValueException if the object is {@code null}.
	 */
	@Override
	public String value() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _value;
	}

	@Override
	public NullableBoolean compareTo(OrderedComparison comparison, SqlHierarchy other) {
		Objects.requireNonNull(comparison, "comparison");
		Objects.requireNonNull(other, "other");
		if (_isNull || other.isNull()) {
			return NullableBoolean.fromNull();
		} else {
			boolean bCompar = comparison.evaluate(_value.compareTo(other.value()));
			return NullableBoolean.from(bCompar);
		}
	}

	@Override
	public boolean isEqual(SqlHierarchy obj) {
		if (obj == null) {
			return false;
		} else if (_isNull || obj.isNull()) {
			return false;
		} else {
			return _value.equals(obj.value());
		}
	}

	@Override
	public int compareTo(SqlHierarchy o) {
		Objects.requireNonNull(o, "o");
		if (_isNull || o.isNull()) {
			throw new NullValueException("at least one operand in comparison is null");
		} else {
			return _value.compareTo(o.value());
		}
	}

	/**
     * Compares this object with the specified object for order.  Returns a
     * negative integer, zero, or a positive integer as this object is less
     * than, equal to, or greater than the specified object.
     * 
     * When this is called, the possibility of either operand being
     * {@code null} has been eliminated.
     * However, there is no assurance that {@code other} is of the same data type
     * as this object.
     * 
     * @param other The other object to which to compare.
     * @return A negative integer, zero, or a positive integer as this object
     * 	is less than, equal to, or greater than the specified object.
	 * @throws IncommensurableValuesException if this object is not of the same data type
	 * 	as {@code other}. 
	 */
	@Override
	protected int compareToNonNull(NullableComparableValue other) {
		if (other instanceof SqlHierarchy other2) {
			return _value.compareTo(other2.value());
		} else {
			throw new IncommensurableValuesException(getClass(), other.getClass(), "objects cannot be compared");
		}
	}

	/**
	 * Return a hash code for the object.
	 * @return A hash code for the instance.
	 * @see Arrays#hashCode(byte [])
	 */
	@Override
	public int hashCode() {
		return _value.hashCode();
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
		} else if (obj instanceof SqlHierarchy other) {
			return isEqual(other);
		} else {
			return false;
		}
	}

	@Override
	protected Object clone() throws 
			CloneNotSupportedException {
		if (_isNull) {
			return new SqlHierarchyValue();
		} else {
			return new SqlHierarchyValue(_value);
		}
	}

	@Override
	public String toString() {
		if (_isNull) {
			return STR_NULL;
		} else {
			return _value;
		}
	}
	
	static SqlHierarchy fromResultSet(ResultSet rset, int columnIndex)
			throws SQLException {
		Objects.requireNonNull(rset, "rset");
		byte[] value = rset.getBytes(columnIndex);
		if (rset.wasNull()) {
			return new SqlHierarchyValue();			
		} else {
			String strValue = HierarchyEncoderDecoder.toPathString(value);
			return new SqlHierarchyValue(strValue);
		}
	}
	
	static SqlHierarchy fromResultSet(ResultSet rset, String columnLabel)
			throws SQLException {
		Objects.requireNonNull(rset, "rset");
		Objects.requireNonNull(columnLabel, "columnLabel");
		byte[] value = rset.getBytes(columnLabel);
		if (rset.wasNull()) {
			return new SqlHierarchyValue();			
		} else {
			String strValue = HierarchyEncoderDecoder.toPathString(value);
			return new SqlHierarchyValue(strValue);
		}
	}
}
