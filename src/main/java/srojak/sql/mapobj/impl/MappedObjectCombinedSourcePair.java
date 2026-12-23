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
import java.sql.Statement;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import srojak.core.Single;
import srojak.sql.ConnectionFacade;
import srojak.sql.SQLCommon;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectFactory;
import srojak.sql.mapobj.sources.MappedObjectCombinedSource;
import srojak.sql.mapobj.sources.ObjectDatabaseSource;

/**
 * @author Stephen Rojak
 *
 */
public class MappedObjectCombinedSourcePair<M extends MappedObject> 
		implements MappedObjectCombinedSource<M> {
	private final MappedObjectFactory<M> _factory;
	private final ObjectDatabaseSource _source;

	/**
	 * 
	 */
	public MappedObjectCombinedSourcePair(MappedObjectFactory<M> factory,
			ObjectDatabaseSource source) {
		Objects.requireNonNull(factory, "factory");
		Objects.requireNonNull(source, "source");
		_factory = factory;
		_source = source;
	}

	@Override
	public ObjectDatabaseSource getSource() {
		return _source;
	}

	@Override
	public MappedObjectFactory<M> getFactory() {
		return _factory;
	}

	@Override
	public ResultSet executeQuery(Statement stmt) throws SQLException {
		return _source.executeQuery(stmt);
	}

	@Override
	public Single<M> readSingleFrom(Statement stmt) throws SQLException, MappedObjectException {
		ResultSet rset = executeQuery(stmt);
		if (!rset.next()) {
			return Single.empty();
		}
		M instance = _factory.createInstance();
		instance.fillFromResultSet(rset);
		if (rset.next()) {
			throw new MappedObjectException(_factory.makesClass(), "query returned more than one row");
		}
		return Single.of(instance);
	}

	private void readManyFromResultSet(ResultSet rset, Consumer<M> consumer) 
				throws MappedObjectException, SQLException {
		while (rset.next()) {
			M instance = _factory.createInstance();
			instance.fillFromResultSet(rset);
			consumer.accept(instance);
		}
	}

	@Override
	public void readFrom(Statement stmt, Consumer<M> consumer) throws SQLException, MappedObjectException {
		ResultSet rset = executeQuery(stmt);
		readManyFromResultSet(rset, consumer);
	}

	@Override
	public void readIntoListFrom(Statement stmt, List<M> list) throws SQLException, MappedObjectException {
		ResultSet rset = executeQuery(stmt);
		readManyFromResultSet(rset, m -> list.add(m));
	}

	@Override
	public Single<M> readSingleFrom(ConnectionFacade connect, int concurrency)
			throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		SQLCommon.validateConcurrency(concurrency);
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			return readSingleFrom(stmt);
		}
	}

	@Override
	public void readFrom(ConnectionFacade connect, int concurrency, Consumer<M> consumer)
			throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(consumer, "consumer");
		SQLCommon.validateConcurrency(concurrency);
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			ResultSet rset = executeQuery(stmt);
			readManyFromResultSet(rset, consumer);
		}
	}

	@Override
	public void readIntoListFrom(ConnectionFacade connect, int concurrency, List<M> list)
			throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(list, "list");
		SQLCommon.validateConcurrency(concurrency);
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			ResultSet rset = executeQuery(stmt);
			readManyFromResultSet(rset, m -> list.add(m));
		}
	}

}
