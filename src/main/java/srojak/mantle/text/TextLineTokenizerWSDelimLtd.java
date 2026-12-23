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
 * @author Stephen Rojak
 *
 */
public class TextLineTokenizerWSDelimLtd
		extends TextLineTokenizerWSDelim {
	private int _delimitedTokens;

	/**
	 * 
	 */
	public TextLineTokenizerWSDelimLtd() {
		super();
		_delimitedTokens = -1;
	}
	
	public int getDelimitedTokenCount() {
		return _delimitedTokens;
	}
	
	public void setDelimitedTokenCount(int nDelimitedTokens) {
		if (nDelimitedTokens <= 0) {
			throw new IllegalArgumentException("nDelimitedTokens must be positive");
		}
		_delimitedTokens = nDelimitedTokens;		
	}

	@Override
	protected void startingToken(int nCompletedTokens) {
		super.startingToken(nCompletedTokens);
		if (nCompletedTokens == _delimitedTokens) {
			_bCollectRemaining = true;
		}
	}

}
