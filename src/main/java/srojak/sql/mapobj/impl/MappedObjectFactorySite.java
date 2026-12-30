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
package srojak.sql.mapobj.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import srojak.collate.Collation;
import srojak.core.collections.OrderedList;
import srojak.core.diag.DiagnosticBehavior;
import srojak.core.excepts.InitializationRuntimeException;
import srojak.core.excepts.InvalidOperationException;
import srojak.core.field.SetOnceValue;
import srojak.core.keys.ClassKey;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.activity.VerbObjectActivity;
import srojak.core.tools.ArrayMethods;
import srojak.mantle.collections.NamedTokenMap;
import srojak.numerics.NullableComparable;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.DatabaseAction;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectFactory;
import srojak.sql.mapobj.MappedObjectTyped;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.PropertyTokenParseException;
import srojak.sql.mapobj.factories.MapObjPropertyFactoryStore;
import srojak.sql.mapobj.parse.MappedObjectParseDescriptor;
import srojak.sql.mapobj.parse.ParseOptions;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectTextProperty;
import srojak.sql.mapobj.sources.MappedObjectCombinedSource;
import srojak.sql.mapobj.sources.MappedObjectDataSourceFactory;
import srojak.sql.mapobj.sources.ObjectDatabaseSource;

/**
 * @author Stephen
 *
 */
