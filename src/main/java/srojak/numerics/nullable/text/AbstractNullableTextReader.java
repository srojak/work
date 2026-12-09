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
package srojak.numerics.nullable.text;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;

import srojak.core.CoreCommonStrings;
import srojak.core.logic.FlagsShort;
import srojak.core.logic.FlagsShortTest;
import srojak.numerics.NullableValue;

/**
 * @author Stephen
 *
 */
public abstract class AbstractNullableTextReader<N extends NullableValue>
		implements NullableTextReader<N>, CoreCommonStrings {
	protected final FlagsShort _flags;
	protected Locale _locale;
	protected Charset _charset;

	/**
	 * 
	 */
	public AbstractNullableTextReader() {
		_flags = new FlagsShort();
		_locale = null;
		_charset = null;
	}

	@Override
	public FlagsShortTest flags() {
		return _flags;
	}

	@Override
	public void prepare(Locale lcl, Charset charset) {
		Objects.requireNonNull(lcl, "lcl");
		Objects.requireNonNull(charset, "charset");
		_locale = lcl;
		_charset = charset;
	}

	@Override
	public void reset() {
		_locale = null;
		_charset = null;
	}

	protected boolean isNullOrEmpty(String strToken) {
		return strToken == null || strToken.isEmpty();
	}

	@Override
	public abstract N readTyped(String strToken);

	@Override
	public NullableValue read(String strToken) {
		return readTyped(strToken);
	}
}
