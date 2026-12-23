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
package srojak.mantle.io;

import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Objects;

import srojak.core.GlobalFormats;
import srojak.core.tools.StringMethods;
import srojak.mantle.encode.StringToEncodedIntTable;
import srojak.numerics.nullable.encode.EncodingFileStrings;
import srojak.numerics.nullable.encode.EncodingStore;

/**
 * @author Stephen Rojak
 *
 */
public class EncodingFileWriter
		extends SpecializedTextFileWriterBase
		implements EncodingFileStrings {
	private final EncodingStore _encodings;

	/**
	 * 
	 */
	public EncodingFileWriter(EncodingStore store) {
		Objects.requireNonNull(store, "store");
		_encodings = store;
	}

	@Override
	protected boolean writeTextContent(PrintWriter writer) {
		Objects.requireNonNull(writer, "writer");
		_encodings.writeSelfTo(writer);
		return true;
	}
}
