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

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Comparator;
import java.util.Objects;

import srojak.collate.Collation;
import srojak.core.excepts.InitializationRuntimeException;
import srojak.core.field.SetOnce;
import srojak.core.keys.ClassKey;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.activity.VerbObjectActivity;
import srojak.numerics.NullableComparable;
import srojak.sql.DatabaseAction;
import srojak.sql.SQLCommon;
import srojak.sql.mapobj.factories.MapObjPropertyFactoryStore;
import srojak.sql.mapobj.impl.MappedObjectStore;
import srojak.sql.mapobj.impl.ObjectMappingCarrier;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectTextProperty;

/**
 * @author Stephen
 *
 */
public final class MappedObjectFactorySite<M extends MappedObjectTyped<M>> 
		implements MappedObjectFactory<M> {
	private final ClassKey _keyClass;
	private final ObservedActivity _activityCreate;
	private final SetOnce<ObjectMapping> _mapObj;

	public MappedObjectFactorySite(Class<M> classObj) {
		Objects.requireNonNull(classObj, "classObj");
		_keyClass = new ClassKey(classObj, false);
		_activityCreate = new VerbObjectActivity("create mapped object", _keyClass.toShortString());
		_mapObj = new SetOnce<ObjectMapping>(SetOnce.DEFAULT);
		MapObjPropertyFactoryStore.initialize();
	}
	
	@Override
	public ClassKey makesClass() {
		return _keyClass;
	}

	/**
	 * @throws MappedObjectException 
	 * 
	 */
	@Override
	public void initialize() throws MappedObjectException {
		
		ObjectMapping mapping = MappedObjectStore.getObjectMappingFor(_keyClass);
		if (mapping == null) {
			mapping = new ObjectMappingCarrier(_keyClass.getReferencedClass());
			mapping.process();
			MappedObjectStore.register(_keyClass, mapping);
		}
		if (!mapping.isValid()) {
			throw new MappedObjectException(_keyClass, "mapping is not valid");
		}
		_mapObj.set(mapping);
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
	public ResultSet executeReadQuery(Statement stmt) 
			throws SQLException {
		Objects.requireNonNull(stmt, "stmt");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		// TODO: this is the place to make changes
		MappedObjectDataSource source = mapping.objDataSource();
		String strQueryText = source.stmtRead(mapping);
		if (MappedObjectProofing.logGeneratedSQL()) {
			CoreObservers.OBS_LOG.recordNoLocation(MappedObjectProofing.logGeneratedSQLAtLevel(), "query: " + strQueryText);
		}
		return stmt.executeQuery(strQueryText);
	}
	
	@Override
	public ResultSet executeReadQuery(Statement stmt, MappedObjectDataSource sourceData)
			throws SQLException {
		Objects.requireNonNull(stmt, "stmt");
		Objects.requireNonNull(sourceData, "sourceData");
		verifyState();
		ObjectMapping mapping = _mapObj.get();
		String strQueryText = sourceData.stmtRead(mapping);
		if (MappedObjectProofing.logGeneratedSQL()) {
			CoreObservers.OBS_LOG.recordNoLocation(MappedObjectProofing.logGeneratedSQLAtLevel(), "query: " + strQueryText);
		}
		return stmt.executeQuery(strQueryText);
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
}
