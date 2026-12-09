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
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import srojak.core.Single;
import srojak.sql.mapobj.sources.MappedObjectCombinedSource;

/**
 * @author Stephen
 *
 */
public class MappedObjectReaderSite 
		implements MappedObjectReader {

	private <M extends MappedObjectTyped<M>> 
		void readManyFromResultSet(ResultSet rset, MappedObjectFactory<M> factory, Consumer<M> consumer) 
				throws MappedObjectException, SQLException {
		while (rset.next()) {
			M instance = factory.createInstance();
			instance.fillFromResultSet(rset);
			consumer.accept(instance);
		}
	}
	
	@Override
	public <M extends MappedObjectTyped<M>>
		Single<M> readSingleFrom(Statement stmt, MappedObjectCombinedSource<M> cfs)
			throws SQLException, MappedObjectException {
		ResultSet rset = cfs.executeQuery(stmt);
		if (!rset.next()) {
			return Single.empty();
		}
		MappedObjectFactory<M> factory = cfs.getFactory();
		M instance = factory.createInstance();
		instance.fillFromResultSet(rset);
		if (rset.next()) {
			throw new MappedObjectException(factory.makesClass(), "query returned more than one row");
		}
		return Single.of(instance);
	}

	@Override
	public <M extends MappedObjectTyped<M>> void readFrom(Statement stmt, 
			MappedObjectCombinedSource<M> cfs, Consumer<M> consumer)
				throws SQLException, MappedObjectException {
		ResultSet rset = cfs.executeQuery(stmt);
		readManyFromResultSet(rset, cfs.getFactory(), consumer);
	}

	@Override
	public <M extends MappedObjectTyped<M>> void readIntoListFrom(Statement stmt, 
			MappedObjectCombinedSource<M> cfs, List<M> list) 
				throws SQLException, MappedObjectException {
		ResultSet rset = cfs.executeQuery(stmt);
		readManyFromResultSet(rset, cfs.getFactory(), m -> list.add(m));
	}
	
	private void validateConcurrency(int concurrency) {
		// whatever the allowable values of concurrency are,
		// we know they are positive
		if (concurrency <= 0) {
			throw new IllegalArgumentException("invalid concurrency");
		}
	}

	@Override
	public <M extends MappedObjectTyped<M>> void readFrom(Connection connect, MappedObjectCombinedSource<M> cfs,
			int concurrency, Consumer<M> consumer) throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(consumer, "consumer");
		validateConcurrency(concurrency);
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			ResultSet rset = cfs.executeQuery(stmt);
			readManyFromResultSet(rset, cfs.getFactory(), consumer);
		} catch (SQLException exc) {
			throw exc;
		}
	}

	@Override
	public <M extends MappedObjectTyped<M>> void readIntoListFrom(Connection connect, MappedObjectCombinedSource<M> cfs,
			int concurrency, List<M> list) throws SQLException, MappedObjectException {
		Objects.requireNonNull(connect, "connect");
		Objects.requireNonNull(list, "list");
		validateConcurrency(concurrency);
		if (connect.isClosed()) {
			throw new IllegalArgumentException("connection is closed");
		}
		try (Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, concurrency)) {
			ResultSet rset = cfs.executeQuery(stmt);
			readManyFromResultSet(rset, cfs.getFactory(), m -> list.add(m));
		} catch (SQLException exc) {
			throw exc;
		}
	}
}
