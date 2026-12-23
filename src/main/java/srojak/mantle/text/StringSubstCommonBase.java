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
package srojak.mantle.text;

import java.util.Objects;

import srojak.core.collections.OrderedMutableList;

/**
 * @author Stephen Rojak
 *
 */
public abstract class StringSubstCommonBase
		implements StringSubstitution {
	
	protected StringSubstCommonBase() {
		
	}
	
	protected abstract boolean matches(String strText);
	
	protected abstract String substitute();
	
	protected void reset() {
		// base class method does nothing
	}

	@Override
	public String applyTo(String strText) {
		Objects.requireNonNull(strText, "strText");
		String strResult = strText;
		if (matches(strText)) {
			strResult = substitute();
		}
		reset();
		return strResult;
	}

	@Override
	public boolean applyTo(OrderedMutableList<String> list) {
		Objects.requireNonNull(list, "list");
		int index = list.indexWhere(s -> matches(s));
		if (index >= 0) {
			list.replace(index, substitute());
			reset();
			return true;
		} else {
			reset();
			return false;
		}
	}

}
