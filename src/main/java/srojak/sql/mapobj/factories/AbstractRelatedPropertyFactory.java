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
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsShort;
import srojak.core.logic.FlagsShortTest;
import srojak.numerics.nullable.NullableEnumNotEncd;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.annots.RelatedEnum;
import srojak.sql.mapobj.annots.RelatedMappedObject;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedPropertyFlags;
import srojak.sql.mapobj.propext.MappedRelatedObjectPropertyFactory;

/**
 * @author Stephen
 *
 */
public abstract class AbstractRelatedPropertyFactory 
		extends AbstractPropertyFactory
		implements MappedRelatedObjectPropertyFactory, MappedObjectRelatedPropertyFlags {
	protected final FlagsShort _flags;
	protected String _nameSymbolic;
	protected ClassKey _keyDataClass;
	protected Class<? extends Enum<?>> _classEnum;

	/**
	 * 
	 */
	public AbstractRelatedPropertyFactory() {
		super();
		_flags = new FlagsShort();
		_nameSymbolic = null;
		_keyDataClass = null;
		_classEnum = null;
	}

	@Override
	public boolean isForDataSource() {
		return false;
	}

	@Override
	public FlagsShortTest flagsDefining() {
		return _flags;
	}

	@Override
	public String symbolicName() {
		return _nameSymbolic;
	}

	@Override
	public void apply(ClassKey keyForObject, RelatedMappedObject annotRelated) throws MappedObjectException {
		_nameSymbolic = annotRelated.name();
		if (_nameSymbolic.isBlank()) {
			throw new MappedObjectException(keyForObject, "symbolic name is blank");
		}
		// interfaces are allowed
		_keyDataClass = new ClassKey(annotRelated.objectClass(), true);
	}

	@Override
	public void apply(ClassKey keyForObject, RelatedEnum annotRelated) throws MappedObjectException {
		_nameSymbolic = annotRelated.name();
		if (_nameSymbolic.isBlank()) {
			throw new MappedObjectException(keyForObject, "symbolic name is blank");
		}
		_keyDataClass = new ClassKey(NullableEnumNotEncd.class, true);
		_classEnum = annotRelated.enumClass();
	}
	
	protected void observeCreatedProperty(DiagnosticBehavior diag, MappedObjectRelatedProperty property) {
		diag.observe(cb -> {
			cb.appendContent("creating property for field ").appendContent(_field.getName());
			cb.appendContent("\nsymbolic name ").appendContent(_nameSymbolic);
			cb.appendContent("\nproperty ").appendContent(property.getClass().getSimpleName());
		});
	}
}
