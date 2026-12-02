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
package srojak.sqlserver.syscat;

import srojak.numerics.nullable.NullableGenericFactory;
import srojak.numerics.nullable.NullableGenericObject;
import srojak.numerics.nullable.NullableInt;
import srojak.sql.NullableCollatedString;
import srojak.sql.mapobj.AbstractMappedObjectTyped;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.SingleTableSource;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseNamedCollation;

/**
 * @author Stephen
 *
 */
@SingleTableSource(name = "schemas", schema = "sys", canInsert = false,
					canUpdate = false, canDelete = false)
public class SysSchema 
		extends AbstractMappedObjectTyped<SysSchema> {
	
	@ColumnSource(name = "schema_id")
	@KeyColumn(ordinal = 1)
	private NullableInt _idSchema;
	
	@TextColumnSource(name = "name", isUnicode = true, maxLength = 128)
	@UseNamedCollation("SQL_Latin1_General_CP1_CI_AS")
	private NullableCollatedString _ncstrName;

	@ColumnSource(name = "principal_id")
	private NullableInt _idPrincipal;

	/**
	 * @throws MappedObjectException 
	 * 
	 */
	public SysSchema() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysSchema(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
	}

	public NullableInt getSchemaID() {
		return _idSchema;
	}

	public void setSchemaID(NullableInt _idSchema) {
		this._idSchema = _idSchema;
	}

	public NullableCollatedString getName() {
		return _ncstrName;
	}

	public void setName(NullableCollatedString _ncstrName) {
		this._ncstrName = _ncstrName;
	}

	public NullableInt getPrincipalID() {
		return _idPrincipal;
	}

	public void setPrincipalID(NullableInt _idPrincipal) {
		this._idPrincipal = _idPrincipal;
	}
	
	public static class NullableFactory
		extends NullableGenericFactory<SysSchema> {

		public NullableFactory() {
			super(SysSchema.class, v -> {
				if (v == null) {
					return new NullableGenericObject<SysSchema>();
				} else {
					return new NullableGenericObject<SysSchema>(v);
				}
			});
		}
		
	}
}
