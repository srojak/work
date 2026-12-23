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

import java.util.List;

import srojak.core.Single;
import srojak.numerics.nullable.NullableBoolean;
import srojak.numerics.nullable.NullableDateTime;
import srojak.numerics.nullable.NullableInt;
import srojak.sql.DatabaseObject;
import srojak.sql.NullableCollatedString;
import srojak.sql.mapobj.AbstractMappedObject;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnCalculation;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.ColumnTimeZone;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.MappedObjectBase;
import srojak.sql.mapobj.annots.RelatedMappedObject;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseNamedCollation;
import srojak.sql.names.DatabaseObjectSimpleName;
import srojak.sql.names.SQLNamePart;
import srojak.sql.names.SchemaObjectName;
import srojak.sqlserver.SchemaNamed;
import srojak.sqlserver.syscat.SysView.ColumnNames;

/**
 * @author Stephen
 *
 */
@MappedObjectBase
public class SysObjectCommon 
		extends AbstractMappedObject 
		implements SchemaNamed {
	
	@ColumnSource(name = ColumnNames.object_id)
	@KeyColumn(ordinal = 1)
	private NullableInt _idObject;
	
	@TextColumnSource(name = ColumnNames.name, isUnicode = true, maxLength = 128)
	@UseNamedCollation("SQL_Latin1_General_CP1_CI_AS")
	private NullableCollatedString _ncstrName;
	
	@ColumnSource(name = ColumnNames.schema_id)
	private NullableInt _idSchema;
	
	@ColumnSource(name = ColumnNames.parent_object_id)
	private NullableInt _idParentObject;
	
	@TextColumnSource(name = ColumnNames.type, isFixedLength = true, maxLength = 2)
	@UseNamedCollation(value = "Latin1_General_CI_AS_KS_WS", delta = 2)
	private NullableCollatedString _ncstrType;
	
	@ColumnSource(name = ColumnNames.create_date)
	@ColumnTimeZone("America/Chicago")
	private NullableDateTime _ndtCreated;
	
	@ColumnSource(name = ColumnNames.modify_date)
	@ColumnTimeZone("America/Chicago")
	private NullableDateTime _ndtModified;
	
	@ColumnSource(name = ColumnNames.is_ms_shipped)
	private NullableBoolean _nbIsMSShipped;

	@ColumnSource(name = ColumnNames.is_indexed)
	@ColumnCalculation("OBJECTPROPERTY(object_id, 'IsIndexed')")
	private NullableBoolean IsIndexed;

	@ColumnSource(name = ColumnNames.is_indexable)
	@ColumnCalculation("OBJECTPROPERTY(object_id, 'IsIndexable')")
	private NullableBoolean IsIndexable;	
	
	@RelatedMappedObject(name = SymbolicNames.Schema,
			objectClass = SysSchema.class)
	private Single<SysSchema> _schema;
	
	@RelatedMappedObject(name = SymbolicNames.Column,
			objectClass = SysIndex.class)
	private List<SysColumnCommon> _columns;
	
	@RelatedMappedObject(name = SymbolicNames.Index,
			objectClass = SysIndex.class)
	private List<SysIndex> _indices;

	/**
	 * 
	 */
	public SysObjectCommon() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysObjectCommon(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
	}

	public NullableInt getObjectID() {
		return _idObject;
	}

	public void setObjectID(NullableInt _idObject) {
		this._idObject = _idObject;
	}

	public NullableCollatedString getName() {
		return _ncstrName;
	}

	public void setName(NullableCollatedString _ncstrName) {
		this._ncstrName = _ncstrName;
	}

	public NullableInt getSchemaID() {
		return _idSchema;
	}

	public void setSchemaID(NullableInt _idSchema) {
		this._idSchema = _idSchema;
	}

	public NullableInt getParentObjectID() {
		return _idParentObject;
	}

	public void setParentObjectID(NullableInt _idParentObject) {
		this._idParentObject = _idParentObject;
	}

	public NullableCollatedString getObjectType() {
		return _ncstrType;
	}

	public void setObjectType(NullableCollatedString _ncstrType) {
		this._ncstrType = _ncstrType;
	}

	public NullableDateTime getCreated() {
		return _ndtCreated;
	}

	public void setCreated(NullableDateTime _ndtCreated) {
		this._ndtCreated = _ndtCreated;
	}

	public NullableDateTime getModified() {
		return _ndtModified;
	}

	public void setModified(NullableDateTime _ndtModified) {
		this._ndtModified = _ndtModified;
	}

	public Single<SysSchema> getSchema() {
		return _schema;
	}

	public void setSchema(SysSchema schema) {
		_schema = Single.of(schema);
	}

	public List<SysColumnCommon> getColumns() {
		return _columns;
	}

	public List<SysIndex> getIndices() {
		return _indices;
	}

	@Override
	public DatabaseObject getFullName() {
		String strObjName = _ncstrName.value();
		SQLNamePart npObject = SQLNamePart.interpret(strObjName);
		if (!_schema.isEmpty()) {
			NullableCollatedString ncstrSchemaName = _schema.get().getName();
			if (!ncstrSchemaName.isNull()) {
				return new SchemaObjectName(SQLNamePart.interpret(ncstrSchemaName.value()), npObject);
			}
		}
		return new DatabaseObjectSimpleName(npObject);
	}
	
	public static class ColumnNames {
		public static final String name = "name";
		public static final String object_id = "object_id";
		public static final String principal_id = "principal_id";
		public static final String schema_id = "schema_id";
		public static final String parent_object_id = "parent_object_id";
		public static final String type = "type";
		public static final String type_desc = "type_desc";
		public static final String create_date = "create_date";
		public static final String modify_date = "modify_date";
		public static final String is_ms_shipped = "is_ms_shipped";
		public static final String is_published = "is_published";
		public static final String is_schema_published = "is_schema_published";	
		public static final String is_indexed = "is_indexed";		
		public static final String is_indexable = "is_indexable";		
	}
		
	public static class SymbolicNames {
		public static final String Schema = "Schema";
		public static final String Index = "Index";
		public static final String Column = "Column";
	}
}
