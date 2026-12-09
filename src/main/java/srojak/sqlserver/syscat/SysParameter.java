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
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectTyped;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.SingleTableSource;
import srojak.sqlserver.data.SqlVariant;

/**
 * @author Stephen
 *
 */
@SingleTableSource(name = "parameters", schema = "sys")
public class SysParameter 
		extends SysColParamCommon 
		implements MappedObjectTyped<SysParameter> {
	
	@ColumnSource(name = ColumnNames.parameter_id)
	@KeyColumn(ordinal = 2)
	private NullableInt ParameterID;
	
	@ColumnSource(name = ColumnNames.is_output)
	private NullableBoolean IsOutput;
	
	@ColumnSource(name = ColumnNames.is_cursor_ref)
	private NullableBoolean IsCursorRef;
	
	@ColumnSource(name = ColumnNames.has_default_value)
	private NullableBoolean HasDefaultValue;
	
	@ColumnSource(name = ColumnNames.default_value, isNullable = true)
	private SqlVariant DefaultValue;
	
	@ColumnSource(name = ColumnNames.is_readonly)
	private NullableBoolean IsReadonly;

	/**
	 * 
	 */
	public SysParameter() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysParameter(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
	}

	@Override
	public boolean isEqual(SysParameter obj) {
		// TODO Auto-generated method stub
		return false;
	}

	public static class ColumnNames {
		public static final String parameter_id = "parameter_id";
		public static final String is_output = "is_output";
		public static final String is_cursor_ref = "is_cursor_ref";
		public static final String has_default_value = "has_default_value";
		public static final String default_value = "default_value";
		public static final String is_readonly = "is_readonly";
	}
	
}
