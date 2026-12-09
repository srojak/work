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
package srojak.sql.mapobj.properties;

import java.lang.reflect.Field;
import java.util.Comparator;
import java.util.Objects;

import srojak.collate.Collation;
import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.NullableCollatedString;
import srojak.sql.NullableCollatedStringComparator;
import srojak.sql.convert.CommonCollatedStringReader;
import srojak.sql.elements.SelectColumn;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedTextProperty 
		extends AbstractMappedObjectDataSourceProperty
		implements MappedObjectTextProperty {
	protected short _maxLength;
	protected final Collation _collation;

	public AbstractMappedTextProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource, 
			int sqlType, Collation collation) {
		super(field, strColumnRefName, columnSelect, flagsSource, sqlType);
		Objects.requireNonNull(collation, "collation");
		_maxLength = -1;
		_collation = collation;
	}

	@Override
	public boolean isLarge() {
		return _flags.test(FLAGS_LARGE_DATA);
	}

	@Override
	public boolean isUnicode() {
		return _flags.test(FLAGS_UNICODE);
	}

	@Override
	public boolean trimAfterReading() {
		return _flags.test(FLAGS_TRIM_AFTER_READ);
	}

	@Override
	public short maxLength() {
		return _maxLength;
	}
	
	public void setMaxLength(short length) {
		_maxLength = length;
	}

	@Override
	public Collation collation() {
		return _collation;
	}

	@Override
	protected NullableValue createTypedDefault() {
		return NullableCollatedString.fromNull(_collation);
	}

	@Override
	public Comparator<?> getComparator() {
		return new NullableCollatedStringComparator(_collation);
	}

	@Override
	public boolean canCreateTextReader() {
		return true;
	}

	@Override
	public NamedNullableTextReader createNamedTextReader() {
		return NamedNullableTextReader.create(_refColumn,
				new CommonCollatedStringReader(_collation));
	}
}
