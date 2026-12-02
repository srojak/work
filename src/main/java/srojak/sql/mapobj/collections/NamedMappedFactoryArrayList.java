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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

import srojak.core.keys.ClassKey;
import srojak.core.keys.CollectionName;
import srojak.mantle.collections.NamedObjectList;
import srojak.sql.mapobj.MappedObjectFactory;
import srojak.sql.mapobj.MappedObjectFactorySite;
import srojak.sql.mapobj.MappedObjectTyped;

/**
 * @author Stephen
 *
 */
public class NamedMappedFactoryArrayList<M extends MappedObjectTyped<M>> 
		extends ArrayList<M> 
		implements NamedMappedObjectFactoryList<M> {
	private final CollectionName _name;
	private final MappedObjectFactory<M> _factory;
	
	/**
	 * 
	 * 
	 */
	private static final long serialVersionUID = -6781636379320685566L;

	/**
	 * 
	 */
	public NamedMappedFactoryArrayList(CollectionName name, MappedObjectFactorySite<M> factory) {
		super();
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(factory, "factory");
		_name = name;
		_factory = factory;
	}

	/**
	 * @param initialCapacity
	 */
	public NamedMappedFactoryArrayList(CollectionName name, MappedObjectFactorySite<M> factory, int initialCapacity) {
		super(initialCapacity);
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(factory, "factory");
		_name = name;
		_factory = factory;
	}

	/**
	 * @param c
	 */
	public NamedMappedFactoryArrayList(CollectionName name, MappedObjectFactorySite<M> factory, Collection<? extends M> c) {
		super(c);
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(factory, "factory");
		_name = name;
		_factory = factory;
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
