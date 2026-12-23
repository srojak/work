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

import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiPredicate;

import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;

/**
 * @author Stephen Rojak
 *
 */
public class MappedObjectMethods {
	
	private static ObjectMapping getMappingFor(Class<?> classMapped) {
		Optional<ObjectMapping> optMapping = MappedObjectCatalog.getMappingFor(classMapped);
		if (optMapping.isEmpty()) {
			throw new InvalidMappedObjectException(classMapped, "class is not ready");
		}
		ObjectMapping mapping = optMapping.get();
		if (!mapping.isValid()) {
			throw new InvalidMappedObjectException(classMapped, "class mapping is invalid");
		}
		return mapping;
	}
	
	public static <M extends MappedObject, R> void applySingleRelatedOver(Class<M> classMapped, Collection<M> collection, 
			String strSymbolicName, Collection<R> collectionRelated, BiPredicate<M, R> predicateMatch) {
		Objects.requireNonNull(classMapped, "classMapped");
		Objects.requireNonNull(collection, "collection");
		Objects.requireNonNull(collectionRelated, "collectionRelated");
		Objects.requireNonNull(predicateMatch, "predicateMatch");
		ObjectMapping mapping = getMappingFor(classMapped);
		MappedObjectRelatedProperty property = mapping.getPropertyForSymbolicName(strSymbolicName);
		Iterator<M> iterator = collection.iterator();
		while (iterator.hasNext()) {
			M objMapped = iterator.next();
			Optional<R> optValue = collectionRelated.stream()
					.filter(r -> predicateMatch.test(objMapped, r)).findFirst();
			property.assignOptional(objMapped, optValue);
		}
	}
	
	public static <M extends MappedObject, R> void applyRelatedOver(Class<M> classMapped, Collection<M> collection, 
			String strSymbolicName, Collection<R> collectionRelated, BiPredicate<M, R> predicateMatch) {
		Objects.requireNonNull(classMapped, "classMapped");
		Objects.requireNonNull(collection, "collection");
		Objects.requireNonNull(collectionRelated, "collectionRelated");
		Objects.requireNonNull(predicateMatch, "predicateMatch");
		ObjectMapping mapping = getMappingFor(classMapped);
		MappedObjectRelatedProperty property = mapping.getPropertyForSymbolicName(strSymbolicName);
		// the collection of R should be the larger set
		Iterator<R> iterator = collectionRelated.iterator();
		while (iterator.hasNext()) {
			R objRelated = iterator.next();
			Optional<M> optValue = collection.stream()
					.filter(m -> predicateMatch.test(m, objRelated)).findFirst();
			if (optValue.isPresent()) {
				M objMapped = optValue.get();
				property.assign(objMapped, objRelated);
			}
		}
	}
	
	public static <M extends MappedObject, N extends MappedObject>
			void applyBilateralOneToMany(Class<M> classOne, Collection<M> collectionOne,
					String strSymbolicNameM, Class<N> classMany, Collection<N> collectionMany,
					String strSymbolicNameN, BiPredicate<M, N> predicateMatch) {
		Objects.requireNonNull(classOne, "classOne");
		Objects.requireNonNull(collectionOne, "collectionOne");
		Objects.requireNonNull(classMany, "classMany");
		Objects.requireNonNull(collectionMany, "collectionMany");
		Objects.requireNonNull(predicateMatch, "predicateMatch");
		ObjectMapping mapM = getMappingFor(classOne);
		ObjectMapping mapN = getMappingFor(classMany);
		MappedObjectRelatedProperty propertyM = mapM.getPropertyForSymbolicName(strSymbolicNameM);
		MappedObjectRelatedProperty propertyN = mapN.getPropertyForSymbolicName(strSymbolicNameN);
		Iterator<N> iterator = collectionMany.iterator();
		while (iterator.hasNext()) {
			N objN = iterator.next();
			Optional<M> optValue = collectionOne.stream()
					.filter(m -> predicateMatch.test(m, objN)).findFirst();
			propertyN.assignOptional(objN, optValue);
			if (optValue.isPresent()) {
				M objM = optValue.get();
				propertyM.assign(objM, objN);
			}
		}
	}	
}
