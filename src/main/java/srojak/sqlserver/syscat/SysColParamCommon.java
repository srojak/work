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

import srojak.numerics.nullable.NullableBoolean;
import srojak.numerics.nullable.NullableInt;
import srojak.numerics.nullable.NullableSmallint;
import srojak.numerics.nullable.NullableTinyint;
import srojak.sql.NullableCollatedString;
import srojak.sql.mapobj.AbstractMappedObject;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.MappedObjectBase;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseNamedCollation;

/**
 * @author Stephen
 *
 */
@MappedObjectBase
public class SysColParamCommon 
		extends AbstractMappedObject {
	
	@ColumnSource(name = ColumnNames.object_id)
	@KeyColumn(ordinal = 1)
	private NullableInt _idObject;
	
	@TextColumnSource(name = ColumnNames.name, isUnicode = true, maxLength = 128)
	@UseNamedCollation("SQL_Latin1_General_CP1_CI_AS")
	private NullableCollatedString _ncstrName;
	
	@ColumnSource(name = ColumnNames.user_type_id)
	private NullableInt _idUserType;
	
	@ColumnSource(name = ColumnNames.system_type_id)
	private NullableTinyint _idSystemType;
	
	@ColumnSource(name = ColumnNames.max_length)
	private NullableSmallint _nMaxLength;
	
	@ColumnSource(name = ColumnNames.precision)
	private NullableTinyint _nPrecision;
	
	@ColumnSource(name = ColumnNames.scale)
	private NullableTinyint _nScale;
	
	@ColumnSource(name = ColumnNames.is_nullable)
	private NullableBoolean _nbIsNullable;
	
	/**
	 * 
	 */
	public SysColParamCommon() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysColParamCommon(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
		// TODO Auto-generated constructor stub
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

	public NullableInt getUserTypeID() {
		return _idUserType;
	}

	public void setUserTypeID(NullableInt userTypeID) {
		_idUserType = userTypeID;
	}

	public NullableTinyint getSystemTypeID() {
		return _idSystemType;
	}

	public void setSystemTypeID(NullableTinyint systemTypeID) {
		_idSystemType = systemTypeID;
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

	public NullableBoolean getIsNullable() {
		return _nbIsNullable;
	}

	public void setIsNullable(NullableBoolean isNullable) {
		_nbIsNullable = isNullable;
	}

	public static class ColumnNames {
		public static final String object_id = "object_id";
		public static final String name = "name";
		public static final String system_type_id = "system_type_id";
		public static final String user_type_id = "user_type_id";
		public static final String max_length = "max_length";
		public static final String precision = "precision";
		public static final String scale = "scale";
		public static final String is_xml_document = "is_xml_document";
		public static final String xml_collection_id = "xml_collection_id";
		public static final String is_nullable = "is_nullable";
	}
}
