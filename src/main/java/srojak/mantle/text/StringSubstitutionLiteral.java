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
public class StringSubstitutionLiteral
		extends StringSubstCommonBase
		implements StringSubstitution {
	private final String _from;
	private final String _to;
	private final Predicate<String> _matcher;
	
	StringSubstitutionLiteral(String strFrom, String strTo, boolean bCaseSensitive) {
		Objects.requireNonNull(strFrom, "strFrom");
		Objects.requireNonNull(strTo, "strTo");
		_from = strFrom;
		_to = strTo;
		_matcher = bCaseSensitive ? s -> _from.equals(s)
				: s -> _from.equalsIgnoreCase(s);
	}

	@Override
	public String from() {
		return _from;
	}

	@Override
	protected boolean matches(String strText) {
		return _matcher.test(strText);
	}

	@Override
	protected String substitute() {
		return _to;
	}

	@Override
	public String toString() {
		return "replace(from=" + _from + ", to=" + _to + ")";
	}
}
