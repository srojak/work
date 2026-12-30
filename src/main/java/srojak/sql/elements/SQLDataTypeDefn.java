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
package srojak.sql.elements;

import java.util.Objects;

import srojak.core.keys.InterfaceKey;

/**
 * @author Stephen Rojak
 *
 */
public class SQLDataTypeDefn 
		implements SQLDataType {
	private final int _code;
	private final String _name;
	private final InterfaceKey _generate;
	
	public SQLDataTypeDefn(int code, String strName, Class<?> generates) {
		Objects.requireNonNull(strName, "strName");
		_code = code;
		_name = strName;
		if (generates == null) {
			_generate = null;
		} else {
			_generate = new InterfaceKey(generates);
		}
	}

	@Override
	public int code() {
		return _code;
	}

	@Override
	public String name() {
		return _name;
	}

	@Override
	public InterfaceKey generatedType() {
		return _generate;
	}

}
