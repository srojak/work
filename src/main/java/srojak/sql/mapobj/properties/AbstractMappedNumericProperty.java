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
package srojak.sql.mapobj.properties;

import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.valbind.JdbcValueBinding;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractMappedNumericProperty 
		extends AbstractMappedComparableProperty {
	private ThreadLocal<NumberFormat> _fmtr;

	/**
	 * @param field
	 * @param strColumnRefName
	 * @param columnSelect
	 * @param flagsSource
	 * @param sqlType
	 */
	public AbstractMappedNumericProperty(Field field, String strColumnRefName, SelectColumn columnSelect,
			FlagsIntTest flagsSource, int sqlType) {
		super(field, strColumnRefName, columnSelect, flagsSource, sqlType);
		_fmtr = null;
	}

	protected ThreadLocal<NumberFormat> formatter() {
		return _fmtr;
	}
	
	public void setFormatter(ThreadLocal<NumberFormat> formatter) {
		Objects.requireNonNull(formatter, "formatter");
		_fmtr = formatter;
	}
}
