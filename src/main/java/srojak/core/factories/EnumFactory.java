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
package srojak.core.factories;

import java.lang.reflect.Field;
import java.util.Objects;

import srojak.core.annots.DefaultChoice;

/**
 * @author Stephen Rojak
 *
 */
public class EnumFactory<E extends Enum<E>>
		implements CommonEnumFactory {
	private final Class<E> _classEnum;
	private final E _default;
	
	/**
	 * 
	 */
	public EnumFactory(Class<E> classEnum) {
		Objects.requireNonNull(classEnum, "classEnum");
		_classEnum = classEnum;
		String strDefault = null;
		for (Field field : classEnum.getDeclaredFields()) {
			if (field.isEnumConstant()) {
				if (field.isAnnotationPresent(DefaultChoice.class)) {
					strDefault = field.getName();
					break;
				}
			}
		}
		if (strDefault != null) {
			_default = Enum.valueOf(_classEnum, strDefault);
		} else {
			E[] values = _classEnum.getEnumConstants();
			_default = values[0];
		}
	}

	@Override
	public Class<?> classCommon() {
		return _classEnum;
	}
	
	public Class<E> classOfEnum() {
		return _classEnum;
	}

	public E getDefaultValue() {
		return _default;
	}
	
	public static <E extends Enum<E>> EnumFactory<E> createFactoryFromGenericClass(Class<?> classGeneric) {
		Objects.requireNonNull(classGeneric, "classGeneric");
		if (classGeneric.isEnum()) {
			@SuppressWarnings("unchecked")
			Class<E> classEnum = (Class<E>) classGeneric;
			return new EnumFactory<E>(classEnum);
		} else {
			throw new IllegalArgumentException("classGeneric is not an enum class");
		}
	}
}
