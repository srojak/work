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
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

import srojak.core.data.DataErrorSeverity;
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
import srojak.sql.DatabaseAction;
import srojak.sql.ValueBindingException;
import srojak.sql.mapobj.AbstractMappedObject;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectProofing;
import srojak.sql.mapobj.MappedObjectDataSource;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.ObjectMappingIssue;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.sources.AbstractMappedObjectDataSource;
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
	private AbstractMappedObjectDataSource _objSource;
	private Constructor<?> _constr;
	
	private static final DebugSwitch _swDebugClass;
	
	static {
		DebugNexus debug = new DebugNexus(DebugAccessConsFlags.CONS_NONE);
		Class<?> classThis = ObjectMappingCarrier.class;
		_swDebugClass = debug.getSwitch(DebugSwitchTool.makeClassKey(classThis));
	}
	
	public ObjectMappingCarrier(Class<?> classMappedObject) {
		Objects.requireNonNull(classMappedObject, "classMappedObject");
		_classMapped = new ClassKey(classMappedObject);
		_flags = new FlagsInt();
		_listIssues = new LinkedList<ObjectMappingIssue>();
		_properties = new MappedObjectPropertyStore();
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
	
	private Object createInstance(Constructor<?> constructor) 
			throws MappedObjectException {
		try {
			return constructor.newInstance(this);
		} catch (InstantiationException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc, false);
			throw new MappedObjectException(_classMapped, "constructor instantiation", exc);
		} catch (IllegalAccessException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc, false);
			throw new MappedObjectException(_classMapped, "constructor access", exc);
		} catch (IllegalArgumentException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc, false);
			throw new MappedObjectException(_classMapped, "constructor argument", exc);
		} catch (InvocationTargetException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, getProcessActivity(), exc, false);
			throw new MappedObjectException(_classMapped, "constructor invocation", exc);
		}
	}
	
	@Override
	public void process() throws MappedObjectException {
		_swDebugClass.traceEnter(TraceLevel.HIGH, () -> "processing mappings for " + _classMapped.getName());
		ObjectMappingProcessor processor = new ObjectMappingProcessor(this);
		
		_objSource = processor.getSource();
		
		processor.findFields();
		
		processor.evaluateFields();
		
		processor.applyProperties(_properties);
		
		_constr = processor.getMappingConstructor();
		
		// do final checks
		
		_flags.set(FLAGS_PROCESSED);
		if (MappedObjectProofing.proveConstructor()) {
			_flags.set(FLAGS_IS_PROOF_TRIAL);
			try {
				Object obj = createInstance(_constr);
			} finally {
				_flags.clear(FLAGS_IS_PROOF_TRIAL);
			}
		}
		
		_flags.set(FLAGS_VALID);
		_objSource.markValid();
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
	public <M extends MappedObject> M createInstance() 
			throws MappedObjectException {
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
	public <M extends MappedObject> void populateDefaults(M instance)
			throws MappedObjectException {
		Objects.requireNonNull(instance, "instance");
		if (!isValid()) {
			throw new MappedObjectException(_classMapped, "invalid mapping");
		}
		for (MappedObjectDataSourceProperty p : _properties.listOfColumnProperties()) {
			p.setFieldToDefault(instance);
		}
		populateRelatedObjectDefaults(instance);
	}

	@Override
	public <M extends MappedObject> void populateFrom(ResultSet rset, M instance) 
			throws SQLException, MappedObjectException {
		Objects.requireNonNull(rset, "rset");
		Objects.requireNonNull(instance, "instance");
		if (!isValid()) {
			throw new MappedObjectException(_classMapped, "invalid mapping");
		}
		for (MappedObjectDataSourceProperty p : _properties.listOfColumnProperties()) {
			p.readIntoProperty(instance, rset);
		}
		populateRelatedObjectDefaults(instance);
	}
	
	private <M extends MappedObject> JdbcValueBinding bindPropertyValue(M instance, 
			MappedObjectDataSourceProperty property)
				throws ValueBindingException {
		return property.bind(instance);
	}

	@Override
	public <M extends MappedObject> List<JdbcValueBinding> bindPropertyValues(M instance, DatabaseAction action)
			throws MappedObjectException, ValueBindingException {
		Objects.requireNonNull(instance, "instance");
		Objects.requireNonNull(action, "action");
		if (!isValid()) {
			throw new MappedObjectException(_classMapped, "invalid mapping");
		}
		List<MappedObjectDataSourceProperty> listWork = _properties.listOfColumnProperties();
		List<JdbcValueBinding> listBindings = new ArrayList<JdbcValueBinding>(listWork.size());
		for (MappedObjectDataSourceProperty p : listWork) {
			if (action == DatabaseAction.INSERT) {
				if (p.isIdentity() || p.isReadOnly()) {
					continue;
				}
			}
			JdbcValueBinding binding = bindPropertyValue(instance, p);
			listBindings.add(binding);
		}
		return listBindings;
	}

	@Override
	public <M extends MappedObject> List<JdbcValueBinding> bindPropertyValues(M instance,
			Collection<String> columnNames) 
					throws MappedObjectException, ValueBindingException {
		Objects.requireNonNull(instance, "instance");
		Objects.requireNonNull(columnNames, "columnNames");
		int nColumns = columnNames.size();
		if (nColumns == 0) {
			throw new IllegalArgumentException("columnNames is empty");
		}
		if (!isValid()) {
			throw new MappedObjectException(_classMapped, "invalid mapping");
		}
		Map<String, MappedObjectDataSourceProperty> mapColumns
			= new HashMap<String, MappedObjectDataSourceProperty>();
		propertiesForDataSources().forEach(p -> mapColumns.put(p.columnName(), p));
		List<JdbcValueBinding> listBindings = new ArrayList<JdbcValueBinding>(nColumns);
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
