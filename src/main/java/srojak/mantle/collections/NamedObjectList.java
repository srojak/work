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
package srojak.mantle.collections;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

import srojak.core.keys.ClassKey;
import srojak.core.keys.NamedCollectionEntity;

/**
 * @author Stephen
 *
 */
public interface NamedObjectList<E>
		extends NamedCollectionEntity, List<E> {

	ClassKey elementClass();
	
	default Optional<E> findFirst(Predicate<E> predicate) {
		Objects.requireNonNull(predicate, "predicate");
		return stream().filter(predicate).findFirst();
	}
	
	default List<E> where(Predicate<E> predicate) {
		Objects.requireNonNull(predicate, "predicate");
		return stream().filter(predicate).toList();
	}
}
