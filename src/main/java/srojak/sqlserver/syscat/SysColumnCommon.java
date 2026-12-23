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
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.MappedObjectBase;
import srojak.sql.mapobj.annots.RelatedMappedObject;

/**
 * @author Stephen
 *
 */
@MappedObjectBase
public class SysColumnCommon 
		extends SysColParamCommon {
	
	@ColumnSource(name = ColumnNames.column_id)
	@KeyColumn(ordinal = 2)
	private NullableInt _idColumn;
	
	@ColumnSource(name = ColumnNames.is_ansi_padded)
	private NullableBoolean _nbIsAnsiPadded;
	
	@ColumnSource(name = ColumnNames.is_rowguidcol)
	private NullableBoolean _nbIsRowGUIDCol;
	
	@ColumnSource(name = ColumnNames.is_identity)
	private NullableBoolean _nbIsIdentity;
	
	@ColumnSource(name = ColumnNames.is_computed)
	private NullableBoolean _nbIsComputed;
	
	@RelatedMappedObject(name = SymbolicNames.Parent,
			objectClass = SysObjectCommon.class)
	private Single<SysObjectCommon> _parent;

	/**
	 * 
	 */
	public SysColumnCommon() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysColumnCommon(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
		// TODO Auto-generated constructor stub
	}

	public NullableInt getColumnID() {
		return _idColumn;
	}

	public void setColumnID(NullableInt columnID) {
		_idColumn = columnID;
	}

	public NullableBoolean getIsAnsiPadded() {
		return _nbIsAnsiPadded;
	}

	public void setIsAnsiPadded(NullableBoolean isAnsiPadded) {
		_nbIsAnsiPadded = isAnsiPadded;
	}

	public NullableBoolean getIsRowGUIDCol() {
		return _nbIsRowGUIDCol;
	}

	public void setIsRowGUIDCol(NullableBoolean isRowGUIDCol) {
		_nbIsRowGUIDCol = isRowGUIDCol;
	}

	public NullableBoolean getIsIdentity() {
		return _nbIsIdentity;
	}

	public void setIsIdentity(NullableBoolean isIdentity) {
		_nbIsIdentity = isIdentity;
	}

	public NullableBoolean getIsComputed() {
		return _nbIsComputed;
	}

	public void setIsComputed(NullableBoolean isComputed) {
		_nbIsComputed = isComputed;
	}

	public Single<SysObjectCommon> getParent() {
		return _parent;
	}

	public void setParent(Single<SysObjectCommon> parent) {
		_parent = parent;
	}

	public static class ColumnNames {
		public static final String column_id = "column_id";
		public static final String collation_name = "collation_name";
		public static final String is_ansi_padded = "is_ansi_padded";
		public static final String is_rowguidcol = "is_rowguidcol";
		public static final String is_identity = "is_identity";
		public static final String is_computed = "is_computed";
		public static final String is_filestream = "is_filestream";
		public static final String is_replicated = "is_replicated";
		public static final String is_non_sql_subscribed = "is_non_sql_subscribed";
		public static final String is_merge_published = "is_merge_published";
		public static final String is_dts_replicated = "is_dts_replicated";
		public static final String default_object_id = "default_object_id";
		public static final String rule_object_id = "rule_object_id";
		public static final String is_sparse = "is_sparse";
		public static final String is_column_set = "is_column_set";	
	}
	
	public static class SymbolicNames {
		public static final String Parent = "Parent";
	}
}
