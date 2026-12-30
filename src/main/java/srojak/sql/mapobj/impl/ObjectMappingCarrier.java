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

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

import srojak.change.ObjectPropertyValue;
import srojak.core.collections.OrderedList;
import srojak.core.data.DataErrorSeverity;
import srojak.core.diag.DiagnosticBehavior;
import srojak.core.excepts.KeyNotFoundException;
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsInt;
import srojak.core.logic.FlagsIntTest;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.TraceLevel;
import srojak.core.observe.activity.VerbObjectActivity;
import srojak.core.specialized.IntegerCounter;
import srojak.debug.DebugAccessConsFlags;
import srojak.debug.DebugNexus;
import srojak.debug.DebugSwitch;
import srojak.debug.DebugSwitchTool;
import srojak.mantle.collections.NamedTokenMap;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.DatabaseAction;
import srojak.sql.InvalidSQLOperationException;
import srojak.sql.ValueBindingException;
import srojak.sql.collections.JdbcValueBindingArrayList;
import srojak.sql.collections.JdbcValueBindingList;
import srojak.sql.mapobj.InvalidMappedObjectException;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectProofing;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.ObjectMappingIssue;
import srojak.sql.mapobj.PropertyTokenParseException;
import srojak.sql.mapobj.parse.MappedObjectParseDescriptor;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.sources.AbstractMappedObjectDataSource;
import srojak.sql.mapobj.sources.MappedObjectDataSource;
import srojak.sql.mapobj.sources.MappedObjectDataSourceFactory;
import srojak.sql.mapobj.sources.MappedObjectQueryDataSource;
import srojak.sql.mapobj.sources.MappedObjectSingleTableSource;
import srojak.sql.mapobj.sources.ObjectDatabaseSource;
import srojak.sql.mapobj.sources.ObjectDatabaseSourceQueryOnly;
import srojak.sql.mapobj.sources.ObjectDatabaseSourceSingleTable;
import srojak.sql.valbind.JdbcValueBinding;

/**
 * @author Stephen
 *
 */
