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

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;

import srojak.core.collections.OrderedList;
import srojak.core.excepts.TokenParseException;
import srojak.mantle.collections.NamedTokenMap;
import srojak.mantle.collections.NamedTokenMapContainer;
import srojak.mantle.io.FileReaderSessionInfo;
import srojak.mantle.io.LineContent;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractFileMappedLineReaderSession
		extends AbstractFileLineReaderSession {
	private final FileLineColumnProvider _provColumns;
	private Locale _locale;
	private Charset _charset;

	/**
	 * 
	 */
	public AbstractFileMappedLineReaderSession(FileLineColumnProvider providerColumns) {
		super();
		Objects.requireNonNull(providerColumns, "providerColumns");
		_provColumns = providerColumns;
	}

	@Override
	public void start(Locale lcl, Charset charset) {
		super.start(lcl, charset);
		_locale = lcl;
		_charset = charset;
	}
	
	protected void beforeFirstDataLine() {
		// base class method does nothing
	}
	
	protected abstract void processLine(FileReaderSessionInfo infoSession, NamedTokenMap mapTokens)
			throws TokenParseException;

	@Override
	public LineContent processLine(FileReaderSessionInfo infoSession, OrderedList<String> listTokens)
			throws TokenParseException {
		if (!_provColumns.hasCompletedDataHeader()) {
			_provColumns.processHeaderLine(infoSession, listTokens);
			return LineContent.HEADER;
		} else if (!_provColumns.hasValidListOfColumns()) {
			throw new IllegalStateException("no list of columns");
		} else {
			if (!infoSession.hasSeenFirstDataLine()) {
				beforeFirstDataLine();
			}
			NamedTokenMapContainer mapTokens = new NamedTokenMapContainer(_locale, _charset);
			mapTokens.zip(_provColumns.columns(), listTokens);
			processLine(infoSession, mapTokens);
			return LineContent.DATA;
		}
	}

}
