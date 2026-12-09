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
package srojak.sql;

import java.io.StringReader;
import java.util.Objects;

import srojak.core.excepts.NullValueException;
import srojak.numerics.nullable.NullablePropertyClassCts;
import srojak.numerics.nullable.NullableValueBase;
import srojak.sql.impl.NullableSqlCts;

/**
 * @author Stephen
 *
 */
public final class NullableXMLValue 
		extends NullableValueBase 
		implements NullableXML {
	private final String _text;
	
	NullableXMLValue(String strText) {
		super(false);
		Objects.requireNonNull(strText, "strText");
		_text = strText;
	}

	NullableXMLValue() {
		super(true);
		_text = "";
	}

	@Override
	public NullablePropertyClassCts getCharacteristics() {
		return NullableSqlCts.N_XML;
	}

	@Override
	public boolean isEqual(NullableXML obj) {
		if (obj == null) {
			return false;
		} else if (_isNull || obj.isNull()) {
			return false;
		} else {
			return _text.equals(obj.text());
		}
	}

	@Override
	public boolean isEmpty() {
		return _text.isEmpty();
	}

	@Override
	public String text() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return _text;
	}

	@Override
	public StringReader getReader() {
		if (_isNull) {
			throw new NullValueException("value is null");
		}
		return new StringReader(_text);
	}
}
