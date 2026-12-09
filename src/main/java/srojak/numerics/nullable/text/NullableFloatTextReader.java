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

import java.text.ParsePosition;

import srojak.numerics.nullable.NullableFloat;

/**
 * @author Stephen
 *
 */
public class NullableFloatTextReader 
		extends AbstractNullableNumericTextReader<NullableFloat> {

	/**
	 * 
	 */
	public NullableFloatTextReader() {
		super();
	}

	@Override
	public NullableFloat readTyped(String strToken) {
		ParsePosition pos = new ParsePosition(0);
		NullableFloat nble = NullableFloat.parse(strToken, _format, pos);
		if (!nble.isNull()) {
			if (pos.getIndex() < strToken.length()) {
				throw new NumberFormatException("incomplete parse of \"" + strToken + "\"");
			}
		}
		return nble;
	}
}
