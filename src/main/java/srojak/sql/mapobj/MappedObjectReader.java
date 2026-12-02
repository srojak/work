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
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.function.Consumer;

import srojak.core.Single;
import srojak.sql.mapobj.collections.NamedMappedObjectFactoryList;

/**
 * @author Stephen
 *
 */
public interface MappedObjectReader {
	
	<M extends MappedObjectTyped<M>> 
		Single<M> readSingleFrom(Statement stmt, MappedObjectFactory<M> factory)
				throws SQLException, MappedObjectException;

	<M extends MappedObjectTyped<M>> 
		List<M> readFrom(Statement stmt, MappedObjectFactory<M> factory)
			throws SQLException, MappedObjectException;

	<M extends MappedObjectTyped<M>> 
		List<M> readFrom(Statement stmt, MappedObjectFactory<M> factory, 
				MappedObjectDataSource sourceData)
			throws SQLException, MappedObjectException;

	<M extends MappedObjectTyped<M>> 
		List<M> readFrom(Connection connect, MappedObjectFactory<M> factory, 
				int concurrency) 
			throws SQLException, MappedObjectException;

	<M extends MappedObjectTyped<M>> 
		void readIntoListFrom(Connection connect, int concurrency,
				NamedMappedObjectFactoryList<M> list) 
			throws SQLException, MappedObjectException;

	<M extends AbstractMappedObjectTyped<M>> 
		void readFrom(Connection connect, MappedObjectFactory<M> factory,
				int concurrency, Consumer<M> consumer) 
			throws SQLException, MappedObjectException;

}