public final class MappedObjectFactorySite<M extends MappedObjectTyped<M>> 
		implements MappedObjectFactory<M> {
	private final ClassKey _keyClass;
	private final ObservedActivity _activityCreate;
	private final SetOnceValue<ObjectMapping> _mapObj;

	public MappedObjectFactorySite(Class<M> classObj) {
		Objects.requireNonNull(classObj, "classObj");
		if (!MapObjPropertyFactoryStore.isReady()) {
			throw new InitializationRuntimeException(MapObjPropertyFactoryStore.class, "is not ready for use");
		}
		_keyClass = new ClassKey(classObj, false);
		_activityCreate = new VerbObjectActivity("create mapped object", _keyClass.toShortString());
		_mapObj = new SetOnceValue<ObjectMapping>(SetOnceValue.DEFAULT);
	}
	
	@Override
	public ClassKey makesClass() {
		return _keyClass;
	}

	@Override
	public void initialize(DiagnosticBehavior diag) throws MappedObjectException {
		Objects.requireNonNull(diag, "diag");
		Optional<ObjectMapping> optMapping = MappedObjectStore.getObjectMappingFor(_keyClass);
		ObjectMapping mapping = optMapping.orElse(null);
		if (mapping == null) {
			mapping = new ObjectMappingCarrier(_keyClass.getReferencedClass(), diag);
			mapping.process();
			MappedObjectStore.register(_keyClass, mapping);
		} else {
			diag.record(() -> "mapping for " + _keyClass.getSimpleName() + " found in catalog");
		}
		if (!mapping.isValid()) {
			throw new MappedObjectException(_keyClass, "mapping is not valid");
		}
		_mapObj.set(mapping);
	}
	
	@Override
	public void initialize() throws MappedObjectException {
		initialize(DiagnosticBehavior.NULL);
	}
	
	public boolean isReady() {
		return !_mapObj.isEmpty();
	}
	
	private void verifyState() {
		if (_mapObj.isEmpty()) {
			throw new InitializationRuntimeException(_keyClass.getReferencedClass(), "factory not initialized");
		}
		
	}
	
	@Override
	public ObservedActivity getFactoryActivity() {
		return _activityCreate;
	}
	
	@Override
	public ObjectMapping getMappingForObject() {
		return _mapObj.get();
	}

	@Override
	public Collation getCollationForColumn(String strColumn) {
		Objects.requireNonNull(strColumn, "strColumn");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		MappedObjectDataSourceProperty property = mapping.getPropertyForColumnNamed(strColumn);
		if (property instanceof MappedObjectTextProperty pText) {
			return pText.collation();
		} else {
			throw new IllegalArgumentException("column is not a character column");
		}
	}
	
	@Override
	public <P extends NullableComparable<P>> Comparator<P> getComparatorForColumnAs(String strColumn) {
		Objects.requireNonNull(strColumn, "strColumn");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		MappedObjectDataSourceProperty property = mapping.getPropertyForColumnNamed(strColumn);
		@SuppressWarnings("unchecked")
		Comparator<P> comparator = (Comparator<P>) property.getComparator();
		return comparator;
	}
	
	@Override
	public Optional<MappedObjectDataSourceProperty> getIdentityProperty() {
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		return mapping.getIdentityProperty();
	}

	@Override
	public ObjectDatabaseSource getDatabaseSource() {
		verifyState();
		return  _mapObj.get().getDatabaseSource();
	}

	@Override
	public MappedObjectCombinedSource<M> getCombinedSource() {
		verifyState();
		return new MappedObjectCombinedSourcePair<M>(this, _mapObj.get().getDatabaseSource());
	}

	@Override
	public MappedObjectCombinedSource<M> getCombinedSourceUsing(MappedObjectDataSourceFactory factorySource) {
		verifyState();
		return new MappedObjectCombinedSourcePair<M>(this, _mapObj.get().getDatabaseSourceUsing(factorySource));
	}
	
	@Override
	public M createInstance() throws MappedObjectException {
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		M obj = mapping.createInstance();
		return obj;
	}

	@Override
	public M createInstanceAndPopulateFrom(ResultSet rset) 
			throws MappedObjectException, SQLException {
		Objects.requireNonNull(rset, "rset");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		M obj = mapping.createInstance();
		mapping.populateFrom(rset, obj);
		obj.afterDatabaseAction(DatabaseAction.QUERY);
		return obj;
	}
	
	@Override
	public MappedObjectParseDescriptor createParser(List<NamedNullableTextReader> listOverrides,
			ParseOptions... options) {
		Objects.requireNonNull(listOverrides, "listOverrides");
		Objects.requireNonNull(options, "options");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		List<NamedNullableTextReader> listWork = new LinkedList<NamedNullableTextReader>();
		mapping.propertiesForDataSources().forEach(p -> {
			Optional<NamedNullableTextReader> optOverride
				= listOverrides.stream().filter(e -> e.isNameEqual(p.columnName())).findFirst();
			if (optOverride.isPresent()) {
				listWork.add(optOverride.get());
			} else {
				boolean bSkip = false;
				if (p.isIdentity()) {
					if (ArrayMethods.isTrueForAny(options, e -> e.equals(ParseOptions.INCLUDE_IDENTITY))) {
						bSkip = true;
					}
				} else if (p.isReadOnly()) {
					if (ArrayMethods.isTrueForAny(options, e -> e.equals(ParseOptions.INCLUDE_READONLY))) {
						bSkip = true;
					}
				}
				if (!p.canCreateTextReader()) {
					// don't know how to parse that
					bSkip = true;
				}
				if (!bSkip) {
					listWork.add(p.createNamedTextReader());
				}
			}			
		});
		if (listWork.isEmpty()) {
			throw new InvalidOperationException("createParser", "no eligible columns");
		}
		return new MappedObjectParseList(mapping.mappedObjectClass(), true, listWork);
	}

	@Override
	public M createInstanceAndPopulateFrom(MappedObjectParseDescriptor parsers, 
				OrderedList<String> listTokens) 
			throws PropertyTokenParseException {
		Objects.requireNonNull(parsers, "parsers");
		Objects.requireNonNull(listTokens, "listTokens");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		M obj = mapping.createInstance();
		mapping.populateFrom(parsers, obj, listTokens);
		return obj;
	}

	@Override
	public M createInstanceAndPopulateFrom(MappedObjectParseDescriptor parsers, 
				NamedTokenMap mapTokens) 
			throws PropertyTokenParseException {
		Objects.requireNonNull(parsers, "parsers");
		Objects.requireNonNull(mapTokens, "mapTokens");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		M obj = mapping.createInstance();
		mapping.populateFrom(parsers, obj, mapTokens);
		return obj;
	}
}
