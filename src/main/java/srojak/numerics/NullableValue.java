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
package srojak.numerics;

import srojak.core.CoreCommonStrings;
import srojak.numerics.nullable.NullablePropertyClassCts;

/**
 * @author Stephen
 *
 * Nullable containers for primitive values.
 * {@code null} values propagate through calculations.
 * 
 */
public interface NullableValue
		extends CoreCommonStrings {

	/**
	 * Is the value of the object {@code null}?
	 * @return {@code true} if the value of the object is {@code null}.
	 */
	boolean isNull();
	
	/**
	 * Get the defined characteristics of the class of the object.
	 * @return An object providing the characteristics of the class of the object.
	 */
	NullablePropertyClassCts getCharacteristics();
}
