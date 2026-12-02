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

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import srojak.core.keys.ClassKey;
import srojak.core.keys.CollectionName;
import srojak.core.keys.NamedCollectionEntity;
import srojak.mantle.collections.NamedObjectList;
import srojak.sql.mapobj.MappedObjectTyped;

/**
 * @author Stephen
 *
 */
public class NamedMappedObjectCatalog 
		implements NamedMappedObjectListSet {
	private final Map<CollectionName, NamedCollectionEntity> _map;

	/**
	 * 
	 */
	public NamedMappedObjectCatalog() {
		_map = new HashMap<CollectionName, NamedCollectionEntity>();
	}

	@Override
	public boolean isEmpty() {
		return _map.isEmpty();
	}

	@Override
	public int size() {
		return _map.size();
	}

	@Override
	public boolean containsNamedList(CollectionName name) {
		return _map.containsKey(name);
	}

	@Override
	public NamedCollectionEntity get(CollectionName name) {
		return _map.get(name);
	}

	@Override
	public <M extends MappedObjectTyped<M>> NamedMappedObjectFactoryList<M> getAs(CollectionName name) {
		@SuppressWarnings("unchecked")
		NamedMappedObjectFactoryList<M> list = (NamedMappedObjectFactoryList<M>) _map.get(name);
		return list;
	}

	@Override
	public <M extends MappedObjectTyped<M>> boolean put(NamedMappedObjectFactoryList<M> list, boolean bCanReplace) {
		NamedCollectionEntity itemExisting = _map.get(list.name());
		if (itemExisting == null || bCanReplace) {
			_map.put(list.name(), list);
			return true;
		} else {
			return false;
		}
	}

	@Override
	public Stream<NamedCollectionEntity> allLists() {
		return _map.values().stream();
	}
}
