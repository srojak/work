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
import java.util.Objects;

import srojak.core.events.ObjectPropertyChangeEvent;
import srojak.core.keys.InterfaceKey;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.mapobj.InvalidMappedObjectException;
import srojak.sql.mapobj.MappedObject;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedObjectProperty
		implements MappedObjectProperty {
	private final Field _field;
	protected final InterfaceKey _intfField;
	
	protected AbstractMappedObjectProperty(Field field) {
		Objects.requireNonNull(field, "field");
		_field = field;
		_intfField = new InterfaceKey(field.getType());
	}

	@Override
	public InterfaceKey fieldType() {
		return _intfField;
	}

	@Override
	public String fieldName() {
		return _field.getName();
	}
	
	@Override
	public boolean fieldNameEquals(String strName) {
		return _field.getName().equals(strName);
	}
	
	protected Class<?> fieldDataClass() {
		return _field.getClass();
	}

	@Override
	public boolean isDataSource() {
		return false;
	}

	@Override
	public boolean isKeyComponent() {
		return false;
	}

	@Override
	public boolean canCreateTextReader() {
		return false;
	}

	@Override
	public NamedNullableTextReader createNamedTextReader() {
		return null;
	}

	@Override
	public Object getFieldValue(MappedObject instance) {
		Objects.requireNonNull(instance, "instance");
		try {
			return _field.get(instance);
		} catch (IllegalArgumentException e) {
			throw new InvalidMappedObjectException(instance.getClass(), "illegal argument to " + _field.getName(), e);
		} catch (IllegalAccessException e) {
			throw new InvalidMappedObjectException(instance.getClass(), "illegal access to " + _field.getName(), e);
		}
	}

	@Override
	public void setFieldValue(MappedObject instance, Object objValue, boolean bRaisePropertyChange) {
		Objects.requireNonNull(instance, "instance");
		try {
			_field.set(instance, objValue);
			if (bRaisePropertyChange) {
				instance.raiseObjectPropertyChange(publicName(), objValue);
			}
		} catch (IllegalArgumentException e) {
			throw new InvalidMappedObjectException(instance.getClass(), "illegal argument to " + _field.getName(), e);
		} catch (IllegalAccessException e) {
			throw new InvalidMappedObjectException(instance.getClass(), "illegal access to " + _field.getName(), e);
		}
	}
}
