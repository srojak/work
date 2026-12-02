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
package srojak.sql;

import srojak.core.Equatable;
import srojak.numerics.NullableValue;
import srojak.numerics.OrderedComparison;
import srojak.numerics.nullable.NullableBoolean;

/**
 * @author Stephen
 *
 */
public sealed interface NullableXML 
		extends NullableValue, Equatable<NullableXML>
		permits NullableXMLValue {

	
	String text();

	boolean isEmpty();
	
	static NullableXML from(String strText) {
		if (strText == null) {
			return new NullableXMLValue();
		} else {
			return new NullableXMLValue(strText);
		}
	}
	
	static NullableXML fromNull() {
		return new NullableXMLValue();
	}
}
