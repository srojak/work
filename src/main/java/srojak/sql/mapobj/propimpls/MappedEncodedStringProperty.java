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
package srojak.sql.mapobj.propimpls;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.sql.ResultSet;
import java.sql.SQLException;

import srojak.collate.Collation;
import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableValue;
import srojak.sql.NullableCollatedString;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedTextProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableCollatedEncodedStringBinding;

/**
 * @author Stephen
 *
 */
public class MappedEncodedStringProperty 
		extends AbstractMappedTextProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 * @param sqlType
	 * @param maxLength
	 * @param collation
	 */
	public MappedEncodedStringProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource, int sqlType,
			Collation collation) {
		super(field, strColumnRefName, columnSelect, flagsSource, sqlType, collation);
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) 
			throws SQLException {
		Charset cset = _collation.getCharset();
		byte[] bytes = rset.getBytes(_refColumn);
		if (rset.wasNull()) {
			return NullableCollatedString.fromNull(_collation);
		} else {
			String strContent = new String(bytes, cset);
			if (trimAfterReading()) {
				strContent = strContent.trim();
			}
			return NullableCollatedString.from(_collation, strContent);
		}
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance)
			throws ValueBindingException {
		NullableCollatedString nble = getFieldValueAs(instance, NullableCollatedString.class);
		checkNullState(nble);
		return new NullableCollatedEncodedStringBinding(_refColumn, _sqlType, nble, _maxLength);
	}
}
