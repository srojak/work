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

import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * @author Stephen
 *
 */
public sealed interface Single<T>
		permits SingleValue<T> {

	boolean isEmpty();
	T get();
	T getOrUse(T other);
	Stream<T> stream();
	
	static <T> Single<T> of(T value) {
		return new SingleValue<T>(value);
	}
	
	static <T> Single<T> empty() {
		@SuppressWarnings("unchecked")
		Single<T> s = (Single<T>) SingleValue.EMPTY;
		return s;
	}
	
	static <T> Single<T> from(Optional<? extends T> optValue) {
		Objects.requireNonNull(optValue, "optValue");
		if (optValue.isEmpty()) {
			return empty();
		} else {
			return new SingleValue<T>(optValue.get());
		}
	}
	
	static <T> Single<T> first(Stream<T> stream) {
		return from(stream.findFirst());
	}
}
