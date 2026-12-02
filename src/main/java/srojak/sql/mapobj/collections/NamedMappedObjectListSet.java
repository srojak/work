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

import java.util.stream.Stream;

import srojak.core.CommonCollectionSize;
import srojak.core.keys.CollectionName;
import srojak.core.keys.NamedCollectionEntity;
import srojak.mantle.collections.NamedObjectList;
import srojak.sql.mapobj.MappedObjectTyped;

/**
 * @author Stephen
 *
 */
public interface NamedMappedObjectListSet extends CommonCollectionSize {

	boolean containsNamedList(CollectionName name);
	NamedCollectionEntity get(CollectionName name);
	<M extends MappedObjectTyped<M>> NamedMappedObjectFactoryList<M> getAs(CollectionName name);
	<M extends MappedObjectTyped<M>> boolean put(NamedMappedObjectFactoryList<M> list, boolean bCanReplace);
	Stream<NamedCollectionEntity> allLists();
}
