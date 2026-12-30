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

import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Optional;

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.keys.ClassKey;
import srojak.numerics.nullable.DecimalRoundingModes;
import srojak.numerics.nullable.NullableDecimal;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.annots.DecimalColumnSource;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.propimpls.MappedDecimalProperty;
import srojak.sql.names.SQLNamePart;

/**
 * @author Stephen Rojak
 *
 */
public class NullableDecimalPropertyFactory
		extends AbstractDataSourcePropertyFactory
		implements MappedDecimalPropertyFactory {
	private MathContext _ctxMath;

	/**
	 * @param classToMatch
	 */
	public NullableDecimalPropertyFactory() {
		super(NullableDecimal.class);
		_ctxMath = null;
	}

	@Override
	public void reset() {
		super.reset();
		_ctxMath = null;
	}

	@Override
	public void apply(ClassKey keyForObject, DecimalColumnSource annotColumn) 
			throws MappedObjectException {
		_nameColumn = annotColumn.name();
		if (_nameColumn.isBlank()) {
			throw new MappedObjectException(keyForObject, "column name is blank");
		}
		int nPlaces = annotColumn.places();
		Optional<RoundingMode> optRounding = DecimalRoundingModes.getModeFor(annotColumn.rounding());
		if (optRounding.isEmpty()) {
			throw new MappedObjectException(keyForObject, "unrecognized rounding mode " + annotColumn.rounding());
		}
		_ctxMath = new MathContext(nPlaces, optRounding.get());
		if (annotColumn.isNullable()) {
			_flags.set(FLAGS_NULLABLE);
		}
		if (annotColumn.isReadOnly()) {
			_flags.set(FLAGS_READONLY);
		}
		if (annotColumn.isIdentity()) {
			_flags.set(FLAGS_IDENTITY);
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
	public MappedObjectDataSourceProperty create(ClassKey keyForObject, DiagnosticBehavior diag) 
			throws MappedObjectException {
		SelectColumn columnSelect = formSelectColumn();
		MappedDecimalProperty property 
			= new MappedDecimalProperty(_field, _nameColumn, columnSelect, _flags, _ctxMath);
		applyCommonDataSource(property);
		observeCreatedProperty(diag, property);
		return property;
	}

}
