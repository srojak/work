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
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Stephen Rojak
 *
 */
public class StringSubstitutionRegex
		extends StringSubstCommonBase
		implements StringSubstitution {
	private final Pattern _pattern;
	private final BiConsumer<Matcher, StringBuilder> _replacer;
	private Matcher _matcher;
	
	public StringSubstitutionRegex(String strRegex, 
			BiConsumer<Matcher, StringBuilder> consReplace, int flagsRegex) {
		Objects.requireNonNull(strRegex, "strRegex");
		if (strRegex.isBlank()) {
			throw new IllegalArgumentException("strRegex is blank");
		}
		Objects.requireNonNull(consReplace, "consReplace");
		_pattern = Pattern.compile(strRegex, flagsRegex);
		_replacer = consReplace;
		_matcher = null;
	}

	@Override
	public String from() {
		return _pattern.pattern();
	}

	@Override
	protected void reset() {
		_matcher = null;
	}

	@Override
	protected boolean matches(String strText) {
		_matcher = _pattern.matcher(strText);
		return _matcher.matches();
	}

	@Override
	protected String substitute() {
		StringBuilder sbReplace = new StringBuilder();
		_replacer.accept(_matcher, sbReplace);
		return sbReplace.toString();
	}
}
