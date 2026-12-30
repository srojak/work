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
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.propimpls.MappedRelatedSingletonProperty;

/**
 * @author Stephen
 *
 */
public class RelatedSingletonPropertyFactory 
		extends AbstractRelatedPropertyFactory {

	/**
	 * @param classToMatch
	 */
	public RelatedSingletonPropertyFactory() {
		super();
	}

	@Override
	public MappedObjectRelatedProperty create(ClassKey keyForObject, DiagnosticBehavior diag)
			throws MappedObjectException {
		MappedRelatedSingletonProperty property = new MappedRelatedSingletonProperty(_field, _nameSymbolic, _flags, _keyDataClass);
		observeCreatedProperty(diag, property);
		return property;
	}
}
