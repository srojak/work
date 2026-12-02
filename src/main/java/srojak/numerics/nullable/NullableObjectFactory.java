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

import srojak.core.Equatable;
import srojak.numerics.NullableFactoryOf;
import srojak.numerics.NullableOf;

/**
 * @author Stephen
 *
 */
public final class NullableObjectFactory<T extends Equatable<T>>
		extends AbstractNullableObjectFactory
		implements NullableFactoryOf<T> {

	/**
	 * 
	 */
	public NullableObjectFactory(Class<?> classObject) {
		super(classObject);
	}

	@Override
	public NullableOf<T> createFromValue(T objValue) {
		return new NullableObject<T>(objValue);
	}

	@Override
	public NullableOf<T> createFrom(Optional<T> optValue) {
		Objects.requireNonNull(optValue, "optValue");
		if (optValue.isPresent()) {
			return new NullableObject<T>(optValue.get());
		} else {
			return new NullableObject<T>();
		}
	}

	@Override
	public NullableOf<T> createNull() {
		return new NullableObject<T>();
	}
}
