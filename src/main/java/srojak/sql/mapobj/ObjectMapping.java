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
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import srojak.core.collections.OrderedList;
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsIntTest;
import srojak.core.observe.ObservedActivity;
import srojak.mantle.collections.NamedTokenMap;
import srojak.sql.DatabaseAction;
import srojak.sql.ValueBindingException;
import srojak.sql.mapobj.parse.MappedObjectParseDescriptor;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.sources.MappedObjectDataSource;
import srojak.sql.mapobj.sources.ObjectDatabaseSource;
import srojak.sql.mapobj.sources.MappedObjectQueryDataSource;
import srojak.sql.mapobj.sources.MappedObjectSingleTableSource;
import srojak.sql.valbind.JdbcValueBinding;

/**
 * @author Stephen
 *
 */
public interface ObjectMapping {

	ClassKey mappedObjectClass();
	ObservedActivity getProcessActivity();
	FlagsIntTest getFlags();
	Stream<ObjectMappingIssue> issues();
	boolean isValid();
	boolean isProofTrial();
	boolean hasWarnings();
	boolean isKeyed();
	MappedObjectDataSource objDataSource();
	void process() throws MappedObjectException;
	Stream<MappedObjectDataSourceProperty> propertiesForDataSources();
	MappedObjectProperty getPropertyForFieldNamed(String strField);
	MappedObjectDataSourceProperty getPropertyForColumnNamed(String strColumn);
	MappedObjectRelatedProperty getPropertyForSymbolicName(String strSymbolic);
	Optional<MappedObjectDataSourceProperty> getIdentityProperty();
	ObjectDatabaseSource getDatabaseSource();
	ObjectDatabaseSource getDatabaseSourceUsing(MappedObjectSingleTableSource sourceData);
	ObjectDatabaseSource getDatabaseSourceUsing(MappedObjectQueryDataSource sourceData);
	<M extends MappedObject> M createInstance();
	<M extends MappedObject> void populateDefaults(M instance);
	<M extends MappedObject> void populateFrom(ResultSet rset, M instance) 
			throws SQLException;
	<M extends MappedObject> void populateFrom(MappedObjectParseDescriptor parsers, M instance,
			OrderedList<String> listTokens);
	<M extends MappedObject> void populateFrom(MappedObjectParseDescriptor parsers, M instance,
			NamedTokenMap mapTokens);
	<M extends MappedObject> List<JdbcValueBinding> bindPropertyValues(M instance, DatabaseAction action)
			throws ValueBindingException;
	<M extends MappedObject> List<JdbcValueBinding> bindPropertyValues(M instance, Collection<String> columnNames)
			throws ValueBindingException;
	
	static final int FLAGS_VALID = 0x1;
	static final int FLAGS_HAS_WARNINGS = 0x2;
	static final int FLAGS_PROCESSED = 0x4;
	static final int FLAGS_IS_KEYED = 0x8;
	static final int FLAGS_IS_PROOF_TRIAL = 0x10;
}
