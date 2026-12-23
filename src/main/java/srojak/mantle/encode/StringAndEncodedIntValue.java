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

import java.util.Objects;

import srojak.numerics.nullable.encode.StringAndEncodedInt;

/**
 * @author Stephen Rojak
 *
 */
class StringAndEncodedIntValue
		extends AbstractEncodedEntry
		implements StringAndEncodedInt {
	private final String _key;
	private final int _value;

	/**
	 * 
	 */
	public StringAndEncodedIntValue(String strKey, int nValue, String strDescription) {
		super(strDescription);
		Objects.requireNonNull(strKey, "strKey");
		_key = strKey;
		_value = nValue;
	}

	@Override
	public int value() {
		return _value;
	}

	@Override
	public String key() {
		return _key;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("encoding[key=");
		sb.append(_key);
		sb.append(", value=");
		sb.append(_value);
		if (!isDescriptionBlank()) {
			sb.append(" (");
			sb.append(description());
			sb.append(')');
		}
		sb.append(']');
		return sb.toString();
	}

}
