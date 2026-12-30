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
package srojak.sql.mapobj.propext;

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsShortTest;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.annots.RelatedEnum;
import srojak.sql.mapobj.annots.RelatedMappedObject;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedPropertyFlags;

/**
 * @author Stephen
 *
 */
public interface MappedRelatedObjectPropertyFactory 
		extends MappedObjectPropertyFactory, MappedObjectRelatedPropertyFlags {
	
	FlagsShortTest flagsDefining();
	String symbolicName();
	void apply(ClassKey keyForObject, RelatedMappedObject annotRelated) 
			throws MappedObjectException;
	void apply(ClassKey keyForObject, RelatedEnum annotRelated)
			throws MappedObjectException;
	MappedObjectRelatedProperty create(ClassKey keyForObject, DiagnosticBehavior diag) 
			throws MappedObjectException;
}
