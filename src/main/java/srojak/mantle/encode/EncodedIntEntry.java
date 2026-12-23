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
package srojak.mantle.encode;

import srojak.numerics.nullable.encode.EncodedIntAndDescription;

/**
 * @author Stephen Rojak
 *
 */
class EncodedIntEntry
		extends AbstractEncodedEntry
		implements EncodedIntAndDescription {
	private final int _value;

	public EncodedIntEntry(int value, String strDescription) {
		super(strDescription);
		_value = value;
	}
	
	@Override
	public int value() {
		return _value;
	}
	
	public boolean isValueEqual(int nValue) {
		return _value == nValue;
	}
}
