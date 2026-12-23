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
package srojak.sql.mapobj.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;

/**
 * @author Stephen
 *
 */
public class MappedObjectPropertyStore {
	private final ArrayList<MappedObjectDataSourceProperty> _listColumns;
	private final ArrayList<MappedObjectRelatedProperty> _listRelated;
	
	public MappedObjectPropertyStore() {
		_listColumns = new ArrayList<MappedObjectDataSourceProperty>();
		_listRelated = new ArrayList<MappedObjectRelatedProperty>();
	}
	
	public int numberOfColumns() {
		return _listColumns.size();
	}
	
	public boolean hasRelatedObjects() {
		return !_listRelated.isEmpty();
	}
	
	public int numberOfRelatedObjects() {
		return _listRelated.size();
	}
	
	public Stream<MappedObjectDataSourceProperty> propertiesforColumns() {
		return _listColumns.stream();
	}
	
	public Stream<MappedObjectRelatedProperty> propertiesforRelatedObjects() {
		return _listRelated.stream();
	}
	
	public Stream<MappedObjectProperty> propertiesAll() {
		return Stream.concat(_listColumns.stream(), _listRelated.stream());
	}
	
	public Optional<MappedObjectDataSourceProperty>
			getPropertyForColumnsWhere(Predicate<MappedObjectDataSourceProperty> predicate) {
		return _listColumns.stream().filter(predicate).findFirst();
	}
	
	public Optional<MappedObjectRelatedProperty>
			getPropertyForRelatedObjectsWhere(Predicate<MappedObjectRelatedProperty> predicate) {
		return _listRelated.stream().filter(predicate).findFirst();
	}
	
	public Optional<MappedObjectProperty> getPropertyWhere(Predicate<MappedObjectProperty> predicate) {
		return propertiesAll().filter(predicate).findFirst();
	}
	
	public List<MappedObjectDataSourceProperty> listOfColumnProperties() {
		return List.copyOf(_listColumns);
	}
	
	public List<MappedObjectRelatedProperty> listOfRelatedObjectProperties() {
		return List.copyOf(_listRelated);
	}
	
	void applyProperties(List<MappedObjectDataSourceProperty> columns, List<MappedObjectRelatedProperty> related) {
		_listColumns.ensureCapacity(columns.size());
		_listColumns.addAll(columns);
		_listRelated.ensureCapacity(related.size());
		_listRelated.addAll(related);
	}
}
