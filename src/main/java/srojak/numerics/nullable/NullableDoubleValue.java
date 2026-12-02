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
import srojak.numerics.DoublePrecisionComparer;
import srojak.numerics.DoubleValueBearing;
import srojak.numerics.NullableComparableValue;
import srojak.numerics.OrderedComparison;
import srojak.numerics.nullable.chrstcs.NullableCts;

/**
 * @author Stephen
 *
 */
public final class NullableDoubleValue 
		extends AbstractNullableComparableValue 
		implements NullableDouble {
	private final double _value;

	/**
	 * Null value constructor.
	 */
	NullableDoubleValue() {
		super(true);
		_value = Double.NaN;
	}
	
	/**
	 * Value constructor.
	 * @param value Value for the object.
	 */
	NullableDoubleValue(double value) {
		super(false);
		_value = value;
	}
	
	/**
	 * Get the defined characteristics of the class of the object.
	 * @return An object providing the characteristics of the class of the object.
	 */
	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_DOUBLE;
	}
	/**
	 * Is the there a value for the current object, and is it NaN?
	 * @return {@code true} if the object has a value, and the value is NaN.
	 * @see Double#isNaN(double)
	 */
	@Override
	public boolean isNaN() {
		return (!_isNull && Double.isNaN(_value));
	}

	/**
	 * Is the there a value for the current object, and is it infinite?
	 * @return {@code true} if the object has a value, and the value is +/- infinity.
	 * @see Double#isInfinite(double)
	 */
	@Override
	public boolean isInfinite() {
		return (!_isNull && Double.isInfinite(_value));
	}

	/**
	 * Is the there a value for the current object, and is it finite?
	 * @return {@code true} if the object has a value, and the value is not NaN or +/- infinity.
	 */
	@Override
	public boolean isFinite() {
		if (_isNull) {
			return false;
		} else {
			return !Double.isNaN(_value) && !Double.isInfinite(_value);
		}
	}

	/**
	 * Get the value of the object, if it is not {@code null}.
	 * @return the value of the object.
	 * @throws NullValueException if the object is {@code null}.
	 */
	@Override
	public double value() {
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
	public double valueOr(double valueIfNull) {
		if (_isNull) {
			return valueIfNull;
		}
		return _value;
	}

	@Override
	public double valueAsDouble() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _value;
	}

	/**
	 * Is the value equal to another instance of a {@code NullableDouble}?
	 * @return {@code true} if the object and other instance are not {@code null}
	 *  and both have the same value.
	 *  
	 * This will not return {@code true} if {@code obj} is the same as {@code this}
	 *  and the object is {@code null}.
	 */
	@Override
	public boolean isEqual(NullableDouble obj) {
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
		if (other instanceof DoubleValueBearing other2) {
			return DoublePrecisionComparer.DEFAULT_COMPARER.compare(_value, other2.valueAsDouble());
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
	public int compareTo(NullableDouble o) {
		Objects.requireNonNull(o, "o");
		if (_isNull || o.isNull()) {
			throw new NullValueException("at least one operand in comparison is null");
		} else {
			return DoublePrecisionComparer.DEFAULT_COMPARER.compare(_value, o.value());
		}
	}

	/**
     * Compares this object with the specified object for order.  Returns a
     * negative integer, zero, or a positive integer as this object is less
     * than, equal to, or greater than the specified object.
     * 
     * @param other The other object to which to compare.
 	 * @param comparer The comparer to use.
     * @return A negative integer, zero, or a positive integer as this object
     * 	is less than, equal to, or greater than the specified object.
     * @throws NullPointerException if the specified object <i>reference</i> is {@code null}
     * 	or if the {@code comparer} is null.
     * @throws NullValueException if at least one operand is {@code null}.
     * @see Comparable#compareTo(Object)
	 */
	@Override
	public int compareTo(DoublePrecisionComparer comparer, NullableDouble other) {
		Objects.requireNonNull(comparer, "comparer");
		Objects.requireNonNull(other, "other");
		if (_isNull || other.isNull()) {
			throw new NullValueException("at least one operand in comparison is null");
		} else {
			return comparer.compare(_value, other.value());
		}
	}

	/**
	 * Is the value of the object equal to another value?
	 * @param value The value to test for equality.
	 * @return {@code true} if the value of the object is not null and equal to the parameter {@code value}.
	 */
	@Override
	public boolean isEqualTo(double value) {
		if (_isNull) {
			return false;
		} else {
			return DoublePrecisionComparer.DEFAULT_COMPARER.areEqual(_value, value);
		}
	}

	/**
	 * Is the value of the object equal to another value?
	 * @param comparer The comparer to use.
	 * @param value The value to test for equality.
	 * @return {@code true} if the value of the object is not null and equal to the parameter {@code value}.
	 */
	@Override
	public boolean isEqualTo(DoublePrecisionComparer comparer, double value) {
		Objects.requireNonNull(comparer, "comparer");
		if (_isNull) {
			return false;
		} else {
			return comparer.areEqual(_value, value);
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
	public NullableBoolean compareTo(OrderedComparison comparison, double value) {
		Objects.requireNonNull(comparison, "comparison");
		if (_isNull) {
			return new NullableBooleanValue();
		} else {
			boolean bCompar = comparison.evaluate(DoublePrecisionComparer.DEFAULT_COMPARER.compare(_value, value));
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
	public NullableBoolean compareTo(OrderedComparison comparison, NullableDouble other) {
		Objects.requireNonNull(comparison, "comparison");
		Objects.requireNonNull(other, "other");
		if (_isNull || other.isNull()) {
			return new NullableBooleanValue();
		} else {
			boolean bCompar = comparison.evaluate(DoublePrecisionComparer.DEFAULT_COMPARER.compare(_value, other.value()));
			return new NullableBooleanValue(bCompar);
		}
	}

	/**
	 * Compare the value of the object to another value.
	 * @param comparer The comparer to use.
	 * @param comparison The comparison to apply.
	 * @param value The value to which to compare.
	 * @return A {@code NullableBoolean} object whose value is {@code true} 
	 * 	if the value of the object is not {@code null} and the comparison is true.
	 */
	@Override
	public NullableBoolean compareTo(DoublePrecisionComparer comparer, OrderedComparison comparison, double value) {
		Objects.requireNonNull(comparer, "comparer");
		Objects.requireNonNull(comparison, "comparison");
		if (_isNull) {
			return new NullableBooleanValue();
		} else {
			boolean bCompar = comparison.evaluate(comparer.compare(_value, value));
			return new NullableBooleanValue(bCompar);
		}
	}

	/**
	 * Compare the value of the object to another value.
	 * @param comparer The comparer to use.
	 * @param comparison The comparison to apply.
	 * @param other The other operand to which to compare.
	 * @return A {@code NullableBoolean} object whose value is {@code true} if the value of the object is not {@code null},
	 * 	@{code other} is not {@code null} and the comparison is true.
	 */
	@Override
	public NullableBoolean compareTo(DoublePrecisionComparer comparer, OrderedComparison comparison,
			NullableDouble other) {
		Objects.requireNonNull(comparer, "comparer");
		Objects.requireNonNull(comparison, "comparison");
		Objects.requireNonNull(other, "other");
		if (_isNull || other.isNull()) {
			return new NullableBooleanValue();
		} else {
			boolean bCompar = comparison.evaluate(comparer.compare(_value, other.value()));
			return new NullableBooleanValue(bCompar);
		}
	}

	/**
	 * Add a value to the current object.
	 * @param value The value to add.
	 * @return A new object containing the sum or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble plus(double value) {
		if (_isNull) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value + value);
	}

	/**
	 * Add a value to the current object.
	 * @param operand Contains the value to add.
	 * @return A new object containing the sum or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble plus(NullableDouble operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value + operand.value());
	}

	/**
	 * Subtract a value from the current object.
	 * @param value The value to subtract.
	 * @return A new object containing the difference or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble minus(double value) {
		if (_isNull) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value - value);
	}

	/**
	 * Subtract a value from the current object.
	 * @param operand Contains the value to subtract.
	 * @return A new object containing the difference or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble minus(NullableDouble operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value - operand.value());
	}

	/**
	 * Subtract the current object from a value.
	 * @param value Contains the value from which to subtract.
	 * @return A new object containing the difference or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble subtractFrom(double value) {
		if (_isNull) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(value - _value);
	}

	/**
	 * Multiply the current object by a value.
	 * @param value The value by which to multiply.
	 * @return A new object containing the product or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble times(double value) {
		if (_isNull) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value * value);
	}

	/**
	 * Multiply the current object by a value.
	 * @param operand Contains the value by which to multiply.
	 * @return A new object containing the product or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble times(NullableDouble operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value * operand.value());
	}

	/**
	 * Divide the current object by a value.
	 * @param value The divisor.
	 * @return A new object containing the quotient or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableDouble dividedBy(double value) {
		if (_isNull) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value / value);
	}

	/**
	 * Divide the current object by a value.
	 * @param operand Contains the divisor.
	 * @return A new object containing the quotient or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableDouble dividedBy(NullableDouble operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value / operand.value());
	}

	/**
	 * Divide a value by the current object.
	 * @param value The dividend.
	 * @return A new object containing the quotient or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableDouble dividedInto(double value) {
		if (_isNull) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(value / _value);
	}

	/**
	 * Take the remainder of division by a value.
	 * @param value The divisor.
	 * @return A new object containing the remainder or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableDouble remainder(double value) {
		if (_isNull) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value % value);
	}

	/**
	 * Take the remainder of division by a value.
	 * @param operand Contains the divisor.
	 * @return A new object containing the remainder or {@code null}.
	 * @throws ArithmeticException if the divisor is zero.
	 */
	@Override
	public NullableDouble remainder(NullableDouble operand) {
		Objects.requireNonNull(operand, "operand");
		if (_isNull || operand.isNull()) {
			return new NullableDoubleValue();
		}
		return new NullableDoubleValue(_value % operand.value());
	}

	/**
	 * Take the absolute value of the current object.
	 * @return  A new object containing the absolute value or {@code null}.
	 */
	@Override
	public NullableDouble abs() {
		if (_isNull) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(Math.abs(_value));
		}
	}

	/**
	 * Negate the current object.
	 * @return A new object containing the negated value or {@code null}.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableDouble negate() {
		if (_isNull) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(- _value);
		}
	}

	/**
     * Returns the smallest (closest to negative infinity)
     *  {@code double} value that is greater than or equal to the
     *  value of the argument and is equal to a mathematical integer.
     * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
	 * 
     * @return  An object containing the smallest (closest to negative infinity)
     * 	floating-point value that is greater than or equal to
     *  the value of the argument and is equal to a mathematical integer.
     * @see Math#ceil(double)
	 */
	@Override
	public NullableDouble ceil() {
		if (_isNull) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(Math.ceil(_value));
		}
	}

	/**
     * Returns the largest (closest to positive infinity)
     * {@code double} value that is less than or equal to the
     * value of the argument and is equal to a mathematical integer.
     * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
	 * 
     * @return  An object containing the largest (closest to negative infinity)
     * 	floating-point value that is less than or equal to
     *  the value of the argument and is equal to a mathematical integer.
     * @see Math#floor(double)
	 */
	@Override
	public NullableDouble floor() {
		if (_isNull) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(Math.floor(_value));
		}
	}

	/**
     * Returns the {@code double} value that is closest in value
     * to the argument and is equal to a mathematical integer.
	 * If two {@code double} values that are mathematical integers are equally close,
	 * the result is the integer value that is even.
     * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
     *  
	 * @return An object containing the closest floating-point value
	 *  to the value of the object that is equal to a mathematical integer.
	 * @see Math#rint(double)
	 */
	@Override
	public NullableDouble round() {
		if (_isNull) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(Math.rint(_value));
		}
	}

	/**
     * Returns the closest {@code long} to the argument, with ties
     * rounding to positive infinity.
     * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
	 * 
	 * @return A {@code NullableLong} object containing the result.
	 * @see Math#round(double)
	 */
	@Override
	public NullableLong roundToLong() {
		if (_isNull) {
			return new NullableLongValue();
		} else {
			return new NullableLongValue(Math.round(_value));
		}
	}

	/**
     * Returns the closest {@code long} to the argument, with ties
     * rounding to positive infinity.
     * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
	 * 
	 * @return A {@code NullableInt} object containing the result.
	 * @see Math#round(double)
	 * @see Math#toIntExact(long)
	 */
	@Override
	public NullableInt roundtoInt() {
		if (_isNull) {
			return new NullableIntValue();
		} else {
			int value = Math.toIntExact(Math.round(_value));
			return new NullableIntValue(value);
		}
	}

	/**
     * Returns a {@code NullableDouble} containing the signum function of the value:
     * zero if the value is zero, 
     * 1.0 if the argument is greater than zero, 
     * -1.0 if the argument is less than zero.
	 * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
	 * 
	 * @return A {@code NullableDouble} containing the result.
	 * @see Math#signum(double)
	 */
	@Override
	public NullableDouble signum() {
		if (_isNull) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(Math.signum(_value));
		}
	}

	/**
	 * Returns a {@code NullableDouble} containing the magnitude of the object
	 * 	and the sign of the argument.
	 * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
     *  
	 * @param sign The parameter whose sign is to be applied.
	 * @return A {@code NullableDouble} containing the result.
	 * @see Math#copySign(double, double)
	 */
	@Override
	public NullableDouble applySign(double sign) {
		if (_isNull) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(Math.copySign(_value, sign));
		}
	}

	/**
	 * Returns the exponent from the value of the object.
	 * 
     * Adds the special case that, if the object is {@code null},
     *  the result will also be {@code null}.
	 * 
	 * @return A {@code NullableInt} object containing the result.
	 * @see Math#getExponent(double)
	 */
	@Override
	public NullableInt getExponent() {
		if (_isNull) {
			return new NullableIntValue();
		} else {
			return new NullableIntValue(Math.getExponent(_value));
		}
	}

	/**
	 * Create a {@code NullableFloat} object like the current object.
	 * @param bAllowUnderflow If {@code true}, do not check for underflow during value conversion.
	 * @return A {@code NullableFloat} having the properties of the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableFloat toFloat(boolean bAllowUnderflow) {
		if (_isNull) {
			return new NullableFloatValue();
		} else {
			return new NullableFloatValue(_value, bAllowUnderflow);
		}
	}

	/**
	 * Return a hash code for the object.
	 * @return A hash code for the instance.
	 * @see Double#hashCode(int)
	 */
	@Override
	public int hashCode() {
		if (_isNull) {
			return 0;
		} else {
			return Double.hashCode(_value);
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
		} else if (obj instanceof NullableDouble other) {
			return isEqual(other);
		} else if (obj instanceof Double other) {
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
			return Double.toString(_value);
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
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(_value);
		}
	}

	/**
	 * Take the maximum value of one or more {@code NullableDouble} objects.
	 * If any of the objects are {@code null}, the result will be {@code null}.
	 * @param comparer The comparer to use.
	 * @param first The first object to consider.
	 * @param rest Additional objects to consider.
	 * @return The resulting {@code NullableDouble} object.
	 */
	public static NullableDouble max(DoublePrecisionComparer comparer, NullableDouble first, NullableDouble ... rest) {
		Objects.requireNonNull(first, "first");
		Objects.requireNonNull(rest, "rest");
		if (first.isNull()) {
			return new NullableDoubleValue();
		}
		double answer = first.value();
		for (NullableDouble next : rest) {
			if (next.isNull()) {
				return new NullableDoubleValue();
			}
			double value = next.value();
			if (comparer.compare(answer, OrderedComparison.LT, value)) {
				answer = value;
			}
		}
		return new NullableDoubleValue(answer);
	}
	
	/**
	 * Take the minimum value of one or more {@code NullableDouble} objects.
	 * If any of the objects are {@code null}, the result will be {@code null}.
	 * @param comparer The comparer to use.
	 * @param first The first object to consider.
	 * @param rest Additional objects to consider.
	 * @return The resulting {@code NullableDouble} object.
	 */
	public static NullableDouble min(DoublePrecisionComparer comparer, NullableDouble first, NullableDouble ... rest) {
		Objects.requireNonNull(first, "first");
		Objects.requireNonNull(rest, "rest");
		if (first.isNull()) {
			return new NullableDoubleValue();
		}
		double answer = first.value();
		for (NullableDouble next : rest) {
			if (next.isNull()) {
				return new NullableDoubleValue();
			}
			double value = next.value();
			if (comparer.compare(answer, OrderedComparison.GT, value)) {
				answer = value;
			}
		}
		return new NullableDoubleValue(answer);
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableDouble}.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @return A {@code NullableDouble} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableDouble}
	 * @see Double#parseDouble(String)
	 */
	static NullableDouble parse(String strInput)
			throws NumberFormatException {
		Objects.requireNonNull(strInput, "strInput");
		if (strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL)) {
			return new NullableDoubleValue();
		} else {
			return new NullableDoubleValue(Double.parseDouble(strInput));
		}
	}
}
