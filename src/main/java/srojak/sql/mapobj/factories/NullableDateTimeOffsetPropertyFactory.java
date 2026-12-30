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
package srojak.sql.mapobj.factories;

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.keys.ClassKey;
import srojak.numerics.nullable.NullableDateTimeOffset;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.propimpls.MappedDateTimeOffsetProperty;

/**
 * @author Stephen
 *
 */
public final class NullableDateTimeOffsetPropertyFactory
		extends AbstractDSTemporalPropertyFactory {

	/**
	 * @param classToMatch
	 */
	public NullableDateTimeOffsetPropertyFactory() {
		super(NullableDateTimeOffset.class);
	}

	@Override
	public MappedObjectDataSourceProperty create(ClassKey keyForObject, DiagnosticBehavior diag)
			throws MappedObjectException {
		SelectColumn columnSelect = formSelectColumn();
		MappedDateTimeOffsetProperty property = new MappedDateTimeOffsetProperty(_field, _nameColumn, columnSelect, _flags);
		applyCommonDataSource(property);
		applyFormatter(property, diag);
		observeCreatedProperty(diag, property);
		return property;
	}

}
