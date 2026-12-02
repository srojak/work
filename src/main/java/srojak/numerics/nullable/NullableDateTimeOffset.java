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
package srojak.numerics.nullable;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Objects;

import srojak.core.excepts.NullValueException;
import srojak.numerics.HasTimeZone;
import srojak.numerics.NullableComparable;
import srojak.numerics.TemporalValue;

/**
 * @author Stephen
 *
 */
public sealed interface NullableDateTimeOffset 
		extends NullableComparable<NullableDateTimeOffset>,
			TemporalValue, HasTimeZone
		permits NullableDateTimeOffsetValue {
	// TODO find other useful operations

	/**
	 * Get the value of the object, if it is not {@code null}.
	 * @return the value of the object.
	 * @throws NullValueException if the object is {@code null}.
	 */
	OffsetDateTime value();
	
	default Comparator<NullableDateTimeOffset> getComparator() {
		return new NullableGenericComparator<NullableDateTimeOffset>();
	}
	
	public static NullableDateTimeOffset fromNonNull(OffsetDateTime odtValue) {
		Objects.requireNonNull(odtValue, "odtValue");
		return new NullableDateTimeOffsetValue(odtValue);
	}
	
	public static NullableDateTimeOffset fromNull() {
		return new NullableDateTimeOffsetValue();
	}
	
	public static NullableDateTimeOffset parseIso(String strInput) {
		return NullableDateTimeOffsetValue.parseIso(strInput);
	}
	
	public static NullableDateTimeOffset parse(String strInput, DateTimeFormatter formatter) {
		return NullableDateTimeOffsetValue.parse(strInput, formatter);
	}
	
	public static NullableDateTimeOffset parseAndSetZone(String strInput, 
			DateTimeFormatter formatter, ZoneId idZone) {
		return NullableDateTimeOffsetValue.parseAndSetZone(strInput, formatter, idZone);
	}
}
