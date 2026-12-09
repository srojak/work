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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

import srojak.core.keys.ClassKey;
import srojak.core.keys.CollectionName;

/**
 * @author Stephen Rojak
 *
 */
public class NamedObjectArrayList<E> 
		extends ArrayList<E> 
		implements NamedObjectList<E> {
	private final CollectionName _name;
	private final ClassKey _keyClass;
		
	/**
	 * 
	 */
	private static final long serialVersionUID = -6781636379320685566L;

	/**
	 * 
	 */
	public NamedObjectArrayList(CollectionName name, Class<E> classElement) {
		super();
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(classElement, "classElement");
		_name = name;
		_keyClass = new ClassKey(classElement, true);
	}

	/**
	 * @param initialCapacity
	 */
	public NamedObjectArrayList(CollectionName name, Class<E> classElement, 
			int initialCapacity) {
		super(initialCapacity);
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(classElement, "classElement");
		_name = name;
		_keyClass = new ClassKey(classElement, true);
	}

	/**
	 * @param c
	 */
	public NamedObjectArrayList(CollectionName name, Class<E> classElement,
			Collection<? extends E> c) {
		super(c);
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(classElement, "classElement");
		_name = name;
		_keyClass = new ClassKey(classElement, true);
	}

	@Override
	public CollectionName name() {
		return _name;
	}

	@Override
	public boolean isNameEqual(CollectionName name) {
		return _name.compareTo(name) == 0;
	}

	@Override
	public ClassKey elementClass() {
		return _keyClass;
	}

}
