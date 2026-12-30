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
package srojak.core.collections;

import java.util.EnumSet;
import java.util.Objects;

/**
 * @author Stephen Rojak
 *
 */
public class EnumSetStore<E extends Enum<E>> {
	private final EnumSet<E> _set;
	
	public EnumSetStore(Class<E> classEnum) {
		Objects.requireNonNull(classEnum, "classEnum");
		_set = EnumSet.noneOf(classEnum);
	}
	
	public boolean has(E value) {
		return _set.contains(value);
	}
	
	public void set(E value) {
		Objects.requireNonNull(value, "value");
		_set.add(value);
	}
	
	public boolean clear(E value) {
		Objects.requireNonNull(value, "value");
		return _set.remove(value);
	}
	
	public EnumSet<E> copy() {
		return EnumSet.copyOf(_set);
	}
}
