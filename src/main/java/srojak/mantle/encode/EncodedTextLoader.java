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
package srojak.mantle.encode;

import java.util.LinkedList;
import java.util.Objects;

import srojak.core.collections.OrderedList;
import srojak.core.excepts.TextLineParseException;
import srojak.core.io.FileLineReaderInfo;
import srojak.numerics.nullable.encode.EncodedText;
import srojak.numerics.nullable.encode.EncodingStore;

/**
 * @author Stephen Rojak
 *
 */
public class EncodedTextLoader 
		extends EncodingStoreLoaderBase {
	private final EncodedTextTable _table;
	private final LinkedList<EncodedText> _listWork;

	/**
	 * 
	 */
	public EncodedTextLoader(EncodingStore store) {
		super();
		Objects.requireNonNull(store, "store");
		_table = (EncodedTextTable) store;
		_listWork = new LinkedList<EncodedText>();
	}
	
	public boolean define(String strText, String strDescription) {
		Objects.requireNonNull(strText, "strText");
		if (strText.isBlank()) {
			throw new IllegalArgumentException("strText is blank");
		}
		Objects.requireNonNull(strDescription, "strDescription");
		_listWork.add(new EncodedTextValue(strText, strDescription));
		return true;
	}
	
	@Override
	public boolean read(FileLineReaderInfo infoLine, OrderedList<String> listTokens) {
		Objects.requireNonNull(listTokens, "listTokens");
		if (listTokens.size() < 1) {
			throw new TextLineParseException(infoLine.lineNumber(), "incomplete line");
		}
		String strKey = listTokens.get(0);
		if (strKey.isBlank()) {
			throw new TextLineParseException(infoLine.lineNumber(), "text value is blank");
		}
		String strDescr = "";
		if (listTokens.size() == 2) {
			strDescr = listTokens.get(1);
		}
		_listWork.add(new EncodedTextValue(strKey, strDescr));
		return true;
	}

	public void load() {
		while (!_listWork.isEmpty()) {
			EncodedText entry = _listWork.removeFirst();
			_table.assign(entry);
		}
		applyChangedTo(_table);
	}
}
