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
import java.math.BigInteger;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableBigInt;
import srojak.numerics.nullable.text.NullableBigIntTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedComparableProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableBigIntValueBinding;

/**
 * @author Stephen Rojak
 *
 */
public final class MappedBigIntProperty 
		extends AbstractMappedComparableProperty {

	/**
	 * @param field
	 * @param strColumnRefName
	 * @param columnSelect
	 * @param flagsSource
	 * @param sqlType
	 */
	public MappedBigIntProperty(Field field, String strColumnRefName, SelectColumn columnSelect,
			FlagsIntTest flagsSource) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.DECIMAL);
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance) throws ValueBindingException {
		NullableBigInt nble = getFieldValueAs(instance, NullableBigInt.class);
		checkNullState(nble);
		return new NullableBigIntValueBinding(_refColumn, nble);
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableBigInt.fromNull();
	}

	@Override
	protected NullableTextReaderCommon createTextReader() {
		return new NullableBigIntTextReader();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) throws SQLException {
		BigDecimal decValue = rset.getBigDecimal(_refColumn);
		if (decValue == null) {
			return NullableBigInt.fromNull();
		} else {
			BigInteger value = decValue.toBigIntegerExact();
			return NullableBigInt.from(value);
		}
	}

}
