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
import java.util.function.Predicate;

import srojak.core.collections.OrderedMutableList;

/**
 * @author Stephen
 *
 */
public class StringSubstitutionPair
		implements StringSubstitution {
	String _from;
	String _to;
	
	StringSubstitutionPair(String strFrom, String strTo) {
		Objects.requireNonNull(strFrom, "strFrom");
		Objects.requireNonNull(strTo, "strTo");
		_from = strFrom;
		_to = strTo;
	}

	@Override
	public String from() {
		return _from;
	}

	@Override
	public String to() {
		return _to;
	}

	@Override
	public boolean applyTo(OrderedMutableList<String> list, boolean bCaseSensitive) {
		Objects.requireNonNull(list, "list");
		Predicate<String> finder = bCaseSensitive ? s -> _from.equals(s)
				: s -> _from.equalsIgnoreCase(s);
		int index = list.indexWhere(finder);
		if (index >= 0) {
			list.replace(index, _to);
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String toString() {
		return "replace(from=" + _from + ", to=" + _to + ")";
	}
}
