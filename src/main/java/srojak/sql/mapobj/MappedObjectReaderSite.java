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

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import srojak.core.Single;
import srojak.sql.mapobj.collections.NamedMappedObjectFactoryList;

/**
 * @author Stephen
 *
 */
public class MappedObjectReaderSite 
		implements MappedObjectReader {
	//TODO: refactor around common functionality	
	
	@Override
	public <M extends MappedObjectTyped<M>> Single<M> readSingleFrom(Statement stmt, MappedObjectFactory<M> factory)
			throws SQLException, MappedObjectException {
		ResultSet rset = factory.executeReadQuery(stmt);
		if (!rset.next()) {
			return Single.empty();
		}
		M instance = factory.createInstance();
		instance.fillFromResultSet(rset);
		if (rset.next()) {
			throw new MappedObjectException(factory.makesClass(), "query returned more than one row");
		}
		return Single.of(instance);
	}
	
	private <M extends MappedObjectTyped<M>> 
		void readManyFromResultSet(ResultSet rset, MappedObjectFactory<M> factory, Consumer<M> consumer) 
				throws MappedObjectException, SQLException {
		while (rset.next()) {
			M instance = factory.createInstance();
			instance.fillFromResultSet(rset);
			consumer.accept(instance);
		}
	}

	private <M extends MappedObjectTyped<M>> void readFromStatement(Statement stmt, 
			MappedObjectFactory<M> factory, Consumer<M> consumer)
					throws SQLException, MappedObjectException {
		ResultSet rset = factory.executeReadQuery(stmt);
		while (rset.next()) {
			M instance = factory.createInstance();
			instance.fillFromResultSet(rset);
			consumer.accept(instance);
		}
	}
	
	private void validateConcurrency(int concurrency) {
		// whatever the allowable values of concurrency are,
		// we know they are positive
		if (concurrency <= 0) {
			throw new IllegalArgumentException("invalid concurrency");
		}
	}

	@Override
	public <M extends MappedObjectTyped<M>> List<M> readFrom(Statement stmt, MappedObjectFactory<M> factory) 
			throws SQLException, MappedObjectException {
		Objects.requireNonNull(stmt, "stmt");
		Objects.requireNonNull(factory, "factory");
		if (stmt.isClosed()) {
			throw new IllegalArgumentException("stmt is closed");
		}
		List<M> listObjs = new LinkedList<M>();
		readFromStatement(stmt, factory, i -> listObjs.add(i));
		return listObjs;
	}
	
	@Override
	public <M extends MappedObjectTyped<M>> List<M> readFrom(Statement stmt, 
			MappedObjectFactory<M> factory, MappedObjectDataSource sourceData) 
					throws SQLException, MappedObjectException {
		Objects.requireNonNull(stmt, "stmt");
		Objects.requireNonNull(factory, "factory");
		if (stmt.isClosed()) {
			throw new IllegalArgumentException("stmt is closed");
		}
		Objects.requireNonNull(sourceData, "sourceData");
		List<M> listObjs = new LinkedList<M>();
		ResultSet rset = factory.executeReadQuery(stmt, sourceData);
		readManyFromResultSet(rset, factory, i -> listObjs.add(i));
		return listObjs;
	}

	@Override
	public <M extends MappedObjectTyped<M>> List<M> readFrom(Connection connect,
			MappedObjectFactory<M> factory, int concurrency)
			throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(factory, "factory");
		validateConcurrency(concurrency);
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			List<M> listObjs = new LinkedList<M>();
			readFromStatement(stmt, factory, i -> listObjs.add(i));
			return listObjs;
		} catch (SQLException exc) {
			throw exc;
		}
	}
	
	@Override
	public <M extends MappedObjectTyped<M>> void readIntoListFrom(Connection connect,
			int concurrency, NamedMappedObjectFactoryList<M> list)
					throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(list, "list");
		validateConcurrency(concurrency);
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			readFromStatement(stmt, list.factory(), i -> list.add(i));
		} catch (SQLException exc) {
			throw exc;
		}
	}
	
	@Override
	public <M extends AbstractMappedObjectTyped<M>> void readFrom(Connection connect,
			MappedObjectFactory<M> factory, int concurrency, Consumer<M> consumer)
			throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(factory, "factory");
		validateConcurrency(concurrency);
		Objects.requireNonNull(consumer, "consumer");
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			readFromStatement(stmt, factory, consumer);
		} catch (SQLException exc) {
			throw exc;
		}
	}
}
