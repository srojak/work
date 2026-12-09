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

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Objects;

import srojak.core.CoreCommonStrings;

/**
 * @author Stephen
 *
 */
class NullableParseMethods
		implements CoreCommonStrings {
	
	
	public static boolean isParseInputNull(String strInput) {
		return strInput == null || strInput.isEmpty() || strInput.equalsIgnoreCase(STR_NULL);
	}

	public static Number parseNumber(Class<?> classTarget, String strInput,
				NumberFormat format, ParsePosition posParse) {
		Objects.requireNonNull(classTarget, "classTarget");
		Objects.requireNonNull(strInput, "strInput");
		Objects.requireNonNull(format, "format");
		Objects.requireNonNull(posParse, "posParse");
		Number value = format.parse(strInput, posParse);
		if (value == null) {
			throw new NumberFormatException("cannot parse \"" + strInput + "\" as " + classTarget.getSimpleName());
		}
		return value;
	}
	
	public static BigDecimal parseDecimal(String strInput, 
			DecimalFormat format, ParsePosition posParse) {
		Objects.requireNonNull(strInput, "strInput");
		Objects.requireNonNull(format, "format");
		Objects.requireNonNull(posParse, "posParse");
		BigDecimal value = (BigDecimal) format.parse(strInput, posParse);
		if (value == null) {
			throw new NumberFormatException("cannot parse \"" + strInput + "\" as BigDecimal");
		}
		return value;
	}
}
