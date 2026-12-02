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

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableDateTimeOffset;
import srojak.sql.ValueBindingException;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedComparableProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableDateTimeOffsetValueBinding;

/**
 * @author Stephen
 *
 */
public class MappedDateTimeOffsetProperty 
		extends AbstractMappedComparableProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 */
	public MappedDateTimeOffsetProperty(Field field, String strColumnName, FlagsIntTest flagsSource) {
		super(field, strColumnName, flagsSource, Types.TIMESTAMP_WITH_TIMEZONE);
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance) throws ValueBindingException {
		NullableDateTimeOffset nble = getFieldValueAs(instance, NullableDateTimeOffset.class);
		checkNullState(nble);
		return new NullableDateTimeOffsetValueBinding(_nameColumn, nble);
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableDateTimeOffset.fromNull();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) throws SQLException {
		OffsetDateTime odt = rset.getObject(_nameColumn, OffsetDateTime.class);
		if (rset.wasNull()) {
			return NullableDateTimeOffset.fromNull();
		} else {
			return NullableDateTimeOffset.fromNonNull(odt);
		}
	}

}
