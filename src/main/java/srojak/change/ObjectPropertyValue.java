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
package srojak.change;

import srojak.core.NameEquatable;
import srojak.core.containers.AbstractNameKeyed;

/**
 * @author Stephen Rojak
 *
 */
public class ObjectPropertyValue
		extends AbstractNameKeyed
		implements NameEquatable {
	private final Object _value;
	
	/**
	 * @param strName
	 */
	public ObjectPropertyValue(String strName, Object objValue) {
		super(strName);
		_value = objValue;
	}
	
	public Object value() {
		return _value;
	}
}
