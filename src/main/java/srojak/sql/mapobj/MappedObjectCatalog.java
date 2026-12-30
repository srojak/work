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
package srojak.sql.mapobj;

import java.util.Objects;
import java.util.Optional;

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.keys.ClassKey;
import srojak.sql.mapobj.impl.MappedObjectStore;
import srojak.sql.mapobj.impl.ObjectMappingCarrier;

/**
 * @author Stephen
 *
 */
public class MappedObjectCatalog {

	public static boolean isKnown(Class<?> classMapped) {
		Objects.requireNonNull(classMapped, "classMapped");
		ClassKey key = new ClassKey(classMapped);
		return MappedObjectStore.isKnown(key);
	}
	
	public static Optional<ObjectMapping> getMappingFor(Class<?> classMapped) {
		Objects.requireNonNull(classMapped, "classMapped");
		ClassKey key = new ClassKey(classMapped);
		return MappedObjectStore.getObjectMappingFor(key);
	}
	
	public static ObjectMapping getOrCreateMappingFor(Class<?> classMapped, DiagnosticBehavior diag) 
			throws MappedObjectException {
		Objects.requireNonNull(classMapped, "classMapped");
		Objects.requireNonNull(diag, "diag");
		ClassKey key = new ClassKey(classMapped);
		Optional<ObjectMapping> optMapping = MappedObjectStore.getObjectMappingFor(key);
		if (optMapping.isPresent()) {
			diag.record(() -> "mapping for " + classMapped.getSimpleName() + " found in catalog");
			return optMapping.get();
		}
		ObjectMapping mapping = new ObjectMappingCarrier(key.getReferencedClass(), diag);
		mapping.process();
		MappedObjectStore.register(key, mapping);
		return mapping;
	}
}
