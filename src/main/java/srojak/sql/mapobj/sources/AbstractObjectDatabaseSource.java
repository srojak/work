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
package srojak.sql.mapobj.sources;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Stream;

import srojak.core.keys.ClassKey;
import srojak.core.observe.SourceLocation;
import srojak.sql.ConnectionFacade;
import srojak.sql.DataObjectException;
import srojak.sql.DatabaseAction;
import srojak.sql.InvalidSQLOperationException;
import srojak.sql.SQLCommon;
import srojak.sql.SQLLogger;
import srojak.sql.ValueBindingException;
import srojak.sql.collections.JdbcValueBindingList;
import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.InvalidMappedObjectException;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.pstmt.StatementWithColumnNames;
import srojak.sql.query.QueryBuildSession;
import srojak.sql.query.QueryProcessor;
import srojak.sql.query.QueryProcessorStandard;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractObjectDatabaseSource
		implements ObjectDatabaseSource {
	protected final ObjectMapping _mapping;
	private final List<MappedObjectDataSourceProperty> _listSourceProperties;
	
	protected AbstractObjectDatabaseSource(ObjectMapping mapping) {
		Objects.requireNonNull(mapping, "mapping");
		if (!mapping.isValid()) {
			throw new InvalidMappedObjectException(
					mapping.mappedObjectClass().getReferencedClass(), "mapping is not valid");
		}
		_mapping = mapping;
		_listSourceProperties = new ArrayList<>(mapping.propertiesForDataSources().toList());
	}
	
	protected ClassKey getMappedObjectClassKey() {
		return _mapping.mappedObjectClass();
	}
	
	protected Stream<MappedObjectDataSourceProperty> streamDataSourceProperties() {
		return _listSourceProperties.stream();
	}
	
	protected void generateSelectColumns(StringBuilder sbStatement) {
		StringJoiner joiner = new StringJoiner(", ");
		_listSourceProperties.stream().map(p -> p.getSqlText()).forEach(s -> joiner.add(s));
		sbStatement.append(joiner.toString());
		
	}
	
	@Override
	public String[] columnReferenceNames() {
		return _listSourceProperties.stream().map(p -> p.columnName()).toArray(n -> new String[n]);
	}

	@Override
	public SelectColumn[] columnNames() {
		return _listSourceProperties.stream().map(p -> p.getSelectColumn()).toArray(n -> new SelectColumn[n]);
	}
	
	protected abstract String generateQueryText(ObjectMapping mapping);

	@Override
	public ResultSet executeQuery(Statement stmt) throws SQLException {
		Objects.requireNonNull(stmt, "stmt");
		String strQuery = generateQueryText(_mapping);
		SQLLogger.logSQL(SourceLocation.here(), DatabaseAction.QUERY, strQuery);
		return stmt.executeQuery(strQuery);
	}

	@Override
	public PreparedStatement prepareStatementFrom(ConnectionFacade connection, StatementWithColumnNames genStmt)
			throws SQLException {
		Objects.requireNonNull(connection, "connection");
		Objects.requireNonNull(genStmt, "genStmt");
		String strText = genStmt.text();
		SQLLogger.logSQL(SourceLocation.caller(), genStmt.DBAction(), strText);
		if (genStmt.DBAction() == DatabaseAction.INSERT) {
			return connection.prepareStatement(strText, Statement.RETURN_GENERATED_KEYS);
		} else {
			return connection.prepareStatement(strText);
		}
	}

	@Override
	public <M extends MappedObject> void applyBindings(PreparedStatement stmt, 
				StatementWithColumnNames genStmt, M instance)
			throws SQLException, ValueBindingException, DataObjectException {
		Objects.requireNonNull(stmt, "stmt");
		Objects.requireNonNull(genStmt, "genStmt");
		Objects.requireNonNull(instance, "instance");
		JdbcValueBindingList listBindings = instance.bindPropertyValues(genStmt.DBAction());
		genStmt.applyBindings(stmt, listBindings);
		
	}

	@Override
	public <M extends MappedObject> int applyInsert(ConnectionFacade connection, List<M> listObjects)
			throws SQLException, ValueBindingException, DataObjectException {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"INSERT is not permitted");
	}

	@Override
	public <M extends MappedObject> int applyUpdate(ConnectionFacade connection, List<M> listObjects)
			throws SQLException, ValueBindingException, DataObjectException {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"UPDATE is not permitted");
	}

	@Override
	public <M extends MappedObject> int applyUpdate(ConnectionFacade connection, List<M> listObjects,
			List<M> listUpdated) throws SQLException, ValueBindingException, DataObjectException {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"UPDATE is not permitted");
	}

	@Override
	public <M extends MappedObject> int applyDelete(ConnectionFacade connection, List<M> listObjects)
			throws SQLException, ValueBindingException, DataObjectException {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"DELETE is not permitted");
	}

	@Override
	public <M extends MappedObject> int applyDelete(ConnectionFacade connection, List<M> listObjects,
			List<M> listDeleted) throws SQLException, ValueBindingException, DataObjectException {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"DELETE is not permitted");
	}
}
