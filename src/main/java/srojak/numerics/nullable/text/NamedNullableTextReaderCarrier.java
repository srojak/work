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

import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsShortTest;
import srojak.numerics.NullableValue;

/**
 * @author Stephen
 *
 */
public class NamedNullableTextReaderCarrier
		implements NamedNullableTextReader {
	private final String _name;
	private final NullableTextReaderCommon _reader;

	/**
	 * 
	 */
	public NamedNullableTextReaderCarrier(String strName, NullableTextReaderCommon reader) {
		Objects.requireNonNull(strName, "strName");
		if (strName.isBlank()) {
			throw new IllegalArgumentException("strName is blank");
		}
		Objects.requireNonNull(reader, "reader");
		_name = strName;
		_reader = reader;
	}

	@Override
	public boolean isNameEqual(String strName) {
		return _name.equalsIgnoreCase(strName);
	}

	@Override
	public String getName() {
		return _name;
	}

	@Override
	public ClassKey textReaderClass() {
		return new ClassKey(_reader.getClass());
	}

	@Override
	public FlagsShortTest flags() {
		return _reader.flags();
	}

	@Override
	public void prepare(Locale lcl, Charset charset) {
		_reader.prepare(lcl, charset);
	}

	@Override
	public void reset() {
		_reader.reset();
	}

	@Override
	public NullableValue read(String strToken) {
		return _reader.read(strToken);
	}

}
