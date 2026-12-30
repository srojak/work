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
package srojak.sql.mapobj.propimpls;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.MathContext;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Objects;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableDecimal;
import srojak.numerics.nullable.text.NullableDecimalTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedComparableProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableDecimalValueBinding;

/**
 * @author Stephen Rojak
 *
 */
public final class MappedDecimalProperty
		extends AbstractMappedComparableProperty {
	private final MathContext _ctxMath;

	/**
	 * @param field
	 * @param strColumnRefName
	 * @param columnSelect
	 * @param flagsSource
	 * @param sqlType
	 */
	public MappedDecimalProperty(Field field, String strColumnRefName, SelectColumn columnSelect,
			FlagsIntTest flagsSource, MathContext context) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.DECIMAL);
		Objects.requireNonNull(context, "context");
		_ctxMath = context;
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance) throws ValueBindingException {
		NullableDecimal nble = getFieldValueAs(instance, NullableDecimal.class);
		checkNullState(nble);
		return new NullableDecimalValueBinding(_refColumn, nble);
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableDecimal.fromNull();
	}

	@Override
	protected NullableTextReaderCommon createTextReader() {
		return new NullableDecimalTextReader(_ctxMath);
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) throws SQLException {
		BigDecimal value = rset.getBigDecimal(_refColumn);
		if (value == null) {
			return NullableDecimal.fromNull();
		} else {
			return NullableDecimal.from(value, _ctxMath);
		}
	}

}
