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

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalQuery;
import java.util.Comparator;
import java.util.Objects;

import srojak.core.excepts.NullValueException;
import srojak.numerics.NullableComparableValue;
import srojak.numerics.OrderedComparison;
import srojak.numerics.nullable.chrstcs.NullableCts;

/**
 * @author Stephen
 *
 */
public final class NullableDateTimeOffsetValue 
		extends AbstractNullableComparableValue 
		implements NullableDateTimeOffset {
	private final OffsetDateTime _value;
	
	NullableDateTimeOffsetValue(OffsetDateTime odtValue) {
		super(false);
		Objects.requireNonNull(odtValue, "odtValue");
		_value = odtValue;
	}

	NullableDateTimeOffsetValue() {
		super(true);
		_value = OffsetDateTime.MIN;
	}

	@Override
	public NullableBoolean compareTo(OrderedComparison comparison, NullableDateTimeOffset other) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableCts.N_DATE_TIME_OFFSET;
	}

	@Override
	public boolean isEqual(NullableDateTimeOffset obj) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int compareTo(NullableDateTimeOffset o) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String formatUsing(DateTimeFormatter formatter) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ZoneId timeZone() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OffsetDateTime value() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _value;
	}

	@Override
	protected int compareToNonNull(NullableComparableValue other) {
		// TODO Auto-generated method stub
		return 0;
	}

	/**
	 * Return a hash code for the object.
	 * @return A hash code for the instance.
	 */
	@Override
	public int hashCode() {
		if (_isNull) {
			return 0;
		} else {
			return _value.hashCode();
		}
	}

	/**
	 * Test another object for equality to the current object.
	 * @return {@code true} if the other object should be considered equal.
	 *  
	 * This will not return {@code true} if {@code obj} is the same as {@code this}
	 *  and the object is {@code null}.
	 */
	@Override
	public boolean equals(Object obj) {
		if (_isNull || obj == null) {
			return false;
		} else if (obj instanceof NullableDateTimeOffset other) {
			return isEqual(other);
		} else if (obj instanceof OffsetDateTime other) {
			return _value.equals(other);
		} else {
			return false;
		}
	}

	/**
	 * Return a string representation of the current object.
	 * @return Either "null" or the string representation of the object's value.
	 */
	@Override
	public String toString() {
		if (_isNull) {
			return STR_NULL;
		} else {
			return _value.toString();
		}
	}

	/**
	 * Clone the current object.
	 * @return another instance with the same properties as this object.
	 */
	@Override
	protected Object clone() 
			throws CloneNotSupportedException {
		if (_isNull) {
			return new NullableDateTimeOffsetValue();
		} else {
			return new NullableDateTimeOffsetValue(_value);
		}
	}
	
	/**
	 * Parse a string in ISO-8601 format.
	 * 
	 * Example: @{code "2026-11-12T14:30:00-06:00[America/Chicago]" }
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @return A {@code NullableDateTime} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
     * @throws DateTimeParseException if the input does not contain a parseable representation
	 * 	of a {@code ZonedDateTime} or "null"
	 * @see ZonedDateTime#parse(CharSequence);
	 */
	static NullableDateTimeOffset parseIso(String strInput) {
		Objects.requireNonNull(strInput, "strInput");
		if (strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL)) {
			return new NullableDateTimeOffsetValue();
		} else {
			return new NullableDateTimeOffsetValue(OffsetDateTime.parse(strInput));
		}		
	}
	
	/**
	 * Parse a text string using a formatter.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param formatter The formatter to use for parsing.
	 * @return A {@code NullableDateTime} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
     * @throws DateTimeParseException if the input does not contain a parseable representation
	 * 	of a {@code ZonedDateTime} or "null"
	 * @see ZonedDateTime#parse(CharSequence, DateTimeFormatter)
	 * @see DateTimeFormatter#parse(CharSequence, TemporalQuery)
	 */
	static NullableDateTimeOffset parse(String strInput, DateTimeFormatter formatter) {
		Objects.requireNonNull(strInput, "strInput");
		Objects.requireNonNull(formatter, "formatter");
		if (strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL)) {
			return new NullableDateTimeOffsetValue();
		} else {
			return new NullableDateTimeOffsetValue(formatter.parse(strInput, OffsetDateTime::from));
		}		
	}
	
	/**
	 * Parse a text string using a formatter and apply a time zone setting.
	 * @param strInput The string representation of the value.
	 * 	If the string is empty or "null", it is recognized as null.
	 * @param formatter The formatter to use for parsing.
	 * @param idZone The {@code ZoneId} to assign.
	 * @return A {@code NullableDateTime} containing the parsed value.
	 * @throws NullPointerException if {@code strInput} is itself {@code null}.
     * @throws DateTimeParseException if the input does not contain a parseable representation
	 * 	of a {@code LocalDateTime} or "null"
	 * @see LocalDateTime#parse(CharSequence, DateTimeFormatter)
	 * @see DateTimeFormatter#parse(CharSequence, java.text.ParsePosition)
	 */
	static NullableDateTimeOffset parseAndSetZone(String strInput, DateTimeFormatter formatter, ZoneId idZone) {
		Objects.requireNonNull(strInput, "strInput");
		Objects.requireNonNull(formatter, "formatter");
		Objects.requireNonNull(idZone, "idZone");
		if (strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL)) {
			return new NullableDateTimeOffsetValue();
		} else {
			LocalDateTime dtLocal = formatter.parse(strInput, LocalDateTime::from);
			return new NullableDateTimeOffsetValue(dtLocal.atZone(idZone).toOffsetDateTime());
		}		
	}
}
