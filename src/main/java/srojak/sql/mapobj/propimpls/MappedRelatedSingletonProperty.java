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
import java.util.Optional;

import srojak.core.Single;
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsShortTest;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.properties.AbstractMappedRelatedObjectProperty;

/**
 * @author Stephen
 *
 */
public class MappedRelatedSingletonProperty 
		extends AbstractMappedRelatedObjectProperty {

	/**
	 * @param field
	 * @param strSymbolicName
	 * @param flagsSource
	 * @param keyObjectClass
	 */
	public MappedRelatedSingletonProperty(Field field, String strSymbolicName, FlagsShortTest flagsSource,
			ClassKey keyObjectClass) {
		super(field, strSymbolicName, flagsSource, keyObjectClass);
	}

	@Override
	public boolean includeInSnapshot() {
		return true;
	}

	@Override
	public void setFieldToDefault(MappedObject instance) {
		Object objValue = Single.empty();
		setFieldValue(instance, objValue, false);
	}

	@Override
	public void reset(MappedObject instance) {
		setFieldToDefault(instance);		
	}

	@Override
	public <V> void assignOptional(MappedObject instance, Optional<V> obj) {
		Object objValue = Single.from(obj);
		setFieldValue(instance, objValue, true);
	}

	@Override
	public <V> void assign(MappedObject instance, V obj) {
		Object objValue = Single.of(obj);
		setFieldValue(instance, objValue, true);
	}

}
