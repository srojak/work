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

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsInt;
import srojak.core.logic.FlagsIntTest;
import srojak.core.logic.FlagsShort;
import srojak.core.logic.FlagsShortTest;
import srojak.sql.elements.FullyQualifiedColumnName;
import srojak.sql.elements.SelectColumn;
import srojak.sql.elements.SourceColumnExpr;
import srojak.sql.elements.SourceColumnName;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.annots.ColumnCalculation;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.ColumnTimeZone;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.ParseFormat;
import srojak.sql.mapobj.properties.AbstractMappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.propext.MappedObjectDataSourcePropertyFactory;
import srojak.sql.names.SQLNamePart;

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
	protected String _aliasSource;
	protected String _calc;
	protected SQLNamePart _aliasColumn;
	private int _keyOrdinal;
	private String _formatParse;
	
	protected AbstractDataSourcePropertyFactory(Class<?> classToMatch) {
		super();
		Objects.requireNonNull(classToMatch, "classToMatch");
		// interfaces are allowed here
		_keyClass = new ClassKey(classToMatch, true);
		_flagsDefine = new FlagsShort();
		_flags = new FlagsInt();
		_nameColumn = null;
		_aliasSource = null;
		_aliasColumn = null;
		_calc = null;
		_formatParse = null;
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
		_formatParse = null;
	}
	
	protected void applyCommonDataSource(AbstractMappedObjectDataSourceProperty property) {
		if (_flags.test(FLAGS_IS_IN_KEY)) {
			property.setKey(_keyOrdinal);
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
	public void apply(ClassKey keyForObject, ParseFormat annotFormat) throws MappedObjectException {
		_formatParse = annotFormat.value();
	}

	protected SelectColumn formSelectColumn()
			throws MappedObjectException {
		// the factory is responsible for assembling the fully qualified column name
		FullyQualifiedColumnName fqColumn = null;
		SQLNamePart nmAlias = _aliasColumn;
		if (_calc == null) {
			SQLNamePart nmColumn = SQLNamePart.interpret(_nameColumn);
			if (_aliasSource == null) {
				fqColumn = new SourceColumnName(nmColumn);
			} else {
				fqColumn = new SourceColumnName(nmColumn, _aliasSource);
			}
		} else {
			fqColumn = new SourceColumnExpr(_calc);
			// the referenced column name becomes the alias
			nmAlias = SQLNamePart.interpret(_nameColumn);
		}
		if (nmAlias == null) {
			return new SelectColumn(fqColumn);
		} else {
			return new SelectColumn(fqColumn, nmAlias);
		}
	}
	
	protected String getParseFormatString() {
		return _formatParse;
	}
	
	protected void observeCreatedProperty(DiagnosticBehavior diag, MappedObjectDataSourceProperty property) {
		diag.observe(cb -> {
			cb.appendContent("creating property for field ").appendContent(_field.getName());
			cb.appendContent("\ncolumn ").appendContent(_nameColumn);
			cb.appendContent("\nproperty ").appendContent(property.getClass().getSimpleName());
		});
	}

	@Override
	public abstract MappedObjectDataSourceProperty create(ClassKey keyForObject, DiagnosticBehavior diag)
			throws MappedObjectException;
}
