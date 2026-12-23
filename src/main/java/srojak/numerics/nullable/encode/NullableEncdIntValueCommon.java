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
public abstract class NullableEncdIntValueCommon 
		extends NullableValueBase 
		implements NullableEncdInt, CoreCommonStrings {
	private final EncodingStore _store;
	protected final int _valueCoded;

	protected NullableEncdIntValueCommon(EncodingStore encodings) {
		super(true);
		Objects.requireNonNull(encodings, "encodings");
		_store = encodings;
		_valueCoded = 0;
	}
	
	protected NullableEncdIntValueCommon(EncodingStore encodings, int valueCoded) {
		super(false);
		Objects.requireNonNull(encodings, "encodings");
		_store = encodings;
		_valueCoded = valueCoded;
	}
	
	<S extends EncodingStore> S getEncodingStoreAs(Class<S> classStore) {
		Objects.requireNonNull(classStore, "classStore");
		return classStore.cast(_store);
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_ENCODED_INT;
	}

	@Override
	public int valueAsInt() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _valueCoded;
	}

	@Override
	public int encodedValue() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _valueCoded;
	}

	@Override
	public boolean isEncodedValueEqualTo(int value) {
		if (_isNull) {
			return false;
		} else {
			return _valueCoded == value;
		}
	}

	@Override
	public EncodingStore getEncodingStore() {
		return _store;
	}

	@Override
	public boolean isCommensurableWith(NullableEncdInt other) {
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
	 * @see Integer#hashCode(int)
	 */
	@Override
	public int hashCode() {
		if (_isNull) {
			return 0;
		} else {
			return _valueCoded;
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
		} else if (obj instanceof NullableEncdInt other) {
			if (other.isNull()) {
				return false;
			} else if (isCommensurableWith(other)) {
				return _valueCoded == other.encodedValue();
			} else {
				return false;
			}
		} else if (obj instanceof Integer other) {
			return _valueCoded == other.intValue();
		} else {
			return false;
		}
	}
	
	protected abstract String getStringForValue(int valueCoded);

	/**
	 * Return a string representation of the current object.
	 * @return Either "null" or the string representation of the object's value.
	 */
	@Override
	public String toString() {
		if (_isNull) {
			return STR_NULL;
		} else {
			return getStringForValue(_valueCoded);
		}
	}

}
