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

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import srojak.change.ObjectSnapshot;
import srojak.collate.Collation;
import srojak.core.events.CommonEventListenerList;
import srojak.core.events.CommonEventListenerStore;
import srojak.core.events.ObjectPropertyChangeEvent;
import srojak.core.events.ObjectPropertyChangeListener;
import srojak.core.excepts.InvalidOperationException;
import srojak.core.logic.FlagsShort;
import srojak.core.logic.FlagsShortTest;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObsLevel;
import srojak.sql.DataObjectException;
import srojak.sql.DatabaseAction;
import srojak.sql.DatabaseTransaction;
import srojak.sql.ValueBindingException;
import srojak.sql.collections.JdbcValueBindingList;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.properties.MappedObjectTextProperty;
import srojak.sql.mapobj.properties.PropertyReceivesIdentityValue;
import srojak.sql.pstmt.BindableColumnNames;

/**
 * @author Stephen
 *
 */
public abstract class AbstractMappedObject
		implements MappedObject, MappedObjectFlags {
	protected final CommonEventListenerStore _listeners;
	private final FlagsShort _flagsMap;
	private ObjectMapping _mapping;
	
	protected AbstractMappedObject() {
		_listeners = new CommonEventListenerList();
		_flagsMap = new FlagsShort();
		_mapping = null;
	}
	
	protected AbstractMappedObject(ObjectMapping mapping) 
			throws MappedObjectException {
		_listeners = new CommonEventListenerList();
		Objects.requireNonNull(mapping, "mapping");
		_flagsMap = new FlagsShort();
		_mapping = mapping;
		if (_mapping.isProofTrial()) {
			CoreObservers.OBS_LOG.recordClassOf(ObsLevel.NOTICE, "proof instance", this);
		} else if (!_mapping.isValid()) {
			throw new MappedObjectException(_mapping.mappedObjectClass(), "class mapping is invalid");
		}
	}
	
	protected void validateMapping() {
		if (_mapping == null) {
			throw new IllegalStateException("no mapping defined");
		}
		if (!_mapping.isValid()) {
			throw new InvalidMappedObjectException(_mapping.mappedObjectClass().getReferencedClass(), "class mapping is invalid");
		}
	}
	
	protected void setFieldsToDefault()
				throws MappedObjectException {
		validateMapping();
		_mapping.populateDefaults(this);
	}
	
	void setObjectMapping(ObjectMapping mapping) {
		_mapping = mapping;
	}
	
	@Override
	public FlagsShortTest getMappingFlags() {
		return _flagsMap;
	}
	
	@Override
	public boolean isDirty() {
		return _flagsMap.test(FLAGS_MO_MODIFIED);
	}
	
	@Override
	public boolean isSourcedFromDatabase() {
		return _flagsMap.test(FLAGS_MO_FROM_DB);
	}
	
	@Override
	public boolean shouldDelete() {
		return _flagsMap.test(FLAGS_MO_SHOULD_DELETE);
	}
	
	@Override
	public boolean hasPendingCommit() {
		return _flagsMap.test(FLAGS_MO_PENDING_COMMIT);
	}

	protected void markDirty() {
		_flagsMap.set(FLAGS_MO_MODIFIED);
	}
	
	@Override
	public void markReadFromText() {
		_flagsMap.set(FLAGS_MO_MODIFIED);
	}

	@Override
	public void markForDeletion() {
		_flagsMap.set(FLAGS_MO_SHOULD_DELETE);
	}
	
	@Override
	public void restoreFlags(FlagsShortTest flags) {
		_flagsMap.copyFrom(flags);
	}
	
	protected void raiseObjectPropertyChange(ObjectPropertyChangeEvent event) {
		Objects.requireNonNull(event, "event");
		_listeners.forEach(ObjectPropertyChangeListener.class, ls -> ls.propertyChanged(event));
	}

	@Override
	public void raiseObjectPropertyChange(String strProperty, Object objValue) {
		ObjectPropertyChangeEvent event = new ObjectPropertyChangeEvent(this, strProperty, objValue);
		_listeners.forEach(ObjectPropertyChangeListener.class, ls -> ls.propertyChanged(event));
	}

	@Override
	public void afterDatabaseAction(DatabaseAction action) {
		Objects.requireNonNull(action, "action");
		switch (action) {
		case INSERT:
		case UPDATE:
		case DELETE:
			throw new InvalidOperationException(action.name(),
						"this form of afterDatabaseAction cannot be used");
			
		case QUERY:
			_flagsMap.clear(FLAGS_MO_MODIFIED);
			_flagsMap.set(FLAGS_MO_FROM_DB);
			break;
			
		default:
			// no effect
		}
	}

	protected void afterDatabaseAction(DatabaseAction action, boolean bIsInTransaction) {
		Objects.requireNonNull(action, "action");
		switch (action) {
		case INSERT:
		case UPDATE:
			_flagsMap.clear(FLAGS_MO_MODIFIED);
			_flagsMap.set(FLAGS_MO_FROM_DB); // if it wasn't before, it is now
			if (bIsInTransaction) {
				_flagsMap.set(FLAGS_MO_PENDING_COMMIT);
			}
			break;
			
		case QUERY:
			_flagsMap.clear(FLAGS_MO_MODIFIED);
			_flagsMap.set(FLAGS_MO_FROM_DB);
			break;
			
		case DELETE:
			_flagsMap.reset();
			if (bIsInTransaction) {
				_flagsMap.set(FLAGS_MO_PENDING_COMMIT);
			}
			break;
			
		default:
			// no effect
		}
	}
	
	protected Collation getCollationForField(String strField) 
			throws MappedObjectException {
		Objects.requireNonNull(strField, "strField");
		validateMapping();
		MappedObjectDataSourceProperty property = (MappedObjectDataSourceProperty) _mapping.getPropertyForFieldNamed(strField);
		if (property instanceof MappedObjectTextProperty pText) {
			return pText.collation();
		} else {
			throw new IllegalArgumentException("field is not a text field");
		}
	}
	
	protected void afterReading() {
		// base class method does nothing
	}
	
	@Override
	public MappedObjectRelatedProperty getRelatedProperty(String strSymbolicName) {
		Objects.requireNonNull(strSymbolicName, "strSymbolicName");
		validateMapping();
		return _mapping.getPropertyForSymbolicName(strSymbolicName);
	}

	@Override
	public void assignValue(String strSymbolicName, Object objValue) {
		Objects.requireNonNull(strSymbolicName, "strSymbolicName");
		Objects.requireNonNull(objValue, "objValue");
		validateMapping();
		MappedObjectRelatedProperty property = _mapping.getPropertyForSymbolicName(strSymbolicName);
		property.assign(this, objValue);
	}

	@Override
	public void assign(String strSymbolicName, Optional<?> optValue) {
		Objects.requireNonNull(strSymbolicName, "strSymbolicName");
		Objects.requireNonNull(optValue, "optValue");
		validateMapping();
		MappedObjectRelatedProperty property = _mapping.getPropertyForSymbolicName(strSymbolicName);
		property.assignOptional(this, optValue);
	}

	@Override
	public boolean hasIdentityProperty() throws DataObjectException {
		validateMapping();
		Optional<MappedObjectDataSourceProperty> opt = _mapping.getIdentityProperty();
		return opt.isPresent();
	}

	@Override
	public void postCommit() {
		_flagsMap.clear(FLAGS_MO_PENDING_COMMIT);
	}

	@Override
	public ObjectSnapshot save() {
		return new MappedObjectSnapshot(_mapping, this);
	}

	@Override
	public void revertTo(ObjectSnapshot snapshot) {
		Objects.requireNonNull(snapshot, "snapshot");
		snapshot.rollbackBase();
		_mapping.replacePropertyValuesFrom(this, snapshot.propertyValues(), false);
	}

	@Override
	public void fillFromResultSet(ResultSet rset) throws SQLException, MappedObjectException {
		Objects.requireNonNull(rset, "rset");
		_mapping.populateFrom(rset, this);
		afterDatabaseAction(DatabaseAction.QUERY, false);
		afterReading();
	}
	
	@Override
	public JdbcValueBindingList bindPropertyValues(DatabaseAction action) 
			throws DataObjectException, ValueBindingException {
		Objects.requireNonNull(action, "action");
		validateMapping();
		return _mapping.bindPropertyValues(this, action);
	}
	
	@Override
	public JdbcValueBindingList bindPropertyValues(Collection<String> columnNames) 
			throws DataObjectException, ValueBindingException {
		Objects.requireNonNull(columnNames, "columnNames");
		validateMapping();
		return _mapping.bindPropertyValues(this, columnNames);
	}

	@Override
	public Object getIdentityPropertyValue(PreparedStatement stmt) 
			throws DataObjectException, SQLException {
		Objects.requireNonNull(stmt, "stmt");
		validateMapping();
		Optional<MappedObjectDataSourceProperty> opt = _mapping.getIdentityProperty();
		if (opt.isPresent()) {
			PropertyReceivesIdentityValue receiver = (PropertyReceivesIdentityValue) opt.get();
			ResultSet rset = stmt.getGeneratedKeys();
			if (rset.next()) {
				receiver.setIdentityValueFrom(this, rset);
				return receiver.getFieldValue(this);
			}
		}
		return null;
	}

	@Override
	public void preInsert() {
		// base class method does nothing		
	}

	@Override
	public void preUpdate() {
		// base class method does nothing		
	}

	@Override
	public int insertSelf(PreparedStatement pstmt, 
				BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact) 
			throws DataObjectException, ValueBindingException, SQLException {
		Objects.requireNonNull(pstmt, "pstmt");
		Objects.requireNonNull(bindable, "bindable");
		Objects.requireNonNull(optTransact, "optTransact");
		if (optTransact.isPresent()) {
			optTransact.get().takeSnapshot(this);
		}
		preInsert();
		JdbcValueBindingList bindings = bindPropertyValues(DatabaseAction.INSERT);
		bindable.applyBindings(pstmt, bindings);
		int nRows = pstmt.executeUpdate();
		afterDatabaseAction(DatabaseAction.INSERT, optTransact.isPresent());
		pstmt.clearParameters();
		return nRows;
	}

	@Override
	public int insertSelf(PreparedStatement pstmt,
				BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact,
				MappedObjectDataSourceProperty propertyIdentity)
			throws DataObjectException, ValueBindingException, SQLException {
		Objects.requireNonNull(pstmt, "pstmt");
		Objects.requireNonNull(bindable, "bindable");
		Objects.requireNonNull(optTransact, "optTransact");
		Objects.requireNonNull(propertyIdentity, "propertyIdentity");
		if (optTransact.isPresent()) {
			optTransact.get().takeSnapshot(this);
		}
		preInsert();
		JdbcValueBindingList bindings = bindPropertyValues(DatabaseAction.INSERT);
		bindable.applyBindings(pstmt, bindings);
		int nRows = pstmt.executeUpdate();
		Object objIdent =  getIdentityPropertyValue(pstmt);;
		afterDatabaseAction(DatabaseAction.INSERT, optTransact.isPresent());
		pstmt.clearParameters();
		if (objIdent != null) {
			ObjectPropertyChangeEvent event 
					= new ObjectPropertyChangeEvent(this, propertyIdentity.fieldName(), objIdent);
			raiseObjectPropertyChange(event);
		}
		return nRows;
	}

	@Override
	public int updateSelf(PreparedStatement pstmt, 
				BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact) 
			throws DataObjectException, ValueBindingException, SQLException {
		Objects.requireNonNull(pstmt, "pstmt");
		Objects.requireNonNull(bindable, "bindable");
		Objects.requireNonNull(optTransact, "optTransact");
		preUpdate();
		JdbcValueBindingList bindings = bindPropertyValues(DatabaseAction.UPDATE);
		bindable.applyBindings(pstmt, bindings);
		int nRows = pstmt.executeUpdate();
		afterDatabaseAction(DatabaseAction.UPDATE, optTransact.isPresent());
		pstmt.clearParameters();
		return nRows;
	}

	@Override
	public int deleteSelf(PreparedStatement pstmt, 
				BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact) 
			throws DataObjectException, ValueBindingException, SQLException {
		Objects.requireNonNull(pstmt, "pstmt");
		Objects.requireNonNull(bindable, "bindable");
		Objects.requireNonNull(optTransact, "optTransact");
		JdbcValueBindingList bindings = bindPropertyValues(DatabaseAction.DELETE);
		bindable.applyBindings(pstmt, bindings);
		int nRows = pstmt.executeUpdate();
		afterDatabaseAction(DatabaseAction.DELETE, optTransact.isPresent());
		pstmt.clearParameters();
		return nRows;
	}

	private List<MappedObjectDataSourceProperty> getComparisonProperties() {
		if (_mapping.isKeyed()) {
			return _mapping.propertiesForDataSources().filter(p -> p.isKeyComponent())
					.sorted((a, b) -> Integer.compare(a.keyOrdinal(), b.keyOrdinal())).toList();
		} else {
			return _mapping.propertiesForDataSources().toList();
		}
	}

	@Override
	public int hashCode() {
		int[] hashProperties = null;
		List<MappedObjectDataSourceProperty> list = getComparisonProperties();
		hashProperties = new int[list.size()];
		int idx = 0;
		for (MappedObjectDataSourceProperty property : list) {
			int hashVal = 0;
			try {
				hashVal = property.getFieldValue(this).hashCode();
			} catch (InvalidMappedObjectException e) {
				// drive on
			}
			hashProperties[idx++] = hashVal;
		}
		return Arrays.hashCode(hashProperties);
	}
	
	protected boolean testEquality(MappedObject other) {
		Objects.requireNonNull(other, "other");
		List<MappedObjectDataSourceProperty> list = getComparisonProperties();
		for (MappedObjectDataSourceProperty property : list) {
			try {
				Object objThis = property.getFieldValue(this);
				Object objOther = property.getFieldValue(other);
				if (!objThis.equals(objOther)) {
					return false;
				}
			} catch (InvalidMappedObjectException e) {
				// can't continue
				return false;
			}
		}
		return true;
	}

	@Override
	public void addObjectPropertyChangeListener(ObjectPropertyChangeListener listener) {
		_listeners.add(ObjectPropertyChangeListener.class, listener);
	}

	@Override
	public void removeObjectPropertyChangeListener(ObjectPropertyChangeListener listener) {
		_listeners.remove(ObjectPropertyChangeListener.class, listener);
	}
}
