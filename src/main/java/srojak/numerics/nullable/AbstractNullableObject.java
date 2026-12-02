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

import srojak.core.Equatable;
import srojak.core.excepts.NullValueException;
import srojak.numerics.NullableOf;

/**
 * @author Stephen
 *
 */
public abstract class AbstractNullableObject<T>
		extends NullableValueBase
		implements NullableOf<T> {
	protected final T _objValue;
	
	protected AbstractNullableObject(T objValue) {
		super(false);
		Objects.requireNonNull(objValue, "objValue");
		_objValue = objValue;
	}

	protected AbstractNullableObject() {
		super(true);
		_objValue = null;	
	}

	@Override
	public T value() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _objValue;
	}
	
	protected boolean isNonNullValueEqual(T other) {
		return _objValue.equals(other);
	}

	@Override
	public boolean isValueEqual(T other) {
		Objects.requireNonNull(other, "other");
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return isNonNullValueEqual(other);
	}

	@Override
	public NullableBoolean isNullOrEqual(NullableOf<T> other) {
		Objects.requireNonNull(other, "other");
		if (_isNull || other.isNull()) {
			return new NullableBooleanValue();
		} else {
			return new NullableBooleanValue(isNonNullValueEqual(other.value()));
		}
	}

}
