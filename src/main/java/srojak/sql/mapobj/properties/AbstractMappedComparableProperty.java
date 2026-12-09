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
import java.util.Comparator;

import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableComparable;
import srojak.numerics.NullableValue;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.numerics.nullable.text.NullableTextReaderCommon;
import srojak.sql.elements.SelectColumn;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedComparableProperty 
		extends AbstractMappedObjectDataSourceProperty {

	/**
	 * @param field
	 * @param strColumnName
	 * @param flagsSource
	 * @param sqlType
	 */
	public AbstractMappedComparableProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource, int sqlType) {
		super(field, strColumnRefName, columnSelect, flagsSource, sqlType);
	}
	
	protected abstract NullableComparable<?> createComparableDefault();

	@Override
	protected NullableValue createTypedDefault() {
		return createComparableDefault();
	}

	@Override
	public Comparator<?> getComparator() {
		NullableComparable<?> nble = createComparableDefault();
		return nble.getComparator();
	}

	@Override
	public boolean canCreateTextReader() {
		// all properties derived from this class should be able to
		return true;
	}
	
	protected abstract NullableTextReaderCommon createTextReader();

	@Override
	public NamedNullableTextReader createNamedTextReader() {
		return NamedNullableTextReader.create(_refColumn, createTextReader());
	}
}
