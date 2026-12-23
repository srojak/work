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

import java.util.Objects;

import srojak.core.excepts.TokenParseException;
import srojak.mantle.collections.NamedTokenMap;
import srojak.mantle.functional.NamedTokenMapConsumer;
import srojak.mantle.io.FileReaderSessionInfo;

/**
 * @author Stephen Rojak
 *
 */
public class VisibleFileColumnsLineReaderSession
		extends AbstractFileMappedLineReaderSession {
	private final NamedTokenMapConsumer _consumer;

	/**
	 * 
	 */
	public VisibleFileColumnsLineReaderSession(FileLineColumnProvider providerColumns,
			NamedTokenMapConsumer consumerLine) {
		super(providerColumns);
		Objects.requireNonNull(consumerLine, "consumerLine");
		_consumer = consumerLine;
	}

	@Override
	protected void processLine(FileReaderSessionInfo infoSession, NamedTokenMap mapTokens) throws TokenParseException {
		_consumer.accept(infoSession, mapTokens);
	}

}