public class ObjectMappingCarrier 
		implements ObjectMapping {
	private final ClassKey _classMapped;
	private final FlagsInt _flags;
	private final List<ObjectMappingIssue> _listIssues;
	private final MappedObjectPropertyStore _properties;
	private final DiagnosticBehavior _bhvDiag;
	private AbstractMappedObjectDataSource _objSource;
	private Constructor<?> _constr;
	
	private static final DebugSwitch _swDebugClass;
	
	static {
		DebugNexus debug = new DebugNexus(DebugAccessConsFlags.CONS_NONE);
		Class<?> classThis = ObjectMappingCarrier.class;
		_swDebugClass = debug.getSwitch(DebugSwitchTool.makeClassKey(classThis));
	}
	
	public ObjectMappingCarrier(Class<?> classMappedObject, DiagnosticBehavior diag) {
		Objects.requireNonNull(classMappedObject, "classMappedObject");
		Objects.requireNonNull(diag, "diag");
		_classMapped = new ClassKey(classMappedObject);
		_flags = new FlagsInt();
		_listIssues = new LinkedList<ObjectMappingIssue>();
		_properties = new MappedObjectPropertyStore();
		_bhvDiag = diag;
	}

	@Override
	public ClassKey mappedObjectClass() {
		return _classMapped;
	}

	@Override
	public ObservedActivity getProcessActivity() {
		return new VerbObjectActivity("process mapping", _classMapped.getName());
	}

	@Override
	public FlagsIntTest getFlags() {
		return _flags;
	}

	@Override
	public boolean isValid() {
		return _flags.test(FLAGS_VALID);
	}

	@Override
	public boolean isProofTrial() {
		return _flags.test(FLAGS_IS_PROOF_TRIAL);
	}

	@Override
	public boolean hasWarnings() {
		return _flags.test(FLAGS_HAS_WARNINGS);
	}

	@Override
	public boolean isKeyed() {
		return _flags.test(FLAGS_IS_KEYED);
	}

	@Override
	public Stream<ObjectMappingIssue> issues() {
		return _listIssues.stream();
	}
	
	@Override
	public MappedObjectDataSource objDataSource() {
		return _objSource;
	}

	@Override
	public Stream<MappedObjectDataSourceProperty> propertiesForDataSources() {
		return _properties.propertiesforColumns();
	}

	@Override
	public Stream<MappedObjectRelatedProperty> propertiesForRelatedObjects() {
		return _properties.propertiesforRelatedObjects();
	}

	@Override
	public ObjectDatabaseSource getDatabaseSource() {
		if (_objSource instanceof MappedObjectSingleTableSource sts) {
			return new ObjectDatabaseSourceSingleTable(this, sts);
		} else if (_objSource instanceof MappedObjectQueryDataSource qds) {
			return new ObjectDatabaseSourceQueryOnly(this, qds);
		} else {
			throw new InvalidSQLOperationException(_classMapped.getSimpleName(),
					"does not support database operations directly");
		}
	}
	
	@Override
	public ObjectDatabaseSource getDatabaseSourceUsing(MappedObjectDataSourceFactory factorySource) {
		Objects.requireNonNull(factorySource, "factorySource");
		ClassKey keyProduct = factorySource.productClass();
		if (_objSource instanceof MappedObjectSingleTableSource sts) {
			if (!keyProduct.isKeyFor(_objSource.getClass())) {
				throw new InvalidSQLOperationException(_classMapped.getSimpleName(),
						"data source cannot be subsituted");
			}
			return new ObjectDatabaseSourceSingleTable(this, 
					factorySource.create(MappedObjectSingleTableSource.class));
		} else if (_objSource instanceof MappedObjectQueryDataSource qds) {
			if (!keyProduct.isKeyFor(_objSource.getClass())) {
				throw new InvalidSQLOperationException(_classMapped.getSimpleName(),
						"data source cannot be subsituted");
			}
			return new ObjectDatabaseSourceQueryOnly(this,
					factorySource.create(MappedObjectQueryDataSource.class));
		} else {
			throw new InvalidSQLOperationException(_classMapped.getSimpleName(),
					"does not support database operations directly");
		}
	}

	void applyFlag(boolean bState, int mask) {
		_flags.apply(bState, mask);
	}

	void recordWarning(String strText) {
		ObjectMappingIssueBox issue = new ObjectMappingIssueBox(_classMapped, DataErrorSeverity.WARN, strText);
		_listIssues.add(issue);
		_swDebugClass.record(ObsLevel.WARN, strText);
		_flags.set(FLAGS_HAS_WARNINGS);
	}
	
	void recordError(IntegerCounter countErrors, String strText) {
		ObjectMappingIssueBox issue = new ObjectMappingIssueBox(_classMapped, DataErrorSeverity.ERROR, strText);
		_listIssues.add(issue);
		_swDebugClass.record(ObsLevel.ERROR, strText);
		countErrors.increment();
	}
	
	private Object createInstance(Constructor<?> constructor) {
		try {
			return constructor.newInstance(this);
		} catch (InstantiationException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc);
			throw new InvalidMappedObjectException(_classMapped.getReferencedClass(), 
					"constructor instantiation", exc);
		} catch (IllegalAccessException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc);
			throw new InvalidMappedObjectException(_classMapped.getReferencedClass(), 
					"constructor access", exc);
		} catch (IllegalArgumentException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc);
			throw new InvalidMappedObjectException(_classMapped.getReferencedClass(), 
					"constructor argument", exc);
		} catch (InvocationTargetException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc);
			throw new InvalidMappedObjectException(_classMapped.getReferencedClass(), 
					"constructor invocation", exc);
		}
	}
	
	@Override
	public void process() throws MappedObjectException {
		_swDebugClass.traceEnter(TraceLevel.HIGH, () -> "processing mappings for " + _classMapped.getName());
		ObjectMappingProcessor processor = new ObjectMappingProcessor(this);
		
		_objSource = processor.getSource();
		
		processor.findFields();
		
		processor.evaluateFields(_bhvDiag);
		
		processor.applyProperties(_properties);
		
		_constr = processor.getMappingConstructor();
		
		// do final checks
		
		_flags.set(FLAGS_PROCESSED);
		if (MappedObjectProofing.proveConstructor()) {
			_flags.set(FLAGS_IS_PROOF_TRIAL);
			try {
				@SuppressWarnings("unused")
				Object obj = createInstance(_constr);
			} finally {
				_flags.clear(FLAGS_IS_PROOF_TRIAL);
			}
		}
		
		_flags.set(FLAGS_VALID);
		_objSource.markValid();
	}
	
	private void checkValidity() {
		if (!isValid()) {
			throw new InvalidMappedObjectException(_classMapped.getReferencedClass(), "invalid mapping");
		}
	}

	@Override
	public MappedObjectDataSourceProperty getPropertyForFieldNamed(String strField) {
		Objects.requireNonNull(strField, "strField");
		Optional<MappedObjectDataSourceProperty> optDataSource
			= _properties.propertiesforColumns().filter(p -> p.fieldNameEquals(strField)).findFirst();
		if (optDataSource.isPresent())
			return optDataSource.get();
		Optional<MappedObjectRelatedProperty> optRelated
			= _properties.propertiesforRelatedObjects().filter(p -> p.fieldNameEquals(strField)).findFirst();
		if (optRelated.isPresent()) {
			return optDataSource.get();
		}
		throw new KeyNotFoundException(strField, "named field not found");
	}

	@Override
	public MappedObjectDataSourceProperty getPropertyForColumnNamed(String strColumn) {
		Objects.requireNonNull(strColumn, "strColumn");
		Optional<MappedObjectDataSourceProperty> opt
			= _properties.propertiesforColumns().filter(p -> p.columnNameEquals(strColumn)).findFirst();
		if (opt.isEmpty()) {
			throw new KeyNotFoundException(strColumn, "named column not found");
		} else {
			return opt.get();
		}
	}

	@Override
	public MappedObjectRelatedProperty getPropertyForSymbolicName(String strSymbolic) {
		Objects.requireNonNull(strSymbolic, "strSymbolic");
		Optional<MappedObjectRelatedProperty> opt
			= _properties.propertiesforRelatedObjects().filter(p -> p.isSymbolicNameEqual(strSymbolic)).findFirst();
		if (opt.isEmpty()) {
			throw new KeyNotFoundException(strSymbolic, "symbolic name not found");
		} else {
			return opt.get();
		}
	}

	@Override
	public Optional<MappedObjectDataSourceProperty> getIdentityProperty() {
		// it is not an error if no such property exists
		return _properties.propertiesforColumns().filter(p -> p.isIdentity()).findFirst();
	}

	@SuppressWarnings("unchecked")
	@Override
	public <M extends MappedObject> M createInstance() {
		return (M) createInstance(_constr);
	}
	
	private <M extends MappedObject> void populateRelatedObjectDefaults(M instance) {
		if (_properties.hasRelatedObjects()) {
			for (MappedObjectRelatedProperty p : _properties.listOfRelatedObjectProperties()) {
				p.reset(instance);
			}
		}
	}

	@Override
	public <M extends MappedObject> void populateDefaults(M instance) {
		Objects.requireNonNull(instance, "instance");
		checkValidity();
		for (MappedObjectDataSourceProperty p : _properties.listOfColumnProperties()) {
			p.setFieldToDefault(instance);
		}
		populateRelatedObjectDefaults(instance);
	}

	@Override
	public <M extends MappedObject> void replacePropertyValuesFrom(M instance, 
			List<ObjectPropertyValue> listValues, boolean bRaisePropertyChange) {
		Objects.requireNonNull(instance, "instance");
		Objects.requireNonNull(listValues, "listValues");
		checkValidity();
		for (ObjectPropertyValue opv : listValues) {
			Optional<MappedObjectProperty> optProperty
				= _properties.getPropertyWhere(p -> p.fieldNameEquals(opv.getName()));
			if (optProperty.isPresent()) {
				optProperty.get().setFieldValue(instance, opv.value(), 
						bRaisePropertyChange);
			}
		}
	}

	@Override
	public <M extends MappedObject> void populateFrom(ResultSet rset, M instance) 
			throws SQLException {
		Objects.requireNonNull(rset, "rset");
		Objects.requireNonNull(instance, "instance");
		checkValidity();
		for (MappedObjectDataSourceProperty p : _properties.listOfColumnProperties()) {
			p.readIntoProperty(instance, rset);
		}
		populateRelatedObjectDefaults(instance);
	}

	@Override
	public <M extends MappedObject> void populateFrom(MappedObjectParseDescriptor parsers, 
				M instance, OrderedList<String> listTokens) 
			throws PropertyTokenParseException {
		Objects.requireNonNull(parsers, "parsers");
		Objects.requireNonNull(listTokens, "listTokens");
		List<NamedNullableTextReader> listColumns = parsers.stream().toList();
		for (int idx = 0; idx < listColumns.size(); idx++) {
			NamedNullableTextReader nnp = listColumns.get(idx);
			Optional<MappedObjectDataSourceProperty> opt
				= _properties.propertiesforColumns().filter(p -> p.columnNameEquals(nnp.getName())).findFirst();
			MappedObjectDataSourceProperty property = opt.get();
			String strToken = listTokens.get(idx);
			try {
				property.setFieldValue(instance, nnp.read(strToken), false);
			} catch (Exception exc) {
				throw new PropertyTokenParseException(property.fieldName(), 
						strToken, "caught exception during parse", exc);
			}
		}
		instance.markReadFromText();
	}

	@Override
	public <M extends MappedObject> void populateFrom(MappedObjectParseDescriptor parsers, 
				M instance,	NamedTokenMap mapTokens) 
			throws PropertyTokenParseException {
		Objects.requireNonNull(parsers, "parsers");
		Objects.requireNonNull(mapTokens, "mapTokens");
		List<NamedNullableTextReader> listColumns = parsers.stream().toList();
		for (int idx = 0; idx < listColumns.size(); idx++) {
			NamedNullableTextReader nnp = listColumns.get(idx);
			Optional<MappedObjectDataSourceProperty> opt
				= _properties.propertiesforColumns().filter(p -> p.columnNameEquals(nnp.getName())).findFirst();
			MappedObjectDataSourceProperty property = opt.get();
			String strToken = mapTokens.get(nnp.getName());
			try {
				property.setFieldValue(instance, nnp.read(strToken), false);
			} catch (Exception exc) {
				throw new PropertyTokenParseException(property.fieldName(), 
						strToken, "caught exception during parse", exc);
			}
		}
		instance.markReadFromText();
	}

	private <M extends MappedObject> JdbcValueBinding bindPropertyValue(M instance, 
			MappedObjectDataSourceProperty property)
				throws ValueBindingException {
		return property.bind(instance);
	}

	@Override
	public <M extends MappedObject> JdbcValueBindingList bindPropertyValues(M instance, DatabaseAction action)
			throws ValueBindingException {
		Objects.requireNonNull(instance, "instance");
		Objects.requireNonNull(action, "action");
		checkValidity();
		List<MappedObjectDataSourceProperty> listWork = _properties.listOfColumnProperties();
		JdbcValueBindingArrayList listBindings = new JdbcValueBindingArrayList(listWork.size());
		for (MappedObjectDataSourceProperty p : listWork) {
			if (action == DatabaseAction.INSERT) {
				if (p.isIdentity() || p.isReadOnly() || p.doNotInsert()) {
					continue;
				}
			}
			JdbcValueBinding binding = bindPropertyValue(instance, p);
			listBindings.add(binding);
		}
		return listBindings;
	}

	@Override
	public <M extends MappedObject> JdbcValueBindingList bindPropertyValues(M instance,
			Collection<String> columnNames) 
					throws ValueBindingException {
		Objects.requireNonNull(instance, "instance");
		Objects.requireNonNull(columnNames, "columnNames");
		int nColumns = columnNames.size();
		if (nColumns == 0) {
			throw new IllegalArgumentException("columnNames is empty");
		}
		checkValidity();
		Map<String, MappedObjectDataSourceProperty> mapColumns
			= new HashMap<String, MappedObjectDataSourceProperty>();
		propertiesForDataSources().forEach(p -> mapColumns.put(p.columnName(), p));
		JdbcValueBindingArrayList listBindings = new JdbcValueBindingArrayList(nColumns);
		List<String> listUnresolvedColumns = new LinkedList<String>();
		for (String nameColumn : columnNames) {
			MappedObjectDataSourceProperty property = mapColumns.get(nameColumn);
			if (property == null) {
				listUnresolvedColumns.add(nameColumn);
			} else {
				JdbcValueBinding binding = bindPropertyValue(instance, property);
				listBindings.add(binding);
			}
		}
		if (!listUnresolvedColumns.isEmpty()) {
			
			throw new ValueBindingException(_classMapped.toShortString(), 
					"unresolved columns: " + String.join(", ", listUnresolvedColumns));
		}
		return listBindings;
	}
}
