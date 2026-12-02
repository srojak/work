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
package srojak.sqlserver.data;

import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.microsoft.sqlserver.jdbc.Geography;
import com.microsoft.sqlserver.jdbc.SQLServerResultSet;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableValue;
import srojak.sql.ValueBindingException;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedObjectDataSourceProperty;
import srojak.sql.valbind.JdbcValueBinding;

/**
 * @author Stephen
 *
 */
public final class MappedSqlGeographyProperty 
		extends AbstractMappedObjectDataSourceProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 */
	public MappedSqlGeographyProperty(Field field, String strColumnName, FlagsIntTest flagsSource) {
		super(field, strColumnName, flagsSource, microsoft.sql.Types.GEOGRAPHY);
	}

	@Override
	public JdbcValueBinding bind(MappedObject instance) throws ValueBindingException {
		SqlGeography geo = getFieldValueAs(instance, SqlGeography.class);
		checkNullState(geo);
		return new SqlGeographyValueBinding(_nameColumn, geo);
	}

	@Override
	protected NullableValue createTypedDefault() {
		return new SqlGeographyValue();
	}

	@Override
	protected NullableValue readFrom(ResultSet rset) throws SQLException {
		SQLServerResultSet srset = (SQLServerResultSet) rset;
		Geography geo = srset.getGeography(_nameColumn);
		if (srset.wasNull()) {
			return new SqlGeographyValue();
		} else {
			return new SqlGeographyValue(geo);
		}
	}

}
