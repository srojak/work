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

import java.util.Objects;

import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsInt;
import srojak.core.logic.FlagsIntTest;
import srojak.core.logic.FlagsShort;
import srojak.core.logic.FlagsShortTest;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.annots.ColumnCalculation;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.ColumnTimeZone;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.properties.AbstractMappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.propext.MappedObjectDataSourcePropertyFactory;

/**
 * @author Stephen
 *
 */
public abstract class AbstractDataSourcePropertyFactory
		extends AbstractPropertyFactory
		implements MappedObjectDataSourcePropertyFactory {
	private final ClassKey _keyClass;
	private final FlagsShort _flagsDefine;
	protected final FlagsInt _flags;
	protected String _nameColumn;
	protected String _calc;
	private int _keyOrdinal;
	
	protected AbstractDataSourcePropertyFactory(Class<?> classToMatch) {
		super();
		Objects.requireNonNull(classToMatch, "classToMatch");
		// interfaces are allowed here
		_keyClass = new ClassKey(classToMatch, true);
		_flagsDefine = new FlagsShort();
		_flags = new FlagsInt();
		_nameColumn = null;
		_calc = null;
	}

	@Override
	public boolean isForDataSource() {
		return true;
	}

	@Override
	public ClassKey forClass() {
		return _keyClass;
	}

	@Override
	public boolean isTextField() {
		return _flagsDefine.test(FLAGS_DEFINE_IS_TEXT);
	}

	@Override
	public boolean isTimeZonedField() {
		return _flagsDefine.test(FLAGS_DEFINE_IS_TIME_ZONED);
	}

	@Override
	public FlagsShortTest flagsDefining() {
		return _flagsDefine;
	}

	@Override
	public boolean isInKey() {
		return _flags.test(FLAGS_IS_IN_KEY);
	}

	@Override
	public FlagsIntTest flagsWorking() {
		return _flags;
	}

	@Override
	public void reset() {
		super.reset();
		_nameColumn = null;
		_flags.reset();
		_calc = null;
		_keyOrdinal = 0;
	}
	
	protected void applyCommonDataSource(AbstractMappedObjectDataSourceProperty property) {
		if (_flags.test(FLAGS_IS_IN_KEY)) {
			property.setKey(_keyOrdinal);
		}
		if (_calc != null) {
			property.setCalculationText(_calc);
		}
	}

	@Override
	public void apply(ClassKey keyForObject, ColumnSource annotColumn) throws MappedObjectException {
		StringBuilder sb = new StringBuilder("@ColumnSource is not applicable to column of type ");
		sb.append(forClass().toShortString());
		throw new MappedObjectException(keyForObject, sb.toString());
	}

	@Override
	public void apply(ClassKey keyForObject, KeyColumn annotKey) throws MappedObjectException {
		_flags.set(FLAGS_IS_IN_KEY);
		_keyOrdinal = annotKey.ordinal();
	}

	@Override
	public void apply(ClassKey keyForObject, ColumnCalculation annotCalc) throws MappedObjectException {
		_calc = annotCalc.value();
	}

	@Override
	public void apply(ClassKey keyForObject, ColumnTimeZone annotZone) throws MappedObjectException {
		StringBuilder sb = new StringBuilder("@ColumnTimeZone is not applicable to column of type ");
		sb.append(forClass().toShortString());
		throw new MappedObjectException(keyForObject, sb.toString());
	}

	@Override
	public abstract MappedObjectDataSourceProperty create(ClassKey keyForObject) throws MappedObjectException;
}
