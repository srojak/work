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
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableDateTimeOffset;
import srojak.numerics.nullable.text.NullableDateTimeOffsetTextReader;
import srojak.numerics.nullable.text.NullableIsoDateTimeOffsetTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedTemporalProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableDateTimeOffsetValueBinding;

/**
 * @author Stephen
 *
 */
public class MappedDateTimeOffsetProperty 
		extends AbstractMappedTemporalProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 */
	public MappedDateTimeOffsetProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.TIMESTAMP_WITH_TIMEZONE);
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance) throws ValueBindingException {
		NullableDateTimeOffset nble = getFieldValueAs(instance, NullableDateTimeOffset.class);
		checkNullState(nble);
		return new NullableDateTimeOffsetValueBinding(_refColumn, nble);
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableDateTimeOffset.fromNull();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) throws SQLException {
		OffsetDateTime odt = rset.getObject(_refColumn, OffsetDateTime.class);
		if (rset.wasNull()) {
			return NullableDateTimeOffset.fromNull();
		} else {
			return NullableDateTimeOffset.fromNonNull(odt);
		}
	}

	@Override
	protected NullableTextReaderCommon createTextReader() {
		final DateTimeFormatter fmt = formatter();
		if (fmt == null) {
			return new NullableIsoDateTimeOffsetTextReader();
		} else {
			return new NullableDateTimeOffsetTextReader((lcl, cs) -> fmt.localizedBy(lcl));
		}
	}

}
