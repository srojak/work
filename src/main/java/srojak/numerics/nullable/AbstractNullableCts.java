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

import srojak.core.keys.InterfaceKey;

/**
 * @author Stephen
 *
 */
public abstract class AbstractNullableCts 
		implements NullablePropertyClassCts {
	private final InterfaceKey _key;
	
	protected AbstractNullableCts(Class<?> classIntf) {
		_key = new InterfaceKey(classIntf);
	}
	
	@Override
	public InterfaceKey key() {
		return _key;
	}

	@Override
	public boolean isKeyEqual(InterfaceKey key) {
		return _key.equals(key);
	}

	@Override
	public boolean isImmutable() {
		return true;
	}

	@Override
	public boolean isCollated() {
		return false;
	}
}
