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

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;

import srojak.core.collections.OrderedLinkedList;
import srojak.core.collections.OrderedMutableList;
import srojak.core.functional.IOSupplier;
import srojak.core.observe.ObservedActivity;
import srojak.core.result.XResult;
import srojak.mantle.functional.LineTokensConsumer;
import srojak.mantle.text.TextLineTokenizer;

/**
 * @author Stephen
 *
 */
public class FileLineReaderCommon
		extends AbstractFileLineTokensReader {
	private LineTokensConsumer _consumerTokens;

	/**
	 * @param scanner
	 * @param charComment
	 */
	public FileLineReaderCommon(TextLineTokenizer scanner, char charComment) {
		super(scanner, charComment);
	}

	/**
	 * @param scanner
	 */
	public FileLineReaderCommon(TextLineTokenizer scanner) {
		super(scanner);
	}

	@Override
	protected void processLine(FileReaderSession session, boolean isFirst, String strLine) {
		OrderedMutableList<String> listTokens = new OrderedLinkedList<String>();
		_scanner.reset();
		if (_scanner.processLine(strLine, isFirst, listTokens)) {
			_consumerTokens.accept(session, listTokens);
		}
	}
	public XResult readFrom(IOSupplier<InputStream> supplierStream, Locale lcl, 
			Charset charset, LineTokensConsumer consumerTokens) {
		Objects.requireNonNull(supplierStream, "supplierStream");
		Objects.requireNonNull(lcl, "lcl");
		Objects.requireNonNull(charset, "charset");
		Objects.requireNonNull(consumerTokens, "consumerTokens");
		_consumerTokens = consumerTokens;
		return readAndProcessLines(ObservedActivity.READ_FROM_FILE, supplierStream, lcl, charset);
	}
}
