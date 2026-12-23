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
package srojak.sql.mapobj;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiPredicate;

import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedObjectTyped<T extends MappedObjectTyped<T>> 
		extends AbstractMappedObject 
		implements MappedObjectTyped<T> {

	/**
	 * 
	 */
	public AbstractMappedObjectTyped() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public AbstractMappedObjectTyped(ObjectMapping mapping) 
			throws MappedObjectException {
		super(mapping);
	}

	@Override
	public boolean isEqual(T obj) {
		Objects.requireNonNull(obj, "obj");
		return testEquality(obj);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		} else if (obj == null) {
			return false;
		} else if (obj instanceof AbstractMappedObject other) {
			// TODO: need a way to verify two objects are of the same mapping
			return testEquality(other);
		} else {
			return false;
		}
	}

}
