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
import srojak.sql.NullableCollatedString;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.properties.AbstractMappedTextProperty;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.propimpls.MappedEncodedStringProperty;
import srojak.sql.mapobj.propimpls.MappedLatin1StringProperty;

/**
 * @author Stephen
 *
 */
public final class NullableCollatedStringPropertyFactory 
		extends AbstractTextPropertyFactory {

	public NullableCollatedStringPropertyFactory() {
		super(NullableCollatedString.class);
	}

	@Override
	public MappedObjectDataSourceProperty create(ClassKey keyForObject, DiagnosticBehavior diag) 
			throws MappedObjectException {
		SelectColumn columnSelect = formSelectColumn();
		int sqlType = deriveSqlTypeFromFlags();
		AbstractMappedTextProperty property = null;
		if (_collation.isCharsetLatin1()) {
			property = new MappedLatin1StringProperty(_field, _nameColumn, columnSelect, _flags, sqlType, _collation);
		} else {
			property = new MappedEncodedStringProperty(_field, _nameColumn, columnSelect, _flags, sqlType, _collation);
		}
		if (_maxLength > 0) {
			property.setMaxLength(_maxLength);
		}
		applyCommonDataSource(property);
		observeCreatedProperty(diag, property);
		return property;
	}

}
