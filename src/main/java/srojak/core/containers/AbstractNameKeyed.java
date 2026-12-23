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

import srojak.core.NameEquatable;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractNameKeyed 
		extends AbstractNamedObject 
		implements NameEquatable {

	/**
	 * @param strName
	 */
	public AbstractNameKeyed(String strName) {
		super(strName);
	}

	@Override
	public boolean isNameEqual(String strName) {
		return _name.equals(strName);
	}
	
	@Override
	public int hashCode() {
		return _name.hashCode();
	}
	
	protected boolean isEqualOtherInstance(AbstractNameKeyed other) {
		return _name.equals(other._name);
	}

	@Override
	public final boolean equals(Object obj) {
		if (this == obj) {
			return true;
		} else if (obj == null)
			return false;
		else if (obj instanceof AbstractNameKeyed other) {
			return isEqualOtherInstance(other);
		} else
			return false;
	}
}
