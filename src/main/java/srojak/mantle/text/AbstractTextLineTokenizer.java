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
package srojak.mantle.text;

import srojak.core.collections.OrderedMutableList;

/**
 * @author Stephen
 *
 */
public abstract class AbstractTextLineTokenizer
		implements TextLineTokenizer {
	protected boolean _bEscaped;
	protected boolean _bQuoted;
	protected boolean _bContinued;
	protected boolean _bCollectRemaining;

	/**
	 * 
	 */
	public AbstractTextLineTokenizer() {
		super();
		_bEscaped = false;
		_bQuoted = false;
		_bContinued = false;
		_bCollectRemaining = false;
	}

	@Override
	public void reset() {
		_bEscaped = false;
		_bQuoted = false;
		_bContinued = false;
		_bCollectRemaining = false;
	}

	@Override
	public boolean isContinued() {
		return _bContinued;
	}
	
	protected boolean allowEmptyTokens() {
		return true;
	}
	
	protected boolean isInProtectedToken() {
		return _bQuoted;
	}
	
	protected void startingToken(int nCompletedTokens) {
		// base class method does nothing
	}
	
	protected abstract boolean isUnescapedDelimiter(char c);

	protected void processChar(WorkArea work, char c) {
		// the default is to tokenize every character that gets this far
		work.startTokenIfNotActive();
		work.addToToken(c);
	}

	@Override
	public boolean processLine(String strLine, boolean bAsHeadings, OrderedMutableList<String> listTokens) {
		WorkArea work = new WorkArea(listTokens, bAsHeadings);
		for (int pos = 0; pos < strLine.length(); pos++) {
			char c = strLine.charAt(pos);
			if (_bEscaped) {
				work.startTokenIfNotActive();
				work.addToToken(c);
				_bEscaped = false;
				continue;
			}
			if (c == '\\') {
				_bEscaped = true;
				continue;
			}
			
			if (_bCollectRemaining) {
				work.addToToken(c);
				continue;
			}
			
			if (isUnescapedDelimiter(c)) {
				if (work.isActiveToken()) {
					if (isInProtectedToken()) {
						work.addToToken(c);
					} else {
						work.endToken();
					}
				} else if (allowEmptyTokens()) {
					listTokens.add("");
				}
				continue;
			}
			
			if (c == '\"') {
				if (!work.isActiveToken()) {
					work.startToken();
					_bQuoted = true;
				} else if (_bQuoted) {
					work.endToken();
					_bQuoted = false;
				} else {
					work.addToToken(c);
				}
			} else {
				processChar(work, c);
			}
		}
		
		if (work.isActiveToken()) {
			work.endToken();
		}
		
		return !listTokens.isEmpty();
	}
	
	protected class WorkArea {
		private OrderedMutableList<String> _listTokens;
		private StringBuilder _sbCurrent;
		private boolean _bHeadings;
		
		public WorkArea(OrderedMutableList<String> listTokens, boolean bAsHeadings) {
			_listTokens = listTokens;
			_sbCurrent = null;
			_bHeadings = bAsHeadings;
		}
		
		public int completedTokens() {
			return _listTokens.size();
		}
		
		public boolean isActiveToken() {
			return _sbCurrent != null;
		}
		
		public void startToken() {
			_sbCurrent = new StringBuilder();
			startingToken(_listTokens.size());
		}
		
		public void startTokenIfNotActive() {
			if (_sbCurrent == null) {
				_sbCurrent = new StringBuilder();
				startingToken(_listTokens.size());
			}
		}
		
		public void addToToken(char c) {
			_sbCurrent.append(c);
		}
		
		public void endToken() {
			if (_bHeadings) {
				int idx = _sbCurrent.length() - 1;
				while (idx >= 0) {
					if (Character.isWhitespace(_sbCurrent.charAt(idx))) {
						idx--;
					} else {
						break;
					}
				}
				_sbCurrent.setLength(idx + 1);
			}
			_listTokens.add(_sbCurrent.toString());
			_sbCurrent = null;
		}
	}
}