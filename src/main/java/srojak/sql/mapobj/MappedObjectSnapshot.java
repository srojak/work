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

import srojak.change.AbstractObjectSnapshot;
import srojak.change.ObjectPropertyValue;
import srojak.core.logic.FlagsShort;

/**
 * @author Stephen Rojak
 *
 */
public class MappedObjectSnapshot
		extends AbstractObjectSnapshot {
	private final FlagsShort _mappedFlags;

	/**
	 * @param objSource
	 */
	public MappedObjectSnapshot(ObjectMapping mapping, MappedObject objSource) {
		super(objSource);
		_mappedFlags = new FlagsShort();
		_mappedFlags.copyFrom(objSource.getMappingFlags());
		mapping.propertiesForDataSources()
			.map(p -> new ObjectPropertyValue(p.fieldName(), p.getFieldValue(objSource)))
			.forEach(pv -> _listProperties.add(pv));
		mapping.propertiesForRelatedObjects().filter(p -> p.includeInSnapshot())
			.map(p -> new ObjectPropertyValue(p.fieldName(), p.getFieldValue(objSource)))
			.forEach(pv -> _listProperties.add(pv));
	}

	@Override
	public void rollbackBase() {
		MappedObject objMapped = (MappedObject) _objSource;
		objMapped.restoreFlags(_mappedFlags);
	}

}
