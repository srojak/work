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

import srojak.core.collections.OrderedList;
import srojak.core.excepts.TextLineParseException;
import srojak.core.excepts.TokenParseException;
import srojak.core.io.FileLineReaderInfo;
import srojak.core.logic.BooleanFlag;
import srojak.core.text.LineInitCharConsumer;
import srojak.mantle.encode.StringToEncodedIntLoader;
import srojak.mantle.encode.StringToEncodedIntTable;
import srojak.mantle.io.FileReaderSessionInfo;
import srojak.mantle.io.LineContent;
import srojak.numerics.nullable.encode.EncodingFileStrings;

/**
 * @author Stephen Rojak
 *
 */
public class EncodingFileLineReader1 
		extends AbstractFileLineReaderSession
		implements EncodingFileStrings {
	private final BooleanFlag _fFoundEndMark;
	private StringToEncodedIntTable _table;
	private String _name;
	private String _source;
	private String _tableType;
	private LocalDateTime _ldtAsOf;
	private StringToEncodedIntLoader _loader;

	/**
	 * 
	 */
	public EncodingFileLineReader1() {
		super();
		_fFoundEndMark = new BooleanFlag(false);
		_table = null;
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
			_tableType = strParts[1];
		} else if (strParts[0].equals(STR_AS_OF)) {
			_ldtAsOf = LocalDateTime.parse(strParts[1]);
		} else if (strParts[0].equals(STR_END)) {
			_fFoundEndMark.set();
		}
	}

	protected void beforeFirstDataLine() {
		_table = new StringToEncodedIntTable(_name, _source);
		_loader = new StringToEncodedIntLoader(_table);
		if (_ldtAsOf != null) {
			_loader.setChanged(_ldtAsOf);
		}
	}

	@Override
	public void completed() {
		_loader.load();
	}
	
	public StringToEncodedIntTable getTable() {
		return _table;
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

}
