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

/**
 * @author Stephen
 *
 */
public sealed interface NullableLongMutable 
		extends NullableLong
		permits NullableLongMutableValue {

	
	/**
	 * Increment the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableLongMutable increment();
	
	/**
	 * Increment the value of the object in place by a value.
	 * @param delta The value to which to increment.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableLongMutable increment(long delta);
	
	/**
	 * Decrement the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableLongMutable decrement();
	
	/**
	 * Decrement the value of the object in place by a value.
	 * @param delta The value to which to increment.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableLongMutable decrement(long delta);
	
	/**
	 * Return a nullable object containing a value.
	 * @param value The value to use.
	 * @return The {@code NullableLong} object representing the value.
	 */
	public static NullableLongMutable from(long value) {
		return new NullableLongMutableValue(value);
	}
	
	/**
	 * Convert an {@code Long} value to a nullable object.
	 * @param value The value to use, which can be {@code null}.
	 * @return The {@code NullableLong} object representing the value.
	 */
	public static NullableLongMutable from(Long value) {
		if (value == null) {
			return new NullableLongMutableValue();
		} else {
			return new NullableLongMutableValue(value.intValue());
		}
	}
	
	/**
	 * Create a nullable object representing {@code null}.
	 * @return The {@code NullableLong} object representing {@code null}.
	 */
	public static NullableLongMutable fromNull() {
		return new NullableLongMutableValue();
	}

	/**
	 * Parse a {@code String} containing a representation of a {@code NullableLong}
	 * 	in base 10.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @return A {@code NullableLong} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableLong}
	 * @see Long#parseLong(String, int)
	 */
	public static NullableLongMutable parse(String strInput) {
		return NullableLongMutableValue.parse(strInput, 10);
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableLong}
	 *  in the given radix.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param radix The radix to be used when parsing.
	 * @return A {@code NullableLong} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableLong}
	 * @see Long#parseLong(String, int)
	 */
	public static NullableLongMutable parse(String strInput, int radix) {
		return NullableLongMutableValue.parse(strInput, radix);
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableLongMutable} in a specific format.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param format The {@code NumberFormat} to use when parsing.
	 * @param posParse The parse position.
	 * @return A {@code NullableLongMutable} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableLongMutable} using {@code format}.
	 * @see NumberFormat#parse(String, ParsePosition)
	 */
	static NullableLongMutable parse(String strInput, NumberFormat format, ParsePosition posParse) {
		Objects.requireNonNull(format, "format");
		Objects.requireNonNull(posParse, "posParse");
		if (NullableParseMethods.isParseInputNull(strInput)) {
			return new NullableLongMutableValue();
		} else {
			Number value = NullableParseMethods.parseNumber(long.class, strInput, format, posParse);
			return new NullableLongMutableValue(value.longValue());
		}
	}
}
