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
package srojak.numerics.nullable.chrstcs;

import srojak.numerics.nullable.NullablePropertyClassCts;

/**
 * @author Stephen
 *
 */
public class NullableCts {

	public static final NullablePropertyClassCts N_BOOLEAN
			= new NullableBooleanCts();
	public static final NullablePropertyClassCts N_INT
			= new NullableIntCts();
	public static final NullablePropertyClassCts N_INT_MUTABLE
			= new NullableIntMutableCts();
	public static final NullablePropertyClassCts N_SMALLINT
			= new NullableSmallintCts();
	public static final NullablePropertyClassCts N_SMALLINT_MUTABLE
			= new NullableSmallintMutableCts();
	public static final NullablePropertyClassCts N_TINYINT
			= new NullableTinyintCts();
	public static final NullablePropertyClassCts N_TINYINT_MUTABLE
			= new NullableTinyintMutableCts();
	public static final NullablePropertyClassCts N_LONG
			= new NullableLongCts();
	public static final NullablePropertyClassCts N_LONG_MUTABLE
			= new NullableLongMutableCts();
	public static final NullablePropertyClassCts N_BIGINT
			= new NullableBigIntCts();
	public static final NullablePropertyClassCts N_DOUBLE
			= new NullableDoubleCts();
	public static final NullablePropertyClassCts N_FLOAT
			= new NullableFloatCts();
	public static final NullablePropertyClassCts N_DECIMAL
			= new NullableDecimalCts();
	public static final NullablePropertyClassCts N_DATE_TIME
			= new NullableDateTimeCts();
	public static final NullablePropertyClassCts N_DATE_TIME_OFFSET
			= new NullableDateTimeOffsetCts();
	public static final NullablePropertyClassCts N_DATE
			= new NullableDateCts();
	public static final NullablePropertyClassCts N_TIME
			= new NullableDurationCts();
	public static final NullablePropertyClassCts N_UUID
			= new NullableUUIDCts();
	public static final NullablePropertyClassCts N_ENUM_NOT_ENCODED
			= new NullableEnumNotEncdCts();
	public static final NullablePropertyClassCts N_ENCODED_INT
			= new NullableEncodedIntCts();
	public static final NullablePropertyClassCts N_ENCODED_TEXT
			= new NullableEncodedTextCts();
	public static final NullablePropertyClassCts N_OBJECT
			= new NullableOfCts();
}
