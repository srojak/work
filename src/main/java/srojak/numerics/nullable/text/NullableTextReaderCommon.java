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

import srojak.core.logic.FlagsShortTest;
import srojak.numerics.NullableValue;

/**
 * @author Stephen
 *
 */
public interface NullableTextReaderCommon {

	FlagsShortTest flags();
	void prepare(Locale lcl, Charset charset);
	void reset();
	NullableValue read(String strToken);
	
	static final short FLAGS_FIXED = 0x1;
	static final short FLAGS_SIMPLE_COPY = 0x2;
	static final short FLAGS_INT_TYPE = 0x4;
}
