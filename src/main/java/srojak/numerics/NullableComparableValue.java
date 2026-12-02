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

import srojak.core.excepts.IncommensurableValuesException;
import srojak.core.excepts.NullValueException;

/**
 * @author Stephen
 *
 */
public interface NullableComparableValue 
		extends NullableValue {

	/**
     * Compares this object with the specified object for order.  Returns a
     * negative integer, zero, or a positive integer as this object is less
     * than, equal to, or greater than the specified object.
     * 
     * If comparisons between different types,
     * such as {@code NullableDouble} and {@code NullableFloat},
     * are allowed, they must be implemented symmetrically.
     * 
     * @param other The other object to which to compare.
     * @return A negative integer, zero, or a positive integer as this object
     * 	is less than, equal to, or greater than the specified object.
     * @throws NullPointerException if the specified object <i>reference</i> is {@code null}.
     * @throws NullValueException if at least one operand is {@code null}.
	 * @throws IncommensurableValuesException if this object is not of the same data type
	 * 	as {@code other}. 
	 */
	int compareValueTo(NullableComparableValue other);
}
