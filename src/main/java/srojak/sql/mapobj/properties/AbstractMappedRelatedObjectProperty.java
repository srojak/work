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
import java.util.Optional;

import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsShort;
import srojak.core.logic.FlagsShortTest;
import srojak.numerics.nullable.keys.NullableCompositeKey;
import srojak.sql.mapobj.MappedObject;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedRelatedObjectProperty 
		extends AbstractMappedObjectProperty
		implements MappedObjectRelatedProperty {
	protected final FlagsShort _flags;
	protected final String _name;
	protected final ClassKey _keyObjectClass;

	public AbstractMappedRelatedObjectProperty(Field field, String strSymbolicName, FlagsShortTest flagsSource,
			ClassKey keyObjectClass) {
		super(field);
		Objects.requireNonNull(strSymbolicName, "strSymbolicName");
		Objects.requireNonNull(flagsSource, "flagsSource");
		Objects.requireNonNull(keyObjectClass, "keyObjectClass");
		_name = strSymbolicName;
		_flags = new FlagsShort();
		_flags.copyFrom(flagsSource);
		_keyObjectClass = keyObjectClass;
	}

	@Override
	public String symbolicName() {
		return _name;
	}

	@Override
	public boolean isSymbolicNameEqual(String strName) {
		return _name.equalsIgnoreCase(strName);
	}

	@Override
	public String publicName() {
		return _name;
	}

	@Override
	public boolean publicNameEquals(String strName) {
		return _name.equalsIgnoreCase(strName);
	}

	@Override
	public boolean isCollection() {
		return _flags.test(FLAGS_IS_COLLECTION);
	}

	@Override
	public boolean isKeyed() {
		return _flags.test(FLAGS_IS_KEYED);
	}

	@Override
	public boolean includeInSnapshot() {
		return false;
	}

	@Override
	public ClassKey objectClass() {
		return _keyObjectClass;
	}

	@Override
	public <V> void assign(MappedObject instance, V obj) {
		throw new UnsupportedOperationException("operation is not valid for objects of this type");	
	}

	@Override
	public <V> void assignOptional(MappedObject instance, Optional<V> obj) {
		throw new UnsupportedOperationException("operation is not valid for objects of this type");	
	}

	@Override
	public <V> void assign(MappedObject instance, NullableCompositeKey<?> key, V obj) {
		throw new UnsupportedOperationException("operation is not valid for objects of this type");	
	}
}
