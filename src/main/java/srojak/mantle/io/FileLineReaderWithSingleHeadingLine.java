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

import srojak.core.CoreCommonStrings;
import srojak.core.collections.OrderedArrayList;
import srojak.core.collections.OrderedLinkedList;
import srojak.core.collections.OrderedList;
import srojak.core.collections.OrderedMutableList;
import srojak.core.functional.IOSupplier;
import srojak.core.observe.ObservedActivity;
import srojak.core.result.XResult;
import srojak.mantle.collections.NamedTokenMapContainer;
import srojak.mantle.functional.HeadingListPostProcessor;
import srojak.mantle.functional.NamedTokenMapConsumer;
import srojak.mantle.text.TextLineTokenizer;

/**
 * @author Stephen
 *
 */
public class FileLineReaderWithSingleHeadingLine 
		extends AbstractFileLineTokensReader
		implements CoreCommonStrings {
	private OrderedList<String> _listHeaders;
	private HeadingListPostProcessor _postProc;
	private NamedTokenMapConsumer _consumerTokens;

	/**
	 * @param scanner
	 * @param charComment
	 */
	public FileLineReaderWithSingleHeadingLine(TextLineTokenizer scanner, char charComment) {
		super(scanner, charComment);
	}

	/**
	 * @param scanner
	 */
	public FileLineReaderWithSingleHeadingLine(TextLineTokenizer scanner) {
		super(scanner);
	}

	@Override
	protected void processLine(FileReaderSession session, boolean isFirst, String strLine) {
		OrderedMutableList<String> listTokens = new OrderedLinkedList<String>();
		_scanner.reset();
		if (_scanner.processLine(strLine, isFirst, listTokens)) {
			if (isFirst) {
				_postProc.postProcess(session.locale(), session.charset(), listTokens);
				_listHeaders = new OrderedArrayList<String>(listTokens);
			} else if (_listHeaders == null) {
				throw new IllegalStateException("no list of headers");
			} else {
				NamedTokenMapContainer mapTokens = new NamedTokenMapContainer(session.locale(), session.charset());
				mapTokens.zip(_listHeaders, listTokens);
				_consumerTokens.accept(session.lineNumber(), mapTokens);
			}
		}
	}
	
	public XResult readFrom(IOSupplier<InputStream> supplierStream, Locale lcl, Charset charset, 
			HeadingListPostProcessor postProcHeading,
			NamedTokenMapConsumer consumerTokens) {
		Objects.requireNonNull(supplierStream, "supplierStream");
		Objects.requireNonNull(lcl, "lcl");
		Objects.requireNonNull(charset, "charset");
		Objects.requireNonNull(postProcHeading, "postProcHeading");
		Objects.requireNonNull(consumerTokens, "consumerTokens");
		_postProc = postProcHeading;
		_consumerTokens = consumerTokens;
		return readAndProcessLines(ObservedActivity.READ_FROM_FILE, supplierStream, lcl, charset);
	}
}
