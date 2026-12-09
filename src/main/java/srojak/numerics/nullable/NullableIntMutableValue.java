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

import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Objects;

import srojak.numerics.nullable.chrstcs.NullableCts;

/**
 * @author Stephen
 *
 */
public final class NullableIntMutableValue
		extends NullableIntValue 
		implements NullableIntMutable {

	/**
	 * 
	 */
	NullableIntMutableValue() {
		super();
	}

	/**
	 * @param value
	 */
	NullableIntMutableValue(int value) {
		super(value);
	}
	
	/**
	 * Get the defined characteristics of the class of the object.
	 * @return An object providing the characteristics of the class of the object.
	 */
	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_INT_MUTABLE;
	}

	/**
	 * Increment the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableIntMutable increment() {
		if (!_isNull) {
			_value = Math.incrementExact(_value);
		}
		return this;
	}

	/**
	 * Decrement the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableIntMutable decrement() {
		if (!_isNull) {
			_value = Math.decrementExact(_value);
		}
		return this;
	}

	/**
	 * Increment the value of the object in place by a value.
	 * @param delta The value to which to increment.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableIntMutable increment(int delta) {
		if (delta <= 0) {
			throw new IllegalArgumentException("delta must be positive");
		}
		if (!_isNull) {
			_value = Math.addExact(_value, delta);
		}
		return this;
	}

	/**
	 * Decrement the value of the object in place by a value.
	 * @param delta The value to which to increment.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableIntMutable decrement(int delta) {
		if (delta <= 0) {
			throw new IllegalArgumentException("delta must be positive");
		}
		if (!_isNull) {
			_value = Math.subtractExact(_value, delta);
		}
		return this;
	}

	/**
	 * Clone the current object.
	 * @return another instance with the same properties as this object.
	 */
	@Override
	protected Object clone() 
			throws CloneNotSupportedException {
		if (_isNull) {
			return new NullableIntMutableValue();
		} else {
			return new NullableIntMutableValue(_value);
		}
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableInt}
	 *  in the given radix.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param radix The radix to be used when parsing.
	 * @return A {@code NullableInt} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableInt}
	 * @see Integer#parseInt(String, int)
	 */
	static NullableIntMutable parse(String strInput, int radix)
			throws NumberFormatException {
		Objects.requireNonNull(strInput, "strInput");
		if (strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL)) {
			return new NullableIntMutableValue();
		} else {
			return new NullableIntMutableValue(Integer.parseInt(strInput, radix));
		}
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableIntMutable}
	 *  in a specific format.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param format The {@code NumberFormat} to use when parsing.
	 * @param posParse The parse position.
	 * @return A {@code NullableIntMutable} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableIntMutable} using {@code format}.
	 * @see NumberFormat#parse(String, ParsePosition)
	 */
	static NullableIntMutable parse(String strInput, NumberFormat format, ParsePosition posParse) {
		Objects.requireNonNull(format, "format");
		Objects.requireNonNull(posParse, "posParse");
		if (NullableParseMethods.isParseInputNull(strInput)) {
			return new NullableIntMutableValue();
		} else {
			Number value = NullableParseMethods.parseNumber(int.class, strInput, format, posParse);
			return new NullableIntMutableValue(value.intValue());
		}
	}
}
