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
import srojak.numerics.nullable.encode.EncodingStore;
import srojak.numerics.nullable.encode.StringAndEncodedInt;

/**
 * @author Stephen Rojak
 *
 */
public class StringToEncodedIntLoader
		extends EncodingStoreLoaderBase {
	private final StringToEncodedIntTable _table;
	private final LinkedList<StringAndEncodedInt> _listWork;

	/**
	 * 
	 */
	public StringToEncodedIntLoader(EncodingStore store) {
		super();
		Objects.requireNonNull(store, "store");
		_table = (StringToEncodedIntTable) store;
		_listWork = new LinkedList<StringAndEncodedInt>();
	}

	public void define(String strKey, int nValue, String strDescription) {
		Objects.requireNonNull(strKey, "strKey");
		if (strKey.isBlank()) {
			throw new IllegalArgumentException("strKey is blank");
		}
		Objects.requireNonNull(strDescription, "strDescription");
		_listWork.add(new StringAndEncodedIntValue(strKey, nValue, strDescription));
	}
	
	@Override
	public boolean read(FileLineReaderInfo infoLine, OrderedList<String> listTokens) {
		Objects.requireNonNull(listTokens, "listTokens");
		if (listTokens.size() < 2) {
			throw new TextLineParseException(infoLine.lineNumber(), "incomplete line");
		}
		int valueCoded = Integer.parseInt(listTokens.get(0));
		String strKey = listTokens.get(1);
		if (strKey.isBlank()) {
			throw new TextLineParseException(infoLine.lineNumber(), "key value is blank");
		}
		String strDescr = "";
		if (listTokens.size() == 3) {
			strDescr = listTokens.get(2);
		}
		_listWork.add(new StringAndEncodedIntValue(strKey, valueCoded, strDescr));
		return true;
	}

	public void load() {
		while (!_listWork.isEmpty()) {
			StringAndEncodedInt entry = _listWork.removeFirst();
			_table.assign(entry);
		}
		applyChangedTo(_table);
	}
}
