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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableDate;
import srojak.numerics.nullable.text.NullableDateTextReader;
import srojak.numerics.nullable.text.NullableIsoDateTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedTemporalProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableDateValueBinding;

/**
 * @author Stephen
 *
 */
public class MappedDateProperty 
		extends AbstractMappedTemporalProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 */
	public MappedDateProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.DATE);
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableDate.fromNull();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) 
			throws SQLException {
		LocalDate dtValue = rset.getObject(_refColumn, LocalDate.class);
		if (rset.wasNull()) {
			return NullableDate.fromNull();
		} else {
			return NullableDate.from(dtValue);
		}
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance)
			throws ValueBindingException {
		NullableDate nble = getFieldValueAs(instance, NullableDate.class);
		checkNullState(nble);
		return new NullableDateValueBinding(_refColumn, nble);
	}

	@Override
	protected NullableTextReaderCommon createTextReader() {
		final DateTimeFormatter fmt = formatter();
		if (fmt == null) {
			return new NullableIsoDateTextReader();
		} else {
			return new NullableDateTextReader((lcl, cs) -> fmt.localizedBy(lcl));
		}
	}
}
