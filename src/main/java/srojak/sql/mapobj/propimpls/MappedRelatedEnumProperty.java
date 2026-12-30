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
import java.util.Objects;
import java.util.Optional;

import srojak.core.Single;
import srojak.core.factories.EnumFactory;
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsShortTest;
import srojak.numerics.nullable.NullableEnumNotEncd;
import srojak.numerics.nullable.NullableEnumNotEncdValue;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedRelatedObjectProperty;

/**
 * @author Stephen Rojak
 *
 */
public class MappedRelatedEnumProperty<E extends Enum<E>> 
		extends AbstractMappedRelatedObjectProperty {
	private final EnumFactory<E> _factoryEnum;

	/**
	 * @param field
	 * @param strSymbolicName
	 * @param flagsSource
	 * @param keyObjectClass
	 */
	public MappedRelatedEnumProperty(Field field, String strSymbolicName, FlagsShortTest flagsSource,
			ClassKey keyObjectClass, EnumFactory<E> factoryEnum) {
		super(field, strSymbolicName, flagsSource, keyObjectClass);
		Objects.requireNonNull(factoryEnum, "factoryEnum");
		_factoryEnum = factoryEnum;
	}

	@Override
	public void reset(MappedObject instance) {
		setFieldToDefault(instance);		
	}

	@Override
	public void setFieldToDefault(MappedObject instance) {
		NullableEnumNotEncd<E> nble = new NullableEnumNotEncdValue<E>(_factoryEnum.classOfEnum());
		setFieldValue(instance, nble, false);
	}

	@SuppressWarnings("unchecked")
	@Override
	public <V> void assignOptional(MappedObject instance, Optional<V> obj) {
		NullableEnumNotEncd<E> nble = new NullableEnumNotEncdValue<E>(_factoryEnum.classOfEnum());
		if (obj.isPresent()) {
			nble = (NullableEnumNotEncd<E>) obj.get();
		}
		setFieldValue(instance, nble, true);
	}

	@Override
	public <V> void assign(MappedObject instance, V obj) {
		setFieldValue(instance, obj, true);
	}
}
