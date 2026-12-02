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
package srojak.numerics.nullable;

import java.util.Objects;

import srojak.core.excepts.IncommensurableValuesException;
import srojak.core.excepts.NullValueException;
import srojak.numerics.IntValueBearing;
import srojak.numerics.NullableComparableValue;
import srojak.numerics.OrderedComparison;
import srojak.numerics.nullable.chrstcs.NullableCts;

/**
 * @author Stephen
 *
 */
public sealed class NullableSmallintValue 
		extends AbstractNullableComparableValue 
		implements NullableSmallint
		permits NullableSmallintMutableValue {
	protected short _value;

	/**
	 * Null value constructor.
	 */
	NullableSmallintValue() {
		super(true);
		_value = 0;
	}
	
	/**
	 * Value constructor.
	 * @param value Value for the object.
	 */
	NullableSmallintValue(short value) {
		super(false);
		_value = value;
	}
	
	/**
	 * Value constructor for expressions
	 * @param value {@code int} value for the object.
	 */
	NullableSmallintValue(int value) {
		super(false);
		short v = (short) value;
		if (v != value) {
            throw new ArithmeticException("smallint overflow");
		}
		_value = v;
	}
	
	/**
	 * Get the defined characteristics of the class of the object.
	 * @return An object providing the characteristics of the class of the object.
	 */
	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_SMALLINT;
	}
	
	/**
	 * Get the value of the object, if it is not {@code null}.
	 * @return the value of the object.
	 * @throws NullValueException if the object is {@code null}.
	 */
	@Override
	public short value() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _value;
	}

	/**
	 * Get the value of the object, or a default value if the object is not {@code null}.
	 * @param valueIfNull The value to return if the object is {@code null}.
	 * @return the value of the object, or the parameter value.
	 */
	@Override
	public short valueOr(short valueIfNull) {
		if (_isNull) {
			return valueIfNull;
		}
		return _value;
	}

	@Override
	public int valueAsInt() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return 0;
	}

	/**
	 * Is the value equal to another instance of a {@code NullableSmallint}?
	 * @return {@code true} if the object and other instance are not {@code null}
	 *  and both have the same value.
	 *  
	 * This will not return {@code true} if {@code obj} is the same as {@code this}
	 *  and the object is {@code null}.
	 */
	@Override
	public boolean isEqual(NullableSmallint obj) {
		if (obj == null) {
			return false;
		} else if (_isNull || obj.isNull()) {
			return false;
		} else {
			return _value == obj.value();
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
		if (other instanceof IntValueBearing other2) {
			return Integer.compare(_value, other2.valueAsInt());
		} else if (other instanceof NullableLong other2) {
			return Long.compare(_value, other2.value());
		} else {
			throw new IncommensurableValuesException(getClass(), other.getClass(), "objects cannot be compared");
		}
	}

	/**
     * Compares this object with the specified object for order.  Returns a
     * negative integer, zero, or a positive integer as this object is less
     * than, equal to, or greater than the specified object.
     * 
     * @param o The other object to which to compare.
     * @return A negative integer, zero, or a positive integer as this object
     * 	is less than, equal to, or greater than the specified object.
     * @throws NullPointerException if the specified object <i>reference</i> is {@code null}.
     * @throws NullValueException if at least one operand is {@code null}.
     * @see Comparable#compareTo(Object)
	 */
	@Override
	public int compareTo(NullableSmallint o) {
		Objects.requireNonNull(o, "o");
		if (_isNull || o.isNull()) {
			throw new NullValueException("at least one operand in comparison is null");
		} else {
			return Short.compare(_value, o.value());
		}
	}

	/**
	 * Is the value of the object equal to another value?
	 * @param value The value to test for equality.
	 * @return {@code true} if the value of the object is not null and equal to the parameter {@code value}.
	 */
	@Override
	public boolean isEqualTo(short value) {
		if (_isNull) {
			return false;
		} else {
			return _value == value;
		}
	}

	/**
	 * Compare the value of the object to another value.
	 * @param comparison The comparison to apply.
	 * @param value The value to which to compare.
	 * @return A {@code NullableBoolean} object whose value is {@code true} 
	 * 	if the value of the object is not {@code null} and the comparison is true.
	 */
	@Override
	public NullableBoolean compareTo(OrderedComparison comparison, short value) {
		Objects.requireNonNull(comparison, "comparison");
		if (_isNull) {
			return new NullableBooleanValue();
		} else {
			boolean bCompar = comparison.evaluate(Short.compare(_value, value));
			return new NullableBooleanValue(bCompar);
		}
	}

	/**
	 * Compare the value of the object to another value.
	 * @param comparison The comparison to apply.
	 * @param other The other operand to which to compare.
	 * @return A {@code NullableBoolean} object whose value is {@code true} if the value of the object is not {@code null},
	 * 	@{code other} is not {@code null} and the comparison is true.
	 */
	@Override
	public NullableBoolean compareTo(OrderedComparison comparison, NullableSmallint other) {
		Objects.requireNonNull(comparison, "comparison");
		Objects.requireNonNull(other, "other");
		if (_isNull || other.isNull()) {
			return new NullableBooleanValue();
		} else {
			boolean bCompar = comparison.evaluate(Short.compare(_value, other.value()));
			return new NullableBooleanValue(bCompar);
		}
	}
	
	protected static short safeAdd(short x, short y) {
		short r = (short) (x + y);
        if (((x ^ y) & (x ^ r)) < 0) {
            throw new ArithmeticException("smallint overflow");
        }
        return r;
	}
	
	protected static short safeSubtract(short x, short y) {
		short r = (short) (x - y);
        if (((x ^ y) & (x ^ r)) < 0) {
            throw new ArithmeticException("smallint overflow");
        }
        return r;
	}

	private static short safeMultiply(short x, short y) {
		int r = x * y;
		short s = (short) r;
		if (s != r) {
            throw new ArithmeticException("smallint overflow");
		}
		return s;
	}

	/**
	 * Add a value to the current object.
	 * @param value The value to add.
	 * @return A new object containing the sum or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint plus(short value) {
		if (_isNull) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(safeAdd(_value, value));
	}

	/**
	 * Add a value to the current object.
	 * @param operand Contains the value to add.
	 * @return A new object containing the sum or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint plus(NullableSmallint operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(safeAdd(_value, operand.value()));
	}

	/**
	 * Subtract a value from the current object.
	 * @param value The value to subtract.
	 * @return A new object containing the difference or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint minus(short value) {
		if (_isNull) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(safeSubtract(_value, value));
	}

	/**
	 * Subtract a value from the current object.
	 * @param operand Contains the value to subtract.
	 * @return A new object containing the difference or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint minus(NullableSmallint operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(safeSubtract(_value, operand.value()));
	}

	/**
	 * Subtract the current object from a value.
	 * @param value Contains the value from which to subtract.
	 * @return A new object containing the difference or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint subtractFrom(short value) {
		if (_isNull) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(safeSubtract(value, _value));
	}

	/**
	 * Multiply the current object by a value.
	 * @param value The value by which to multiply.
	 * @return A new object containing the product or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint times(short value) {
		if (_isNull) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(safeMultiply(_value, value));
	}

	/**
	 * Multiply the current object by a value.
	 * @param operand Contains the value by which to multiply.
	 * @return A new object containing the product or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint times(NullableSmallint operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(safeMultiply(_value, operand.value()));
	}

	/**
	 * Divide the current object by a value.
	 * @param value The divisor.
	 * @return A new object containing the quotient or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableSmallint dividedBy(short value) {
		if (_isNull) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue((short) (_value / value));
	}

	/**
	 * Divide the current object by a value.
	 * @param operand Contains the divisor.
	 * @return A new object containing the quotient or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableSmallint dividedBy(NullableSmallint operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(_value / operand.value());
	}

	/**
	 * Divide a value by the current object.
	 * @param value The dividend.
	 * @return A new object containing the quotient or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableSmallint dividedInto(short value) {
		if (_isNull) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(value / _value);
	}

	/**
	 * Take the remainder of division by a value.
	 * @param value The divisor.
	 * @return A new object containing the remainder or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableSmallint remainder(short value) {
		if (_isNull) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(_value % value);
	}

	/**
	 * Take the remainder of division by a value.
	 * @param operand Contains the divisor.
	 * @return A new object containing the remainder or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableSmallint remainder(NullableSmallint operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableSmallintValue();
		}
		return new NullableSmallintValue(_value % operand.value());
	}

	/**
	 * Test the masked bits in the value.
	 * @param mask The mask of bits to test.
	 * @return A {@code NullableBoolean} object whose value is {@code true} 
	 * 	if the value of the object is not {@code null} and any bit from the mask
	 * 	is non-zero in the value of the object.
	 */
	@Override
	public NullableBoolean bitTest(short mask) {
		if (_isNull) {
			return new NullableBooleanValue();
		} else {
			return new NullableBooleanValue((_value & mask) != 0);
		}
	}

	/**
	 * Take the absolute value of the current object.
	 * @return  A new object containing the absolute value or {@code null}.
	 */
	@Override
	public NullableSmallint abs() {
		if (_isNull) {
			return new NullableSmallintValue();
		} else {
			return new NullableSmallintValue(Math.abs(_value));
		}
	}

	/**
	 * Negate the current object.
	 * @return A new object containing the negated value or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallint negate() {
		if (_isNull) {
			return new NullableSmallintValue();
		} else {
			if (_value == Short.MIN_VALUE) {
	            throw new ArithmeticException("smallint overflow");				
			}
			return new NullableSmallintValue(- _value);
		}
	}

	/**
	 * Create a {@code NullableLong} object like the current object.
	 * @return A {@code NullableLong} having the properties of the current object.
	 */
	@Override
	public NullableLong toLong() {
		if (_isNull) {
			return new NullableLongValue();
		} else {
			return new NullableLongValue(_value);
		}
	}

	/**
	 * Create a {@code NullableInt} object like the current object.
	 * @return A {@code NullableInt} having the properties of the current object.
	 */
	@Override
	public NullableInt toInt() {
		if (_isNull) {
			return new NullableIntValue();
		} else {
			return new NullableIntValue(_value);
		}
	}

	/**
	 * Create a {@code NullableTinyint} object like the current object.
	 * @return A {@code NullableTinyint} having the properties of the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableTinyint toTinyint() {
		if (_isNull) {
			return new NullableTinyintValue();
		} else {
			return new NullableTinyintValue(_value);
		}
	}

	/**
	 * Create a {@code NullableSmallintMutable} object like the current object.
	 * @return A {@code NullableSmallintMutable} object starting with the properties of the current object.
	 */
	@Override
	public NullableSmallintMutable mutable() {
		if (_isNull) {
			return new NullableSmallintMutableValue();
		} else {
			return new NullableSmallintMutableValue(_value);
		}
	}

	/**
	 * Return a hash code for the object.
	 * @return A hash code for the instance.
	 * @see Integer#hashCode(int)
	 */
	@Override
	public int hashCode() {
		if (_isNull) {
			return 0;
		} else {
			return _value;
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
		} else if (obj instanceof NullableSmallint other) {
			return isEqual(other);
		} else if (obj instanceof Integer other) {
			return _value == other.intValue();
		} else {
			return false;
		}
	}

	/**
	 * Return a string representation of the current object.
	 * @return Either "null" or the string representation of the object's value.
	 */
	@Override
	public String toString() {
		if (_isNull) {
			return STR_NULL;
		} else {
			return Short.toString(_value);
		}
	}

	/**
	 * Return a string representation of the current object.
	 * @param radix The radix to use when converting the value.
	 * @return Either "null" or the string representation of the object's value
	 * 	in the given radix.
	 * @see Integer#toString(int)
	 */
	@Override
	public String toString(int radix) {
		if (_isNull) {
			return STR_NULL;
		} else {
			return Integer.toString(_value, radix);
		}
	}

	/**
	 * Clone the current object.
	 * @return another instance with the same properties as this object.
	 */
	@Override
	protected Object clone() 
			throws CloneNotSupportedException {
		if (_isNull) {
			return new NullableSmallintValue();
		} else {
			return new NullableSmallintValue(_value);
		}
	}

	/**
	 * Take the maximum value of one or more {@code NullableSmallint} objects.
	 * If any of the objects are {@code null}, the result will be {@code null}.
	 * @param first The first object to consider.
	 * @param rest Additional objects to consider.
	 * @return The resulting {@code NullableSmallint} object.
	 */
	public static NullableSmallint max(NullableSmallint first, NullableSmallint ... rest) {
		Objects.requireNonNull(first, "first");
		Objects.requireNonNull(rest, "rest");
		if (first.isNull()) {
			return new NullableSmallintValue();
		}
		short answer = first.value();
		for (NullableSmallint next : rest) {
			if (next.isNull()) {
				return new NullableSmallintValue();
			}
			short value = next.value();
			if (answer < value) {
				answer = value;
			}
		}
		return new NullableSmallintValue(answer);
	}
	
	/**
	 * Take the minimum value of one or more {@code NullableSmallint} objects.
	 * If any of the objects are {@code null}, the result will be {@code null}.
	 * @param first The first object to consider.
	 * @param rest Additional objects to consider.
	 * @return The resulting {@code NullableSmallint} object.
	 */
	public static NullableSmallint min(NullableSmallint first, NullableSmallint ... rest) {
		Objects.requireNonNull(first, "first");
		Objects.requireNonNull(rest, "rest");
		if (first.isNull()) {
			return new NullableSmallintValue();
		}
		short answer = first.value();
		for (NullableSmallint next : rest) {
			if (next.isNull()) {
				return new NullableSmallintValue();
			}
			short value = next.value();
			if (answer > value) {
				answer = value;
			}
		}
		return new NullableSmallintValue(answer);
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableSmallint}
	 *  in the given radix.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param radix The radix to be used when parsing.
	 * @return A {@code NullableSmallint} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableSmallint}
	 * @see Short#parseShort(String, int)
	 */
	static NullableSmallint parse(String strInput, int radix)
			throws NumberFormatException {
		Objects.requireNonNull(strInput, "strInput");
		if (strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL)) {
			return new NullableSmallintValue();
		} else {
			return new NullableSmallintValue(Short.parseShort(strInput, radix));
		}
	}
}
