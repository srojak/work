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
import srojak.numerics.nullable.NullableTinyint;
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

/**
 * @author Stephen
 *
 */
@SingleTableSource(name = "indexes", schema = "sys", canInsert = false,
					canUpdate = false, canDelete = false)
public class SysIndex 
		extends AbstractMappedObjectTyped<SysIndex> {
	
	@ColumnSource(name = ColumnNames.object_id)
	@KeyColumn(ordinal = 1)
	private NullableInt _idObject;
	
	@ColumnSource(name = ColumnNames.index_id)
	@KeyColumn(ordinal = 2)
	private NullableInt _idIndex;
	
	@TextColumnSource(name = ColumnNames.name, isNullable = true, 
						isUnicode = true, maxLength = 128)
	@UseNamedCollation("SQL_Latin1_General_CP1_CI_AS")
	private NullableCollatedString Name;
	
	@ColumnSource(name = ColumnNames.type)
	private NullableTinyint Type;
	
	@ColumnSource(name = ColumnNames.is_unique)
	private NullableBoolean IsUnique;
	
	@ColumnSource(name = ColumnNames.data_space_id)
	private NullableInt DataSpaceID;
	
	@ColumnSource(name = ColumnNames.ignore_dup_key)
	private NullableBoolean IgnoreDupKey;
	
	@ColumnSource(name = ColumnNames.is_primary_key)
	private NullableBoolean IsPrimaryKey;
	
	@ColumnSource(name = ColumnNames.is_unique_constraint)
	private NullableBoolean IsUniqueConstraint;
	
	@ColumnSource(name = ColumnNames.fill_factor)
	private NullableTinyint FillFactor;
	
	@ColumnSource(name = ColumnNames.is_padded)
	private NullableBoolean IsPadded;
	
	@ColumnSource(name = ColumnNames.is_disabled)
	private NullableBoolean IsDisabled;
	
	@ColumnSource(name = ColumnNames.is_hypothetical)
	private NullableBoolean IsHypothetical;
	
	@ColumnSource(name = ColumnNames.allow_row_locks)
	private NullableBoolean AllowRowLocks;
	
	@ColumnSource(name = ColumnNames.allow_page_locks)
	private NullableBoolean AllowPageLocks;
	
	@ColumnSource(name = ColumnNames.has_filter)
	private NullableBoolean HasFilter;
	
	@TextColumnSource(name = ColumnNames.filter_definition, isNullable = true, 
			isUnicode = true, maxLength = -1)
	@UseNamedCollation("SQL_Latin1_General_CP1_CI_AS")
	private NullableCollatedString FilterText;
	
	@RelatedMappedObject(name = SymbolicNames.Owner,
			objectClass = SysObject.class)
	private Single<SysObject> _owner;

	/**
	 * 
	 */
	public SysIndex() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysIndex(ObjectMapping mapping)
			throws MappedObjectException {
		super(mapping);
	}

	public NullableInt getObjectID() {
		return _idObject;
	}

	public void setObjectID(NullableInt objectID) {
		_idObject = objectID;
	}

	public NullableInt getIndexID() {
		return _idIndex;
	}

	public void setIndexID(NullableInt indexID) {
		_idIndex = indexID;
	}

	public NullableCollatedString getName() {
		return Name;
	}

	public void setName(NullableCollatedString name) {
		Name = name;
	}

	public NullableTinyint getType() {
		return Type;
	}

	public void setType(NullableTinyint type) {
		Type = type;
	}

	public NullableBoolean getIsUnique() {
		return IsUnique;
	}

	public void setIsUnique(NullableBoolean isUnique) {
		IsUnique = isUnique;
	}

	public NullableInt getDataSpaceID() {
		return DataSpaceID;
	}

	public void setDataSpaceID(NullableInt dataSpaceID) {
		DataSpaceID = dataSpaceID;
	}

	public NullableBoolean getIgnoreDupKey() {
		return IgnoreDupKey;
	}

	public void setIgnoreDupKey(NullableBoolean ignoreDupKey) {
		IgnoreDupKey = ignoreDupKey;
	}

	public NullableBoolean getIsPrimaryKey() {
		return IsPrimaryKey;
	}

	public void setIsPrimaryKey(NullableBoolean isPrimaryKey) {
		IsPrimaryKey = isPrimaryKey;
	}

	public NullableBoolean getIsUniqueConstraint() {
		return IsUniqueConstraint;
	}

	public void setIsUniqueConstraint(NullableBoolean isUniqueConstraint) {
		IsUniqueConstraint = isUniqueConstraint;
	}

	public NullableTinyint getFillFactor() {
		return FillFactor;
	}

	public void setFillFactor(NullableTinyint fillFactor) {
		FillFactor = fillFactor;
	}

	public NullableBoolean getIsPadded() {
		return IsPadded;
	}

	public void setIsPadded(NullableBoolean isPadded) {
		IsPadded = isPadded;
	}

	public NullableBoolean getIsDisabled() {
		return IsDisabled;
	}

	public void setIsDisabled(NullableBoolean isDisabled) {
		IsDisabled = isDisabled;
	}

	public NullableBoolean getIsHypothetical() {
		return IsHypothetical;
	}

	public void setIsHypothetical(NullableBoolean isHypothetical) {
		IsHypothetical = isHypothetical;
	}

	public NullableBoolean getAllowRowLocks() {
		return AllowRowLocks;
	}

	public void setAllowRowLocks(NullableBoolean allowRowLocks) {
		AllowRowLocks = allowRowLocks;
	}

	public NullableBoolean getAllowPageLocks() {
		return AllowPageLocks;
	}

	public void setAllowPageLocks(NullableBoolean allowPageLocks) {
		AllowPageLocks = allowPageLocks;
	}

	public NullableBoolean getHasFilter() {
		return HasFilter;
	}

	public void setHasFilter(NullableBoolean hasFilter) {
		HasFilter = hasFilter;
	}

	public NullableCollatedString getFilterText() {
		return FilterText;
	}

	public void setFilterText(NullableCollatedString filterText) {
		FilterText = filterText;
	}

	public Single<SysObject> getOwner() {
		return _owner;
	}

	public void setOwner(Single<SysObject> owner) {
		_owner = owner;
	}

	public static class ColumnNames {
		public static final String object_id = "object_id";
		public static final String name = "name";
		public static final String index_id = "index_id";
		public static final String type = "type";
		public static final String type_desc = "type_desc";
		public static final String is_unique = "is_unique";
		public static final String data_space_id = "data_space_id";
		public static final String ignore_dup_key = "ignore_dup_key";
		public static final String is_primary_key = "is_primary_key";
		public static final String is_unique_constraint = "is_unique_constraint";
		public static final String fill_factor = "fill_factor";
		public static final String is_padded = "is_padded";
		public static final String is_disabled = "is_disabled";
		public static final String is_hypothetical = "is_hypothetical";
		public static final String allow_row_locks = "allow_row_locks";
		public static final String allow_page_locks = "allow_page_locks";
		public static final String has_filter = "has_filter";
		public static final String filter_definition = "filter_definition";		
	}
	
	public static class SymbolicNames {
		public static final String Owner = "Owner";
	}
}
