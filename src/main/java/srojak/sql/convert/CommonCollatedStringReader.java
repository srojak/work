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
package srojak.sql.convert;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

import srojak.collate.Collation;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.text.NullableTextReader;
import srojak.sql.NullableCollatedString;

/**
 * @author Stephen
 *
 */
public class CommonCollatedStringReader 
		extends AbstractNullableCollatedStringReader
		implements NullableTextReader<NullableCollatedString> {
	
	private static List<Charset> _listCommonCharsets
			= List.of(StandardCharsets.US_ASCII,
					StandardCharsets.UTF_8,
					StandardCharsets.UTF_16,
					StandardCharsets.ISO_8859_1);	// Latin-1

	/**
	 * @param collation
	 */
	public CommonCollatedStringReader(Collation collation) {
		super(collation);
	}

	@Override
	public void prepare(Locale lcl, Charset charset) {
		super.prepare(lcl, charset);
		_flags.clear(FLAGS_SIMPLE_COPY);
		if (_collation.isCharsetLatin1()) {
			if (_listCommonCharsets.stream().anyMatch(c -> c.equals(charset))) {
				_flags.set(FLAGS_SIMPLE_COPY);
			}
		}
	}

	@Override
	public void reset() {
		super.reset();
		_flags.clear(FLAGS_SIMPLE_COPY);
	}

	@Override
	public NullableCollatedString readTyped(String strToken) {
		if (strToken == null || strToken.isEmpty()) {
			return NullableCollatedString.fromNull(_collation);
		} else if (_flags.test(FLAGS_SIMPLE_COPY)) {
			return NullableCollatedString.from(_collation, strToken);
		} else {
			byte[] bufXfer = strToken.getBytes(_charset);
			return NullableCollatedString.decodeFrom(_collation, bufXfer, 0, bufXfer.length);
		}
	}
}
