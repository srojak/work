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
package srojak.sql.mapobj.jdbc;

import java.sql.DatabaseMetaData;

import srojak.numerics.nullable.NullableInt;
import srojak.sql.NullableCollatedString;
import srojak.sql.mapobj.AbstractMappedObjectTyped;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.NonQuerySource;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseCollation;

/**
 * @author Stephen
 *
 * @see DatabaseMetaData#getClientInfoProperties()
 */
@NonQuerySource
public class ClientInfoProperty 
		extends AbstractMappedObjectTyped<ClientInfoProperty> {
	
	@TextColumnSource(name = "NAME")
	@KeyColumn(ordinal = 1)
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrName;
	
	@ColumnSource(name = "MAX_LEN")
	private NullableInt _nMaxLength;
	
	@TextColumnSource(name = "DEFAULT_VALUE")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrDefaultValue;
	
	@TextColumnSource(name = "DESCRIPTION")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrDescription;

	/**
	 * 
	 */
	public ClientInfoProperty() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public ClientInfoProperty(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
	}

	public NullableCollatedString getName() {
		return _ncstrName;
	}

	public void setName(NullableCollatedString name) {
		_ncstrName = name;
	}

	public NullableInt getMaxLength() {
		return _nMaxLength;
	}

	public void setMaxLength(NullableInt maxLength) {
		_nMaxLength = maxLength;
	}

	public NullableCollatedString getDefaultValue() {
		return _ncstrDefaultValue;
	}

	public void setDefaultValue(NullableCollatedString defaultValue) {
		_ncstrDefaultValue = defaultValue;
	}

	public NullableCollatedString getDescription() {
		return _ncstrDescription;
	}

	public void setDescription(NullableCollatedString description) {
		_ncstrDescription = description;
	}

}
