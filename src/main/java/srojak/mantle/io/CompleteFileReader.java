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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.function.BiConsumer;

import srojak.core.functional.IOSupplier;
import srojak.core.observe.ObservedActivity;
import srojak.core.result.XResult;
import srojak.core.result.XResultStatusCarrier;
import srojak.mantle.text.CharsetRules;

/**
 * @author Stephen Rojak
 *
 */
public class CompleteFileReader {
	private final StringBuilder _sbText;

	/**
	 * 
	 */
	public CompleteFileReader() {
		_sbText = new StringBuilder();
	}
	
	public String getLastText() {
		return _sbText.toString();
	}

	private void enterLineDirect(String strLine) {
		_sbText.append(strLine);
		_sbText.append("\n");
	}
	
	private void enterLineTranslated(Charset charset, String strLine) {
		byte[] buf = strLine.getBytes(charset);
		_sbText.append(new String(buf, StandardCharsets.ISO_8859_1));
		_sbText.append("\n");
	}
	
	public XResult readFrom(IOSupplier<InputStream> supplierStream, Locale lcl, Charset charset) {
		Objects.requireNonNull(supplierStream, "supplierStream");
		Objects.requireNonNull(lcl, "lcl");
		Objects.requireNonNull(charset, "charset");
		XResultStatusCarrier result = new XResultStatusCarrier(ObservedActivity.READ_FROM_FILE);
		boolean bSimpleCopy = CharsetRules.canCharsetBeSimplyCopied(charset);
		BiConsumer<Charset, String> consumerLine
			= bSimpleCopy ? (cs, s) -> enterLineDirect(s) : (cs, s) -> enterLineTranslated(cs, s);
		_sbText.setLength(0);
		try (InputStream streamIn = supplierStream.get()) {
			InputStreamReader readerStream = new InputStreamReader(streamIn, charset);
			BufferedReader reader = new BufferedReader(readerStream);
			while (true) {
				String strLine = reader.readLine();
				if (strLine == null) {
					break;
				}
				consumerLine.accept(charset, strLine);
			}
			result.setValid();
		} catch (IOException exc) {
			if (!result.isValid()) {
				result.caughtException(exc);
			}
		}
		return result;
	}
}
