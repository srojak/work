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
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableDateTime;
import srojak.numerics.nullable.text.NullableDateTimeTextReader;
import srojak.numerics.nullable.text.NullableIsoDateTimeTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.SQLCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedTemporalProperty;
import srojak.sql.mapobj.properties.MappedObjectTimeZonedProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableDateTimeValueBinding;

/**
 * @author Stephen
 *
 */
public final class MappedDateTimeProperty
		extends AbstractMappedTemporalProperty
		implements MappedObjectTimeZonedProperty {
	private ZoneId _idZone;

	/**
	 * @param field
	 * @param strColumnName
	 */
	public MappedDateTimeProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.TIMESTAMP);
		_idZone = SQLCommon.getServerZone();
	}

	@Override
	public void setTimeZone(ZoneId idZone) {
		Objects.requireNonNull(idZone, "idZone");
		_idZone = idZone;
	}

	@Override
	public ZoneId timeZone() {
		return _idZone;
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableDateTime.fromNull();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset)
			throws SQLException {
		LocalDateTime dtIn = rset.getObject(_refColumn, LocalDateTime.class);
		if (rset.wasNull()) {
			return NullableDateTime.fromNull();
		} else {
			ZonedDateTime zdtValue = dtIn.atZone(_idZone);
			return NullableDateTime.from(zdtValue);
		}
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance)
			throws ValueBindingException {
		NullableDateTime nble = getFieldValueAs(instance, NullableDateTime.class);
		checkNullState(nble);
		return new NullableDateTimeValueBinding(_refColumn, nble);
	}

	@Override
	protected NullableTextReaderCommon createTextReader() {
		final DateTimeFormatter fmt = formatter();
		if (fmt == null) {
			return new NullableIsoDateTimeTextReader();
		} else {
			return new NullableDateTimeTextReader((lcl, cs) -> fmt.localizedBy(lcl));
		}
	}
}
