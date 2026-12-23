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

import srojak.core.collections.OrderedList;
import srojak.mantle.io.FileReaderSessionInfo;

/**
 * @author Stephen Rojak
 *
 */
public class FileLineDeclaredFixedCountColumns
		extends AbstractFileLineColumnProvider {
	private int _lineCount;

	public FileLineDeclaredFixedCountColumns(OrderedList<String> listColumns,
			int nHeaderLines) {
		super();
		if (nHeaderLines < 0) {
			throw new IllegalArgumentException("nHeaderLines cannot be negative");
		}
		_lineCount = nHeaderLines;
		acceptColumnList(listColumns);
		if (_lineCount == 0) {
			_fDeclaresDone.set();
		}
	}

	@Override
	public void processHeaderLine(FileReaderSessionInfo infoSession, OrderedList<String> listTokens) {
		// we don't need the content of the lines,
		// we just need to count them off
		if (!_fDeclaresDone.isSet()) {
			if (--_lineCount <= 0) {
				_fDeclaresDone.set();
			}
		}		
	}
}
