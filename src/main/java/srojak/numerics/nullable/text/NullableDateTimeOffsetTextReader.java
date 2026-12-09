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
package srojak.numerics.nullable.text;

import java.time.OffsetDateTime;

import srojak.numerics.nullable.NullableDateTimeOffset;

/**
 * @author Stephen
 *
 */
public class NullableDateTimeOffsetTextReader
		extends AbstractNullableTemporalTextReader<NullableDateTimeOffset> {

	/**
	 * @param selectFormatter
	 */
	public NullableDateTimeOffsetTextReader(DateTimeFormatterSelector selectFormatter) {
		super(selectFormatter);
	}

	@Override
	public NullableDateTimeOffset readTyped(String strToken) {
		if (isNullOrEmpty(strToken) || strToken.equals(STR_NULL)) {
			return NullableDateTimeOffset.fromNull();
		} else {
			OffsetDateTime odtValue = parseAsOffsetDateTime(strToken);
			return NullableDateTimeOffset.fromNonNull(odtValue);
		}
	}

}
