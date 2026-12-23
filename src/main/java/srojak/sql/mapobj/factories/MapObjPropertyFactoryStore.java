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

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;

import srojak.core.Single;
import srojak.core.logic.BooleanFlag;
import srojak.core.tools.ServiceLoaderMethods;
import srojak.numerics.nullable.NullableEnumNotEncd;
import srojak.sql.mapobj.MappedPropertyFactoryService;
import srojak.sql.mapobj.propext.MappedObjectDataSourcePropertyFactory;
import srojak.sql.mapobj.propext.MappedRelatedObjectPropertyFactory;

/**
 * @author Stephen
 *
 */
public class MapObjPropertyFactoryStore {
	
	private static final Map<Class<?>, MappedObjectDataSourcePropertyFactory> _mapDataSources
		= new HashMap<Class<?>, MappedObjectDataSourcePropertyFactory>();
	private static final Map<Class<?>, MappedRelatedObjectPropertyFactory> _mapRelated
		= new HashMap<Class<?>, MappedRelatedObjectPropertyFactory>();
	private static final BooleanFlag _fInitialized = new BooleanFlag(false);
	
	public static void initialize() {
		if (!_fInitialized.isSet()) {
			// TODO: implement self-load
			MappedObjectDataSourcePropertyFactory[] factories = {
					new NullableBooleanPropertyFactory(),
					new NullableIntPropertyFactory(),
					new NullableSmallintPropertyFactory(),
					new NullableTinyintPropertyFactory(),
					new NullableLongPropertyFactory(),
					new NullableDoublePropertyFactory(),
					new NullableFloatPropertyFactory(),
					new NullableDatePropertyFactory(),
					new NullableDateTimePropertyFactory(),
					new NullableDurationPropertyFactory(),
					new NullableDateTimeOffsetPropertyFactory(),
					new NullableUUIDPropertyFactory(),
					new NullableBigIntPropertyFactory(),
					new NullableDecimalPropertyFactory(),
					new NullableXMLPropertyFactory(),
					new NullableCollatedStringPropertyFactory(),
			};
			
			for (MappedObjectDataSourcePropertyFactory pf : factories) {
				_mapDataSources.put(pf.forClass().getReferencedClass(), pf);
			}
			
			_mapRelated.put(Single.class, new RelatedSingletonPropertyFactory());
			_mapRelated.put(List.class, new RelatedListPropertyFactory());
			_mapRelated.put(NullableEnumNotEncd.class, new RelatedEnumPropertyFactory());
			
			_fInitialized.set();
		}
	}
	
	public static boolean isReady() {
		return _fInitialized.isSet();
	}
	
	public static int countDataSourceFactories() {
		return _mapDataSources.size();
	}
	
	public static MappedObjectDataSourcePropertyFactory getForDataSource(Class<?> classFor) {
		MappedObjectDataSourcePropertyFactory factory = _mapDataSources.get(classFor);
		if (factory != null) {
			return factory;
		}
		Iterator<MappedPropertyFactoryService> iterSvc =
				ServiceLoaderMethods.loadAndIterate(MappedPropertyFactoryService.class, i -> ServiceLoader.load(i));
		while (iterSvc.hasNext()) {
			MappedPropertyFactoryService service = iterSvc.next();
			factory = service.getDataSourceFactoryForClass(classFor);
			if (factory != null) {
				_mapDataSources.put(factory.forClass().getReferencedClass(), factory);
				return factory;
			}
		}
		return null;
	}
	
	public static MappedRelatedObjectPropertyFactory getForRelatedObject(Class<?> classFor) {
		return _mapRelated.get(classFor);
	}
}
