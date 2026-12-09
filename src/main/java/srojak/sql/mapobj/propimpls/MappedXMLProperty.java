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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableValue;
import srojak.sql.NullableXML;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedObjectDataSourceProperty;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableXMLValueBinding;

/**
 * @author Stephen
 *
 */
public class MappedXMLProperty 
		extends AbstractMappedObjectDataSourceProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 */
	public MappedXMLProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.SQLXML);
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance) throws ValueBindingException {
		NullableXML nble = getFieldValueAs(instance, NullableXML.class);
		checkNullState(nble);
		return new NullableXMLValueBinding(_refColumn, nble);
	}

	@Override
	protected NullableValue createTypedDefault() {
		return NullableXML.fromNull();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) throws SQLException {
		String text = rset.getString(_refColumn);
		if (rset.wasNull()) {
			return NullableXML.fromNull();
		} else {
			return NullableXML.from(text);
		}
	}

}
