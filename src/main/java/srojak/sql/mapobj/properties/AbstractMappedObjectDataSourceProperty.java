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
import java.util.Comparator;
import java.util.Objects;

import srojak.core.logic.FlagsInt;
import srojak.core.logic.FlagsIntTest;
import srojak.numerics.NullableValue;
import srojak.sql.ValueBindingException;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.InvalidMappedObjectException;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.MappedObjectProofing;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedObjectDataSourceProperty
		extends AbstractMappedObjectProperty
		implements MappedObjectDataSourceProperty {
	protected final FlagsInt _flags;
	protected final String _refColumn;
	protected final int _sqlType;
	protected final SelectColumn _columnSelect;
	protected int _keyOrdinal;
	
	protected AbstractMappedObjectDataSourceProperty(Field field, String strColumnRefName,
			SelectColumn columnSelect, FlagsIntTest flagsSource, int sqlType) {
		super(field);
		Objects.requireNonNull(strColumnRefName, "strColumnRefName");
		if (strColumnRefName.isBlank()) {
			throw new IllegalArgumentException("strColumnRefName is blank");
		}
		Objects.requireNonNull(columnSelect, "columnSelect");
		Objects.requireNonNull(flagsSource, "flagsSource");
		_flags = new FlagsInt();
		_flags.copyFrom(flagsSource);
		_refColumn = strColumnRefName;
		_columnSelect = columnSelect;
		_sqlType = sqlType;
		_keyOrdinal = 0;
	}
	
	@Override
	public boolean isDataSource() {
		return true;
	}

	public void setKey(int ordinal) {
		_flags.set(FLAGS_IS_IN_KEY);
		_keyOrdinal = ordinal;
	}

	@Override
	public String columnName() {
		return _refColumn;
	}

	@Override
	public boolean columnNameEquals(String strName) {
		return _refColumn.equalsIgnoreCase(strName);
	}

	@Override
	public String publicName() {
		return _refColumn;
	}

	@Override
	public boolean publicNameEquals(String strName) {
		return _refColumn.equalsIgnoreCase(strName);
	}

	@Override
	public SelectColumn getSelectColumn() {
		return _columnSelect;
	}

	@Override
	public FlagsIntTest getFlags() {
		return _flags;
	}

	@Override
	public boolean isKeyComponent() {
		return _flags.test(FLAGS_IS_IN_KEY);
	}

	@Override
	public int keyOrdinal() {
		return _keyOrdinal;
	}

	@Override
	public boolean isNullable() {
		return _flags.test(FLAGS_NULLABLE);
	}

	@Override
	public boolean isReadOnly() {
		return _flags.test(FLAGS_READONLY);
	}

	@Override
	public boolean isIdentity() {
		return _flags.test(FLAGS_IDENTITY);
	}

	@Override
	public boolean doNotInsert() {
		return _flags.test(FLAGS_NO_INSERT);
	}

	@Override
	public String getSqlText() {
		return _columnSelect.getQueryText();
	}

	@Override
	public int sqlType() {
		return _sqlType;
	}

	protected abstract NullableValue createTypedDefault(); 	
	
	@Override
	public void setFieldToDefault(MappedObject instance) {
		NullableValue nble = createTypedDefault();
		setFieldValue(instance, nble, false);
	}

	@Override
	public Comparator<?> getComparator() {
		throw new UnsupportedOperationException("objects of this type do not have comparators");
	}

	protected abstract NullableValue readFrom(ResultSet rset)
			throws SQLException;

	@Override
	public final void readIntoProperty(MappedObject instance, ResultSet rset)
			throws SQLException {
		Objects.requireNonNull(instance, "instance");
		Objects.requireNonNull(rset, "rset");
		NullableValue nble = readFrom(rset);
		setFieldValue(instance, nble, false);
	}
	
	protected <T extends NullableValue> T getFieldValueAs(MappedObject instance, Class<T> classData) {
		Object objValue = getFieldValue(instance);
		if (MappedObjectProofing.validateFetches()) {
			// data source property values cannot be null
			if (!classData.isInstance(objValue)) {
				throw new InvalidMappedObjectException(instance.getClass(), "attempt to fetch " + classData.getSimpleName()
							+ " value from " + fieldName());
			}
		}
		return classData.cast(objValue);
	}
	
	protected void checkNullState(NullableValue nble) {
		if (nble == null) {
			throw new NullPointerException(fieldName() + " property is reference-null");
		}
		if (!isNullable()) {
			if (nble.isNull()) {
				throw new ValueBindingException(fieldName(), "value is null for non-null column " + _refColumn);
			}
		}
	}
}
