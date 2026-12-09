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

/**
 * @author Stephen
 *
 */
public class TextLineTokenizerWSDelim 
		extends AbstractTextLineTokenizer 
		implements TextLineTokenizer {
	private int _nBracketLevels;
	
	public TextLineTokenizerWSDelim() {
		super();
		_nBracketLevels = 0;
	}

	@Override
	public void reset() {
		super.reset();
		_nBracketLevels = 0;
	}

	@Override
	protected boolean allowEmptyTokens() {
		return false;
	}

	@Override
	protected boolean isInProtectedToken() {
		return super.isInProtectedToken() || _nBracketLevels > 0;
	}

	@Override
	protected boolean isUnescapedDelimiter(char c) {
		return Character.isWhitespace(c);
	}

	@Override
	protected void processChar(WorkArea work, char c) {
		switch (c) {		
		case '[':
			if (!work.isActiveToken()) {
				work.startToken();
				// but eat the [ character
			} else {
				work.addToToken(c);
			}
			_nBracketLevels++;
			break;
			
		case ']':
			if (work.isActiveToken()) {
				if (_nBracketLevels <= 1) {
					work.endToken();
					_nBracketLevels = 0;
				} else {
					work.addToToken(c);
					_nBracketLevels--;
				}
			} else {
				work.startToken();
				work.addToToken(c);
			}
			break;
			
		default:
			work.startTokenIfNotActive();
			work.addToToken(c);
			break;
		}
	}
}
