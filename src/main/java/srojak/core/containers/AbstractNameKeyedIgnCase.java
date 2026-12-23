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
package srojak.core.containers;

import java.util.Locale;

import srojak.core.NameEquatable;

/**
 * @author Stephen Rojak
 *
 */
public class AbstractNameKeyedIgnCase
		extends AbstractNamedObject 
		implements NameEquatable {

	/**
	 * @param strName
	 */
	public AbstractNameKeyedIgnCase(String strName) {
		super(strName);
	}

	@Override
	public boolean isNameEqual(String strName) {
		return _name.equalsIgnoreCase(strName);
	}
	
	@Override
	public int hashCode() {
		return _name.toLowerCase(Locale.ROOT).hashCode();
	}
	
	protected boolean isEqualOtherInstance(AbstractNameKeyedIgnCase other) {
		return _name.equalsIgnoreCase(other._name);
	}

	@Override
	public final boolean equals(Object obj) {
		if (this == obj) {
			return true;
		} else if (obj == null)
			return false;
		else if (obj instanceof AbstractNameKeyedIgnCase other) {
			return isEqualOtherInstance(other);
		} else
			return false;
	}
}
