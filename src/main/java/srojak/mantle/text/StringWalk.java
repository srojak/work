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

import java.util.Objects;

/**
 * @author Stephen Rojak
 *
 */
public class StringWalk {
	private final String _text;
	private final int _stop;
	private int _line;
	private int _pos;
	
	public StringWalk(String strText) {
		Objects.requireNonNull(strText, "strText");
		_text = strText;
		_stop = _text.length();
		_pos = 0;
		_line = 1;
	}
	
	public boolean more() {
		return _pos < _stop;
	}
	
	public int lineNumber() {
		return _line;
	}
	
	public char next() {
		if (_pos < _stop) {
			char c = _text.charAt(_pos++);
			if (c == '\n') {
				_line++;
			}
			return c;
		} else {
			return '\0';
		}
	}
	
	public void back() {
		if (_pos > 0) {
			_pos--;
			if (_text.charAt(_pos) == '\n') {
				_line--;
			}
		}
	}
}
