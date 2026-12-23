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
package srojak.core.field;

import java.util.Objects;

import srojak.core.NameToken;
import srojak.core.tools.BitMethods;

/**
 * @author Stephen Rojak
 *
 */
public class SetOnceNamedValue<T> 
		extends SetOnceNamedBase 
		implements SetOnce<T> {
	private final boolean _bAllowsNull;	
	private T _value;

	/**
	 * @param token
	 */
	public SetOnceNamedValue(NameToken token, int options) {
		super(token);
		_value = null;
		_bAllowsNull = BitMethods.test(options, ALLOWS_NULL);
	}

	/**
	 * @param strName
	 */
	public SetOnceNamedValue(String strName, int options) {
		super(strName);
		_value = null;
		_bAllowsNull = BitMethods.test(options, ALLOWS_NULL);
	}

	@Override
	public boolean allowsNonNullValue() {
		return _bAllowsNull;
	}

	@Override
	public T get() {
		gettingValue();
		return _value;
	}

	@Override
	public void set(T value) {
		if (!_bAllowsNull) {
			Objects.requireNonNull(value, "value");
		}
		settingValue();
		_value = value;
	}

}
