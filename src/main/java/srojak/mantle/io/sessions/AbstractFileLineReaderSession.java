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
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import srojak.core.collections.OrderedList;
import srojak.core.excepts.TokenParseException;
import srojak.core.text.LineInitialCharacterAction;
import srojak.mantle.io.FileReaderSessionInfo;
import srojak.mantle.io.LineContent;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractFileLineReaderSession 
		implements FileLineReaderSession {
	private final List<LineInitialCharacterAction> _listLineActions;

	protected AbstractFileLineReaderSession() {
		_listLineActions = new LinkedList<LineInitialCharacterAction>();		
	}
	
	public void addLineAction(LineInitialCharacterAction action) {
		Objects.requireNonNull(action, "action");
		_listLineActions.add(action);
	}
	
	@Override
	public void start(Locale lcl, Charset charset) {
		// base class method does nothing
	}
	
	@Override
	public boolean tryProcessFullLine(FileReaderSessionInfo infoSession, String strLine) {
		for (LineInitialCharacterAction actionLine : _listLineActions) {
			if (strLine.charAt(0) == actionLine.initialCharacter()) {
				actionLine.process(infoSession, strLine);
				return true;
			}
		}
		return false;
	}
	
	@Override
	public abstract LineContent processLine(FileReaderSessionInfo infoSession, OrderedList<String> listTokens)
			throws TokenParseException;
	
	@Override
	public void completed() {
		// base class method does nothing
	}
}
