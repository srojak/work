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

import java.util.Objects;

import srojak.numerics.nullable.NullableBoolean;
import srojak.numerics.nullable.NullableInt;
import srojak.sql.DatabaseObject;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectTyped;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnCalculation;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.SingleTableSource;

/**
 * @author Stephen
 *
 */
@SingleTableSource(name = "views", schema = "sys", canInsert = false,
					canUpdate = false, canDelete = false)
public class SysView 
		extends SysObjectCommon
		implements MappedObjectTyped<SysView> {

	@ColumnSource(name = ColumnNames.is_replicated)
	private NullableBoolean IsReplicated;

	@ColumnSource(name = ColumnNames.has_replication_filter)
	private NullableBoolean HasReplicationFilter;

	@ColumnSource(name = ColumnNames.has_opaque_metadata)
	private NullableBoolean HasOpaqueMetadata;

	@ColumnSource(name = ColumnNames.has_unchecked_assembly_data)
	private NullableBoolean HasUncheckedAssemblyData;

	@ColumnSource(name = ColumnNames.with_check_option)
	private NullableBoolean WithCheckOption;

	@ColumnSource(name = ColumnNames.is_date_correlation_view)
	private NullableBoolean IsDateCorrelationView;

	@ColumnSource(name = ColumnNames.is_schema_bound)
	@ColumnCalculation("OBJECTPROPERTY(object_id, 'IsSchemaBound')")
	private NullableBoolean IsSchemaBound;

	@ColumnSource(name = ColumnNames.is_indexed)
	@ColumnCalculation("OBJECTPROPERTY(object_id, 'IsIndexed')")
	private NullableBoolean IsIndexed;

	@ColumnSource(name = ColumnNames.is_indexable)
	@ColumnCalculation("OBJECTPROPERTY(object_id, 'IsIndexable')")
	private NullableBoolean IsIndexable;	
	
	/**
	 * 
	 */
	public SysView() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysView(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
	}

	@Override
	public boolean isEqual(SysView obj) {
		Objects.requireNonNull(obj, "obj");
		return testEquality(obj);
	}

	public static class ColumnNames {
		public static final String is_replicated = "is_replicated";
		public static final String has_replication_filter = "has_replication_filter";
		public static final String has_opaque_metadata = "has_opaque_metadata";
		public static final String has_unchecked_assembly_data = "has_unchecked_assembly_data";
		public static final String with_check_option = "with_check_option";
		public static final String is_date_correlation_view = "is_date_correlation_view";		
		public static final String is_schema_bound = "is_schema_bound";		
		public static final String is_indexed = "is_indexed";		
		public static final String is_indexable = "is_indexable";		
	}
}
