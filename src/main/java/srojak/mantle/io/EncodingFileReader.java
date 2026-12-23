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

import srojak.core.functional.IOSupplier;
import srojak.core.logic.BooleanFlag;
import srojak.core.observe.ObservedActivity;
import srojak.core.result.XResult;
import srojak.core.result.XResultCarrierOf;
import srojak.core.result.XResultOf;
import srojak.core.text.LineCommentAction;
import srojak.mantle.base.SingleSessionBase;
import srojak.mantle.encode.StringToEncodedIntTable;
import srojak.mantle.io.sessions.EncodingFileLineReader;
import srojak.mantle.text.TextLineTokenizerWSDelimLtd;
import srojak.numerics.nullable.encode.EncodingFileStrings;
import srojak.numerics.nullable.encode.EncodingStore;

/**
 * @author Stephen Rojak
 *
 */
public class EncodingFileReader
		extends SingleSessionBase
		implements EncodingFileStrings {
	private final FileLineReaderCommon _readerLine;
	private final BooleanFlag _fStartedData;
	private EncodingFileLineReader _session;
	private EncodingStore _store;

	/**
	 * 
	 */
	public EncodingFileReader() {
		TextLineTokenizerWSDelimLtd scanner = new TextLineTokenizerWSDelimLtd();
		_readerLine = new FileLineReaderCommon(scanner);
		_session = new EncodingFileLineReader(scanner);
		_session.addLineAction(new LineCommentAction('#'));
		_fStartedData = new BooleanFlag(false);
		_store = null;
	}

	public XResult readFrom(IOSupplier<InputStream> supplierStream, 
			Locale lcl, Charset charset) {
		_store = null;
		start();
		XResult resultRead = _readerLine.readFrom(supplierStream, lcl, charset, _session);
		if (resultRead.isValid()) {
			_store = _session.getTable();
		}
		return resultRead;
	}
	
	public EncodingStore getStore() {
		return _store;
	}
	
	public <S extends EncodingStore> S getStoreAs(Class<S> classStore) {
		Objects.requireNonNull(classStore, "classStore");
		return classStore.cast(_store);
	}
}
