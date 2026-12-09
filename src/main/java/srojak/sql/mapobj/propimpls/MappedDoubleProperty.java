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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableDouble;
import srojak.numerics.nullable.text.NullableDoubleTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedComparableProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableDoubleValueBinding;

/**
 * @author Stephen
 *
 */
public class MappedDoubleProperty 
		extends AbstractMappedComparableProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 */
	public MappedDoubleProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.FLOAT);
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance) 
			throws ValueBindingException {
		NullableDouble nble = getFieldValueAs(instance, NullableDouble.class);
		checkNullState(nble);
		return new NullableDoubleValueBinding(_refColumn, nble);
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableDouble.fromNull();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) throws SQLException {
		double dValue = rset.getDouble(_refColumn);
		if (rset.wasNull()) {
			return NullableDouble.fromNull();
		} else {
			return NullableDouble.from(dValue);
		}
	}

	@Override
	protected NullableTextReaderCommon createTextReader() {
		return new NullableDoubleTextReader();
	}

}
