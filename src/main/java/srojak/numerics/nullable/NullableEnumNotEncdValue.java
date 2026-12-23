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
 * @author Stephen Rojak
 *
 */
public final class NullableEnumNotEncdValue<E extends Enum<E>> 
		extends AbstractNullableEnumValue<E>
		implements NullableEnumNotEncd<E> {

	/**
	 * 
	 */
	public NullableEnumNotEncdValue(Class<E> classValue) {
		super(classValue);
	}

	/**
	 * @param value
	 */
	public NullableEnumNotEncdValue(E value) {
		super(value);
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_ENUM_NOT_ENCODED;
	}
	
	public static <E extends Enum<E>> NullableEnumNotEncdValue<E> parse(Class<E> classValue, String strInput,
			boolean bReturnNullOnNoMatch) {
		Objects.requireNonNull(classValue, "classValue");
		if (isInputStringNull(strInput)) {
			return new NullableEnumNotEncdValue<E>(classValue);
		} else {
			E[] values = classValue.getEnumConstants();
			E valueMatch = null;
			for (E value : values) {
				if (strInput.equals(value.name())) {
					valueMatch = value;
					break;
				}
			}
			if (valueMatch == null) {
				if (bReturnNullOnNoMatch) {
					return new NullableEnumNotEncdValue<E>(classValue);
				} else {
					throw new IllegalArgumentException("strInput does not match any value from " 
							+ classValue.getSimpleName());
				}
			}
			return new NullableEnumNotEncdValue<E>(valueMatch);
		}
	}
}
