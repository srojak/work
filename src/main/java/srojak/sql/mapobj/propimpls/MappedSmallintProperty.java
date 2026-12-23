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
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.NullableSmallint;
import srojak.numerics.nullable.text.NullableSmallintTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedComparableProperty;
import srojak.sql.mapobj.properties.PropertyReceivesIdentityValue;
import srojak.sql.valbind.JdbcValueBinding;
import srojak.sql.valbind.NullableSmallintValueBinding;

/**
 * @author Stephen
 *
 */
public final class MappedSmallintProperty 
		extends AbstractMappedComparableProperty
		implements PropertyReceivesIdentityValue {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 */
	public MappedSmallintProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource) {
		super(field, strColumnRefName, columnSelect, flagsSource, Types.SMALLINT);
	}

	@Override
	protected NullableComparable<?> createComparableDefault() {
		return NullableSmallint.fromNull();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset)
			throws SQLException {
		short nValue = rset.getShort(_refColumn);
		if (rset.wasNull()) {
			return NullableSmallint.fromNull();
		} else {
			return NullableSmallint.from(nValue);
		}
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance)
			throws ValueBindingException {
		NullableSmallint nble = getFieldValueAs(instance, NullableSmallint.class);
		checkNullState(nble);
		return new NullableSmallintValueBinding(_refColumn, nble);
	}

	@Override
	public void setIdentityValueFrom(MappedObject instance, ResultSet rset) 
			throws SQLException {
		NullableSmallint nble = NullableSmallint.from(rset.getShort(1));
		setFieldValue(instance, nble);
	}

	@Override
	protected NullableTextReaderCommon createTextReader() {
		return new NullableSmallintTextReader();
	}
}
