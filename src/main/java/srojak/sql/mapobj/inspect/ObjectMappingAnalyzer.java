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
package srojak.sql.mapobj.inspect;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCollectorCore;
import srojak.sql.mapobj.MappedObjectCatalog;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.sources.MappedObjectDataSource;

/**
 * @author Stephen Rojak
 *
 */
public class ObjectMappingAnalyzer {
	private ObservationCollectorCore _collectObs;
	
	public ObjectMappingAnalyzer(ObservationCollectorCore collector) {
		Objects.requireNonNull(collector, "collector");
		_collectObs = collector;
	}
	
	public void examine(Class<?> classMapped) {
		Objects.requireNonNull(classMapped, "classMapped");
		Optional<ObjectMapping> optMapping = MappedObjectCatalog.getMappingFor(classMapped);
		if (optMapping.isEmpty()) {
			_collectObs.record(ObsLevel.ERROR, "class " + classMapped.getName() + " is not in catalog");
			return;
		}
		ObjectMapping mapping = optMapping.get();
		if (!mapping.isValid()) {
			_collectObs.record(ObsLevel.ERROR, "class " + classMapped.getName() + " is not valid");
			return;
		}
		List<MappedObjectDataSourceProperty> listDataSources = mapping.propertiesForDataSources().toList();
		List<MappedObjectRelatedProperty> listRelated = mapping.propertiesForRelatedObjects().toList();
		_collectObs.observe(ObsLevel.INFO, cb -> {
			cb.appendContent("class ").appendContent(classMapped);
			cb.appendContent("\n  ").appendContent(listDataSources.size())
				.appendContent(" data source properties");
			cb.appendContent("\n  ").appendContent(listRelated.size())
				.appendContent(" related object properties");
		});
		MappedObjectDataSource sourceData = mapping.objDataSource();
		// TODO: analyze data source
		for (MappedObjectDataSourceProperty property : listDataSources) {
			_collectObs.record(ObsLevel.DETAIL, property.fieldName() + "data source column "
					+ property.columnName());
		}
		for (MappedObjectRelatedProperty property : listRelated) {
			_collectObs.record(ObsLevel.DETAIL, property.fieldName() + " symbolic name "
					+ property.symbolicName());
		}
	}
}
