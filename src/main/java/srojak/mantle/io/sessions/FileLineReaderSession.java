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

import srojak.core.collections.OrderedList;
import srojak.core.excepts.TokenParseException;
import srojak.mantle.io.FileReaderSessionInfo;
import srojak.mantle.io.LineContent;

/**
 * @author Stephen Rojak
 *
 *
 * <h2>Responsibilities</h2>
 * * Organize line-oriented file reading information.
 * * Recognize special full lines of text by the initial character and
 * 		delegate to the appropriate full-line processor.
 * * Call the FileLineColumnProvider until the provider indicates it is done.
 * * Apply the column list from the FileLineColumnProvider to tokens from each line.
 * 
 */
public interface FileLineReaderSession {
	
	boolean tryProcessFullLine(FileReaderSessionInfo infoSession, String strLine);
	
	void start(Locale lcl, Charset charset);

	LineContent processLine(FileReaderSessionInfo infoSession, OrderedList<String> listTokens)
			throws TokenParseException;

	void completed();

}