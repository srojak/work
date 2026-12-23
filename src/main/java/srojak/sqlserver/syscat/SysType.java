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

import srojak.core.Single;
import srojak.numerics.nullable.NullableBoolean;
import srojak.numerics.nullable.NullableInt;
import srojak.numerics.nullable.NullableSmallint;
import srojak.numerics.nullable.NullableTinyint;
import srojak.sql.DatabaseObject;
import srojak.sql.NullableCollatedString;
import srojak.sql.mapobj.AbstractMappedObjectTyped;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.RelatedMappedObject;
import srojak.sql.mapobj.annots.SingleTableSource;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseNamedCollation;
import srojak.sql.names.DatabaseObjectSimpleName;
import srojak.sql.names.SQLNamePart;
import srojak.sql.names.SQLNamePartValue;
import srojak.sql.names.SchemaObjectName;
import srojak.sqlserver.SchemaNamed;

/**
 * @author Stephen
 *
 */
@SingleTableSource(name = "types", schema = "sys")
public class SysType 
		extends AbstractMappedObjectTyped<SysType>
		implements SchemaNamed {
	
	@ColumnSource(name = ColumnNames.user_type_id)
	@KeyColumn(ordinal = 1)
	private NullableInt _idUserType;
	
	@ColumnSource(name = ColumnNames.schema_id)
	private NullableInt _idSchema;
	
	@TextColumnSource(name = ColumnNames.name, isUnicode = true, maxLength = 128)
	@UseNamedCollation("SQL_Latin1_General_CP1_CI_AS")
	private NullableCollatedString _ncstrName;
	
	@ColumnSource(name = ColumnNames.max_length)
	private NullableSmallint _nMaxLength;
	
	@ColumnSource(name = ColumnNames.precision)
	private NullableTinyint _nPrecision;
	
	@ColumnSource(name = ColumnNames.scale)
	private NullableTinyint _nScale;
	
	@TextColumnSource(name = ColumnNames.collation_name, isUnicode = true, maxLength = 128)
	@UseNamedCollation("SQL_Latin1_General_CP1_CI_AS")
	private NullableCollatedString _ncstrCollationName;
	
	@ColumnSource(name = ColumnNames.is_nullable)
	private NullableBoolean _nbIsNullable;
	
	@ColumnSource(name = ColumnNames.is_user_defined)
	private NullableBoolean _nbIsUserDefined;
	
	@ColumnSource(name = ColumnNames.is_assembly_type)
	private NullableBoolean _nbIsAssemblyType;
	
	@ColumnSource(name = ColumnNames.is_table_type)
	private NullableBoolean _nbIsTableType;
	
	@RelatedMappedObject(name = SymbolicNames.Schema,
			objectClass = SysSchema.class)
	private Single<SysSchema> _schema;

	/**
	 * 
	 */
	public SysType() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysType(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
		// TODO Auto-generated constructor stub
	}

	public NullableInt getUserTypeID() {
		return _idUserType;
	}

	public void setUserTypeID(NullableInt userTypeID) {
		_idUserType = userTypeID;
	}

	public NullableInt getSchemaID() {
		return _idSchema;
	}

	public void setSchemaID(NullableInt schemaID) {
		_idSchema = schemaID;
	}

	public NullableCollatedString getName() {
		return _ncstrName;
	}

	public void setName(NullableCollatedString name) {
		_ncstrName = name;
	}

	public NullableSmallint getMaxLength() {
		return _nMaxLength;
	}

	public void setMaxLength(NullableSmallint maxLength) {
		_nMaxLength = maxLength;
	}

	public NullableTinyint getPrecision() {
		return _nPrecision;
	}

	public void setPrecision(NullableTinyint precision) {
		_nPrecision = precision;
	}

	public NullableTinyint getScale() {
		return _nScale;
	}

	public void setScale(NullableTinyint scale) {
		_nScale = scale;
	}

	public NullableCollatedString getCollationName() {
		return _ncstrCollationName;
	}

	public void setCollationName(NullableCollatedString collationName) {
		_ncstrCollationName = collationName;
	}

	public NullableBoolean getIsNullable() {
		return _nbIsNullable;
	}

	public void setIsNullable(NullableBoolean isNullable) {
		_nbIsNullable = isNullable;
	}

	public NullableBoolean getIsUserDefined() {
		return _nbIsUserDefined;
	}

	public void setIsUserDefined(NullableBoolean isUserDefined) {
		_nbIsUserDefined = isUserDefined;
	}

	public NullableBoolean getIsAssemblyType() {
		return _nbIsAssemblyType;
	}

	public void setIsAssemblyType(NullableBoolean isAssemblyType) {
		_nbIsAssemblyType = isAssemblyType;
	}

	public NullableBoolean getIsTableType() {
		return _nbIsTableType;
	}

	public void setIsTableType(NullableBoolean isTableType) {
		_nbIsTableType = isTableType;
	}

	public Single<SysSchema> getSchema() {
		return _schema;
	}

	public void setSchema(SysSchema schema) {
		_schema = Single.of(schema);
	}

	@Override
	public DatabaseObject getFullName() {
		String strObjName = _ncstrName.value();
		SQLNamePart npType 
			= new SQLNamePartValue(strObjName, SQLNamePart.FLAGS_CREATE_OMIT_RES_WORD_CHECK);
		if (!_schema.isEmpty()) {
			NullableCollatedString ncstrSchemaName = _schema.get().getName();
			if (!ncstrSchemaName.isNull()) {
				return new SchemaObjectName(SQLNamePart.interpret(ncstrSchemaName.value()), npType);
			}
		}
		return new DatabaseObjectSimpleName(npType);
	}

	public static class ColumnNames {
		public static final String name = "name";
		public static final String system_type_id = "system_type_id";
		public static final String user_type_id = "user_type_id";
		public static final String schema_id = "schema_id";
		public static final String principal_id = "principal_id";
		public static final String max_length = "max_length";
		public static final String precision = "precision";
		public static final String scale = "scale";
		public static final String collation_name = "collation_name";
		public static final String is_nullable = "is_nullable";
		public static final String is_user_defined = "is_user_defined";
		public static final String is_assembly_type = "is_assembly_type";
		public static final String default_object_id = "default_object_id";
		public static final String rule_object_id = "rule_object_id";
		public static final String is_table_type = "is_table_type";	
	}
	
	public static class SymbolicNames {
		public static final String Schema = "Schema";
	}
}
