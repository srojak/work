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
package srojak.numerics.nullable.encode;

import java.util.Locale;
import java.util.Objects;

import srojak.core.CoreCommonStrings;
import srojak.core.excepts.NullValueException;
import srojak.numerics.nullable.NullablePropertyClassCts;
import srojak.numerics.nullable.NullableValueBase;
import srojak.numerics.nullable.chrstcs.NullableCts;

/**
 * @author Stephen Rojak
 *
 */
public abstract class NullableEncdTextValueCommon 
		extends NullableValueBase 
		implements NullableEncdText, CoreCommonStrings {
	private final EncodingStore _store;
	protected final String _valueCoded;

	protected NullableEncdTextValueCommon(EncodingStore encodings) {
		super(true);
		Objects.requireNonNull(encodings, "encodings");
		_store = encodings;
		_valueCoded = "";
	}
	
	protected NullableEncdTextValueCommon(EncodingStore encodings, String valueCoded) {
		super(false);
		Objects.requireNonNull(encodings, "encodings");
		Objects.requireNonNull(valueCoded, "valueCoded");
		_store = encodings;
		_valueCoded = valueCoded;
	}

	@Override
	public EncodingStore getEncodingStore() {
		return _store;
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_ENCODED_TEXT;
	}

	@Override
	public String encodedValue() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _valueCoded;
	}

	@Override
	public boolean isEncodedValueEqualTo(String value) {
		if (_isNull) {
			return false;
		} else {
			// ignore case for these
			return _valueCoded.equalsIgnoreCase(value);
		}
	}

	@Override
	public boolean isCommensurableWith(NullableEncdText other) {
		Objects.requireNonNull(other, "other");
		EncodingStore storeOther = other.getEncodingStore();
		if (_store == storeOther) {
			return true;
		} else if (_store.equals(storeOther)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Return a hash code for the object.
	 * @return A hash code for the instance.
	 */
	@Override
	public int hashCode() {
		if (_isNull) {
			return 0;
		} else {
			return _valueCoded.toLowerCase(Locale.ROOT).hashCode();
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
		} else if (obj instanceof NullableEncdText other) {
			if (other.isNull()) {
				return false;
			} else if (isCommensurableWith(other)) {
				return _valueCoded.equalsIgnoreCase(other.encodedValue());
			} else {
				return false;
			}
		} else if (obj instanceof String other) {
			return _valueCoded.equalsIgnoreCase(other);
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
			return _valueCoded;
		}
	}
}
