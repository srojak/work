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
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

import srojak.numerics.NullableFactoryOf;
import srojak.numerics.NullableOf;

/**
 * @author Stephen
 *
 */
public class NullableGenericFactory<T>
		extends AbstractNullableObjectFactory
		implements NullableFactoryOf<T> {
	private final Function<T, NullableOf<T>> _functionValue;

	/**
	 * @param classObject
	 */
	public NullableGenericFactory(Class<?> classObject,
			Function<T, NullableOf<T>> functionValue) {
		super(classObject);
		Objects.requireNonNull(functionValue, "functionValue");
		_functionValue = functionValue;
	}
	
	@Override
	public NullableOf<T> createFrom(Optional<T> optValue) {
		Objects.requireNonNull(optValue, "optValue");
		return _functionValue.apply(optValue.orElse(null));
	}

	@Override
	public NullableOf<T> createFromValue(T objValue) {
		return _functionValue.apply(objValue);
	}

	public NullableOf<T> createFromObject(Object objValue) {
		@SuppressWarnings("unchecked")
		T value = (T) objValue;
		return _functionValue.apply(value);
	}
	
	public NullableOf<T> createFromOptional(Optional<?> optValue) {
		if (optValue.isPresent()) {
			@SuppressWarnings("unchecked")
			T value = (T) optValue.get();
			return _functionValue.apply(value);
		} else {
			return _functionValue.apply(null);
		}
	}

	@Override
	public NullableOf<T> createNull() {
		return _functionValue.apply(null);
	}
}
