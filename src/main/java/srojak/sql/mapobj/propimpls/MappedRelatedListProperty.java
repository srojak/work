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
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsShortTest;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedRelatedObjectProperty;

/**
 * @author Stephen
 *
 */
public class MappedRelatedListProperty 
		extends AbstractMappedRelatedObjectProperty {

	/**
	 * @param field
	 * @param strSymbolicName
	 * @param flagsSource
	 * @param keyObjectClass
	 */
	public MappedRelatedListProperty(Field field, String strSymbolicName, FlagsShortTest flagsSource,
			ClassKey keyObjectClass) {
		super(field, strSymbolicName, flagsSource, keyObjectClass);
	}

	@Override
	public void reset(MappedObject instance) {
		List<?> list = (List<?>) getFieldValue(instance);
		if (list == null) {
			 list = new LinkedList<Object>();
			 setFieldValue(instance, list);
		} else {
			list.clear();
		}
	}

	@Override
	public void setFieldToDefault(MappedObject instance) {
		List<Object> list = new LinkedList<Object>();
		setFieldValue(instance, list);
	}

	@Override
	public <V> void assign(MappedObject instance, V obj) {
		Objects.requireNonNull(obj, "obj");
		@SuppressWarnings("unchecked")
		List<Object> list = (List<Object>) getFieldValue(instance);
		list.add((Object) obj);
	}

	@Override
	public <V> void assignOptional(MappedObject instance, Optional<V> obj) {
		Objects.requireNonNull(obj, "obj");
		if (!obj.isEmpty()) {
			@SuppressWarnings("unchecked")
			List<Object> list = (List<Object>) getFieldValue(instance);
			list.add((Object) obj.get());
		}
		super.assignOptional(instance, obj);
	}

}
