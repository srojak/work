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
import java.util.Comparator;
import java.util.Objects;

/**
 * @author Stephen
 *
 */
public sealed interface NullableSmallintMutable 
		extends NullableSmallint 
		permits NullableSmallintMutableValue {


	/**
	 * Increment the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableSmallintMutable increment();
	
	/**
	 * Increment the value of the object in place by a value.
	 * @param delta The value to which to increment.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableSmallintMutable increment(short delta);
	
	/**
	 * Decrement the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableSmallintMutable decrement();
	
	/**
	 * Decrement the value of the object in place by a value.
	 * @param delta The value to which to increment.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	NullableSmallintMutable decrement(short delta);
	
	/**
	 * Return a nullable object containing a value.
	 * @param value The value to use.
	 * @return The {@code NullableSmallint} object representing the value.
	 */
	public static NullableSmallintMutable from(short value) {
		return new NullableSmallintMutableValue(value);
	}
	
	/**
	 * Convert an {@code Integer} value to a nullable object.
	 * @param value The value to use, which can be {@code null}.
	 * @return The {@code NullableSmallint} object representing the value.
	 */
	public static NullableSmallintMutable from(Short value) {
		if (value == null) {
			return new NullableSmallintMutableValue();
		} else {
			return new NullableSmallintMutableValue(value.shortValue());
		}
	}
	
	/**
	 * Create a nullable object representing {@code null}.
	 * @return The {@code NullableSmallint} object representing {@code null}.
	 */
	public static NullableSmallintMutable fromNull() {
		return new NullableSmallintMutableValue();
	}

	/**
	 * Parse a {@code String} containing a representation of a {@code NullableSmallint}
	 * 	in base 10.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @return A {@code NullableSmallintMutable} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableSmallintMutable}
	 * @see Short#parseShort(String, int)
	 */
	public static NullableSmallintMutable parse(String strInput) {
		return NullableSmallintMutableValue.parse(strInput, 10);
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableSmallint}
	 *  in the given radix.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param radix The radix to be used when parsing.
	 * @return A {@code NullableSmallintMutable} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableSmallintMutable}
	 * @see Short#parseShort(String, int)
	 */
	public static NullableSmallintMutable parse(String strInput, int radix) {
		return NullableSmallintMutableValue.parse(strInput, radix);
	}
	
	/**
	 * Parse a {@code String} containing a representation of a {@code NullableSmallintMutable} in a specific format.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param format The {@code NumberFormat} to use when parsing.
	 * @param posParse The parse position.
	 * @return A {@code NullableSmallintMutable} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
	 * @throws NumberFormatException if the input does not contain a parseable representation
	 * 	of a {@code NullableSmallintMutable} using {@code format}.
	 * @see NumberFormat#parse(String, ParsePosition)
	 */
	static NullableSmallintMutable parse(String strInput, NumberFormat format, ParsePosition posParse) {
		Objects.requireNonNull(format, "format");
		Objects.requireNonNull(posParse, "posParse");
		if (NullableParseMethods.isParseInputNull(strInput)) {
			return new NullableSmallintMutableValue();
		} else {
			Number value = NullableParseMethods.parseNumber(short.class, strInput, format, posParse);
			return new NullableSmallintMutableValue(value.shortValue());
		}
	}
}
