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
package srojak.sql.mapobj.factories;

import srojak.core.keys.ClassKey;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.ParseFormat;
import srojak.sql.names.SQLNamePart;

/**
 * @author Stephen
 *
 */
public abstract class AbstractDSTemporalPropertyFactory 
		extends AbstractDataSourcePropertyFactory {
	private String _formatParse;

	/**
	 * @param classToMatch
	 */
	public AbstractDSTemporalPropertyFactory(Class<?> classToMatch) {
		super(classToMatch);
		_formatParse = null;
	}

	@Override
	public void apply(ClassKey keyForObject, ColumnSource annotColumn) throws MappedObjectException {
		_nameColumn = annotColumn.name();
		if (_nameColumn.isBlank()) {
			throw new MappedObjectException(keyForObject, "column name is blank");
		}
		if (annotColumn.isNullable()) {
			_flags.set(FLAGS_NULLABLE);
		}
		if (annotColumn.isReadOnly()) {
			_flags.set(FLAGS_READONLY);
		}
		if (annotColumn.noInsert()) {
			_flags.set(FLAGS_NO_INSERT);
		}
		if (!annotColumn.source().isBlank()) {
			_aliasSource = annotColumn.source();
		}
		if (!annotColumn.alias().isBlank()) {
			_aliasColumn = SQLNamePart.interpret(annotColumn.alias());
		}
	}

	@Override
	public void apply(ClassKey keyForObject, ParseFormat annotFormat) throws MappedObjectException {
		_formatParse = annotFormat.value();
	}
	
	protected String parseFormat() {
		return _formatParse;
	}
}
