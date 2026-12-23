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
package srojak.mantle.io.sessions;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

import srojak.core.collections.OrderedList;
import srojak.core.excepts.TextLineParseException;
import srojak.core.excepts.TokenParseException;
import srojak.core.io.FileLineReaderInfo;
import srojak.core.logic.BooleanFlag;
import srojak.core.text.LineInitCharConsumer;
import srojak.mantle.encode.EncodedTextLoader;
import srojak.mantle.encode.EncodedTextTable;
import srojak.mantle.encode.StringToEncodedIntLoader;
import srojak.mantle.encode.StringToEncodedIntTable;
import srojak.mantle.io.FileReaderSessionInfo;
import srojak.mantle.io.LineContent;
import srojak.mantle.text.TextLineTokenizerWSDelimLtd;
import srojak.numerics.nullable.encode.EncodedText;
import srojak.numerics.nullable.encode.EncodingFileStrings;
import srojak.numerics.nullable.encode.EncodingStore;
import srojak.numerics.nullable.encode.EncodingStoreLoader;

/**
 * @author Stephen Rojak
 *
 */
public class EncodingFileLineReader
		extends AbstractFileLineReaderSession 
		implements EncodingFileStrings {
	private final TextLineTokenizerWSDelimLtd _scanner;
	private final BooleanFlag _fFoundEndMark;
	private EncodingStoreReaderDescr _descr;
	private EncodingStore _store;
	private EncodingStoreLoader _loader;
	private String _name;
	private String _source;
	private LocalDateTime _ldtAsOf;
	
	private static final List<EncodingStoreReaderDescr> _listDescrs;
	
	static {
		_listDescrs = new LinkedList<EncodingStoreReaderDescr>();
		_listDescrs.add(new EncodingStoreReaderDescr(
				EncodedTextTable.class, 1,
				(n, s) -> new EncodedTextTable(n, s),
				s -> new EncodedTextLoader(s)));
		_listDescrs.add(new EncodingStoreReaderDescr(
				StringToEncodedIntTable.class, 2,
				(n, s) -> new StringToEncodedIntTable(n, s),
				s -> new StringToEncodedIntLoader(s)));
	}

	/**
	 * 
	 */
	public EncodingFileLineReader(TextLineTokenizerWSDelimLtd scanner) {
		super();
		_scanner = scanner;
		_fFoundEndMark = new BooleanFlag(false);
		_store = null;
		_name = null;
		_source = null;
		_loader = null;
		addLineAction(new LineInitCharConsumer('$', (info, line) -> processControlLine(info, line)));
	}
	
	private void processControlLine(FileLineReaderInfo info, String strLine) {
		String[] strParts = strLine.split("\s+", 3);
		if (strParts[0].equals(STR_NAME)) {
			_name = strParts[1];
		} else if (strParts[0].equals(STR_SOURCE)) {
			_source = strParts[1];
		} else if (strParts[0].equals(STR_STORE_TYPE)) {
			resolveStore(info, strParts[1]);
		} else if (strParts[0].equals(STR_AS_OF)) {
			_ldtAsOf = LocalDateTime.parse(strParts[1]);
		} else if (strParts[0].equals(STR_END)) {
			_fFoundEndMark.set();
		}
	}
	
	private void resolveStore(FileLineReaderInfo info, String strTableType) {
		try {
			Class<?> classTable = Class.forName(strTableType);
			for (EncodingStoreReaderDescr descr : _listDescrs) {
				if (descr.keyMatches(classTable)) {
					_descr = descr;
					return;
				}
			}
			throw new TextLineParseException(info.lineNumber(), "class "
					+ classTable.getName() + " not registered");
		} catch (ClassNotFoundException exc) {
			throw new TextLineParseException(info.lineNumber(), "class "
					+ strTableType + " not found", exc);
		}
	}

	protected void beforeFirstDataLine() {
		_store = _descr.createStore(_name, _source);
		_loader = _descr.createLoader(_store);
		if (_ldtAsOf != null) {
			_loader.setChanged(_ldtAsOf);
		}
		_scanner.setDelimitedTokenCount(_descr.distinctLineTokens());
	}

	@Override
	public LineContent processLine(FileReaderSessionInfo infoSession, OrderedList<String> listTokens)
			throws TokenParseException {
		if (!infoSession.hasSeenFirstDataLine()) {
			beforeFirstDataLine();
		}
		if (_fFoundEndMark.isSet()) {
			throw new TextLineParseException(infoSession.lineNumber(), "data after end mark");
		}
		if (listTokens.size() < 2) {
			throw new TextLineParseException(infoSession.lineNumber(), "incomplete line");
		}
		if (_loader.read(infoSession, listTokens)) {
			return LineContent.DATA;			
		} else {
			return LineContent.ERROR;
		}
	}

	@Override
	public void completed() {
		_loader.load();
	}
	
	public EncodingStore getTable() {
		return _store;
	}

}
