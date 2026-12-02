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
package srojak.sql.mapobj.collections;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;

import srojak.core.keys.ClassKey;
import srojak.core.keys.CollectionName;
import srojak.sql.mapobj.InvalidMappedObjectException;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectFactory;
import srojak.sql.mapobj.MappedObjectFactorySite;
import srojak.sql.mapobj.MappedObjectTyped;

/**
 * @author Stephen
 *
 */
public class NamedMappedFactoryLinkedList<M extends MappedObjectTyped<M>> 
		extends LinkedList<M> 
		implements NamedMappedObjectFactoryList<M> {
	private final CollectionName _name;
	private final MappedObjectFactory<M> _factory;
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6801899187102341776L;

	/**
	 * 
	 */
	public NamedMappedFactoryLinkedList(CollectionName name, Class<M> classElement) {
		super();
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(classElement, "classElement");
		_name = name;
		_factory = new MappedObjectFactorySite<M>(classElement);
		try {
			_factory.initialize();
		} catch (MappedObjectException e) {
			throw new InvalidMappedObjectException(classElement, "cannot initialize factory", e);
		}
	}

	/**
	 * @param c
	 */
	public NamedMappedFactoryLinkedList(CollectionName name, Class<M> classElement, Collection<? extends M> c) {
		super(c);
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(classElement, "classElement");
		_name = name;
		_factory = new MappedObjectFactorySite<M>(classElement);
		try {
			_factory.initialize();
		} catch (MappedObjectException e) {
			throw new InvalidMappedObjectException(classElement, "cannot initialize factory", e);
		}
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
		return _factory.makesClass();
	}

	@Override
	public MappedObjectFactory<M> factory() {
		return _factory;
	}
}
