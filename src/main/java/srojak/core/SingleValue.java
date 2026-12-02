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
package srojak.core;

import java.util.stream.Stream;

import srojak.core.excepts.NullValueException;

/**
 * @author Stephen
 *
 */
public final class SingleValue<T> 
		implements Single<T>, CoreCommonStrings {
	private final T _value;
	
	public static final SingleValue<?> EMPTY = new SingleValue<>(null);
	
	SingleValue(T value) {
		_value = value;
	}

	@Override
	public boolean isEmpty() {
		return _value == null;
	}

	@Override
	public T get() {
		if (_value == null) {
			throw new NullValueException("value is null");
		} else {
			return _value;
		}
	}

	@Override
	public T getOrUse(T other) {
		if (_value == null) {
			return other;
		} else {
			return _value;
		}
	}

	@Override
	public Stream<T> stream() {
		if (_value == null) {
			return Stream.empty();
		} else {
			return Stream.of(_value);
		}
	}

	@Override
	public int hashCode() {
		if (_value == null) {
			return 0;
		} else {
			return _value.hashCode();
		}
	}

	@Override
	public boolean equals(Object obj) {
		// obey the rule that null != null
		if (_value == null || obj == null) {
			return false;
		} else if (this == obj) {
			return true;
		} else if (obj instanceof Single<?> other) {
			if (other.isEmpty()) {
				return false;
			} else {
				return _value.equals(other.get());
			}
		} else {
			return _value.equals(obj);
		}
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		if (_value == null) {
			return EMPTY;
		} else {
			return new SingleValue<T>(_value);
		}
	}

	@Override
	public String toString() {
		if (_value == null) {
			return STR_NULL;
		} else {
			return _value.toString();
		}
	}

}
