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

import srojak.numerics.nullable.chrstcs.NullableCts;

/**
 * @author Stephen
 *
 */
public final class NullableSmallintMutableValue 
		extends NullableSmallintValue 
		implements NullableSmallintMutable {

	/**
	 * 
	 */
	NullableSmallintMutableValue() {
		super();
	}

	/**
	 * @param value
	 */
	NullableSmallintMutableValue(short value) {
		super(value);
	}

	/**
	 * @param value
	 */
	public NullableSmallintMutableValue(int value) {
		super(value);
	}

	/**
	 * Get the defined characteristics of the class of the object.
	 * @return An object providing the characteristics of the class of the object.
	 */
	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_SMALLINT_MUTABLE;
	}

	/**
	 * Increment the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallintMutable increment() {
		if (!_isNull) {
			if (_value == Short.MAX_VALUE) {
	            throw new ArithmeticException("smallint overflow");
			}
			_value++;
		}
		return this;
	}

	/**
	 * Decrement the value of the object in place.
	 * @return A reference to the current object.
	 * @throws ArithmeticException if the operation would overflow.
	 */
	@Override
	public NullableSmallintMutable decrement() {
		if (!_isNull) {
			if (_value == Short.MIN_VALUE) {
	            throw new ArithmeticException("smallint overflow");
			}
			_value--;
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
	public NullableSmallintMutable increment(short delta) {
		if (delta <= 0) {
			throw new IllegalArgumentException("delta must be positive");
		}
		if (!_isNull) {
			_value = safeAdd(_value, delta);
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
	public NullableSmallintMutable decrement(short delta) {
		if (delta <= 0) {
			throw new IllegalArgumentException("delta must be positive");
		}
		if (!_isNull) {
			_value = safeSubtract(_value, delta);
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
			return new NullableSmallintMutableValue();
		} else {
			return new NullableSmallintMutableValue(_value);
		}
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
	 * 	of a {@code NullableSmallint}
	 * @see Short#parseShort(String, int)
	 */
	static NullableSmallintMutable parse(String strInput, int radix)
			throws NumberFormatException {
		Objects.requireNonNull(strInput, "strInput");
		if (strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL)) {
			return new NullableSmallintMutableValue();
		} else {
			return new NullableSmallintMutableValue(Short.parseShort(strInput, radix));
		}
	}
}
