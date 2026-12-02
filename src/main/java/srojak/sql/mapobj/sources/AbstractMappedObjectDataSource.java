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
package srojak.sql.mapobj.sources;

import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

import srojak.core.excepts.InvalidOperationException;
import srojak.core.logic.FlagsInt;
import srojak.core.logic.FlagsIntTest;
import srojak.sql.mapobj.InvalidMappedObjectException;
import srojak.sql.mapobj.MappedObjectDataSource;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedObjectDataSource
		implements MappedObjectDataSource {
	protected final FlagsInt _flags;

	protected AbstractMappedObjectDataSource() {
		_flags = new FlagsInt();
	}

	@Override
	public FlagsIntTest flags() {
		return _flags;
	}

	@Override
	public boolean isValid() {
		return _flags.test(FLAGS_VALID);
	}

	@Override
	public void markValid() {
		_flags.set(FLAGS_VALID);
	}

	@Override
	public boolean isSingleTable() {
		return _flags.test(FLAGS_SINGLE);
	}

	@Override
	public boolean canInsert() {
		return _flags.test(FLAGS_CAN_INSERT);
	}

	@Override
	public boolean canUpdate() {
		return _flags.test(FLAGS_CAN_UPDATE);
	}

	@Override
	public boolean canDelete() {
		return _flags.test(FLAGS_CAN_DELETE);
	}
	
	protected void validateMapping(ObjectMapping mapping) {
		Objects.requireNonNull(mapping, "mapping");
		if (!mapping.isValid()) {
			throw new InvalidMappedObjectException(mapping.mappedObjectClass().getReferencedClass(), "mapping is not valid");
		}
	}
	
	@Override
	public String[] columnNames(ObjectMapping mapping) {
		validateMapping(mapping);
		List<MappedObjectDataSourceProperty> list = mapping.propertiesForDataSources().toList();
		String[] names = mapping.propertiesForDataSources().map(p -> p.columnName()).toArray(n -> new String[n]);
		return names;
	}

	@Override
	public String queryColumns(ObjectMapping mapping) {
		validateMapping(mapping);
		StringJoiner joiner = new StringJoiner(", ");
		mapping.propertiesForDataSources().map(p -> p.getSqlText()).forEach(s -> joiner.add(s));
		return joiner.toString();
	}

	@Override
	public String stmtInsert(ObjectMapping mapping) {
		throw new InvalidOperationException("Insert", "not defined");
	}

	@Override
	public String stmtUpdate(ObjectMapping mapping) {
		throw new InvalidOperationException("Update", "not defined");
	}

	@Override
	public String stmtDelete(ObjectMapping mapping) {
		throw new InvalidOperationException("Delete", "not defined");
	}
}
