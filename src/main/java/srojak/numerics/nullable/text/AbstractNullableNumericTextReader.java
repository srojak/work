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
import java.text.NumberFormat;
import java.util.Locale;

import srojak.numerics.NullableValue;

/**
 * @author Stephen
 *
 */
public abstract class AbstractNullableNumericTextReader<N extends NullableValue>
		extends AbstractNullableTextReader<N> {
	protected NumberFormat _format;

	/**
	 * 
	 */
	public AbstractNullableNumericTextReader() {
		_format = null;
	}

	@Override
	public void prepare(Locale lcl, Charset charset) {
		super.prepare(lcl, charset);
		if (_flags.test(FLAGS_INT_TYPE)) {
			_format = NumberFormat.getIntegerInstance(lcl);
		} else {
			_format = NumberFormat.getNumberInstance(lcl);
		}
	}

	@Override
	public void reset() {
		super.reset();
		_format = null;
	}

}
