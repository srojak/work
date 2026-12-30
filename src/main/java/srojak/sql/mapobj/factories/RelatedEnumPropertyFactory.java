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
package srojak.sql.mapobj.factories;

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.factories.EnumFactory;
import srojak.core.keys.ClassKey;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.propimpls.MappedRelatedEnumProperty;

/**
 * @author Stephen Rojak
 *
 */
public class RelatedEnumPropertyFactory 
		extends AbstractRelatedPropertyFactory {

	/**
	 * 
	 */
	public RelatedEnumPropertyFactory() {
		super();
	}
	
	private <E extends Enum<E>> MappedRelatedEnumProperty<E> 
			createProperty(Class<?> classGeneric, DiagnosticBehavior diag) {
		@SuppressWarnings("unchecked")
		Class<E> classEnum = (Class<E>) classGeneric;
		EnumFactory<E> factoryEnum = new EnumFactory<E>(classEnum);
		MappedRelatedEnumProperty<E> property
			= new MappedRelatedEnumProperty<>(_field, _nameSymbolic, _flags, _keyDataClass, factoryEnum);
		observeCreatedProperty(diag, property);
		return property;
	}

	@Override
	public MappedObjectRelatedProperty create(ClassKey keyForObject, DiagnosticBehavior diag)
				throws MappedObjectException {
		Class<? extends Enum<?>> classExt = (Class<? extends Enum<?>>) _classEnum;
		return createProperty(classExt, diag);
	}

}
