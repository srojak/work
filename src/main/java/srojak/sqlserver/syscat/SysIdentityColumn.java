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
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectTyped;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.SingleTableSource;
import srojak.sqlserver.data.SqlVariant;

/**
 * @author Stephen
 *
 */
@SingleTableSource(name = "identity_columns", schema = "sys", canInsert = false,
					canUpdate = false, canDelete = false)
public class SysIdentityColumn
		extends SysColumnCommon 
		implements MappedObjectTyped<SysIdentityColumn> {
	
	@ColumnSource(name = ColumnNames.seed_value)
	private SqlVariant _nvSeedValue;
	
	@ColumnSource(name = ColumnNames.increment_value)
	private SqlVariant _nvIncrementValue;
	
	@ColumnSource(name = ColumnNames.last_value, isNullable = true)
	private SqlVariant _nvLastValue;
	
	@ColumnSource(name = ColumnNames.is_not_for_replication)
	private NullableBoolean _nbIsNotForReplication;

	/**
	 * 
	 */
	public SysIdentityColumn() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysIdentityColumn(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
	}

	@Override
	public boolean isEqual(SysIdentityColumn obj) {
		Objects.requireNonNull(obj, "obj");
		return testEquality(obj);
	}

	public SqlVariant getSeedValue() {
		return _nvSeedValue;
	}

	public void setSeedValue(SqlVariant seedValue) {
		_nvSeedValue = seedValue;
	}

	public SqlVariant getIncrementValue() {
		return _nvIncrementValue;
	}

	public void setIncrementValue(SqlVariant incrementValue) {
		_nvIncrementValue = incrementValue;
	}

	public SqlVariant getLastValue() {
		return _nvLastValue;
	}

	public void setLastValue(SqlVariant lastValue) {
		_nvLastValue = lastValue;
	}

	public NullableBoolean getIsNotForReplication() {
		return _nbIsNotForReplication;
	}

	public void setIsNotForReplication(NullableBoolean isNotForReplication) {
		_nbIsNotForReplication = isNotForReplication;
	}

	public static class ColumnNames {
		public static final String seed_value = "seed_value";
		public static final String increment_value = "increment_value";
		public static final String last_value = "last_value";
		public static final String is_not_for_replication = "is_not_for_replication";		
	}
}
