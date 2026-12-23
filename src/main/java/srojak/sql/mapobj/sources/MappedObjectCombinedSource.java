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

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.function.Consumer;

import srojak.core.Single;
import srojak.sql.ConnectionFacade;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectFactory;

/**
 * @author Stephen Rojak
 *
 */
public interface MappedObjectCombinedSource<M extends MappedObject> {

	ObjectDatabaseSource getSource();
	MappedObjectFactory<M> getFactory();
	ResultSet executeQuery(Statement stmt) 
			throws SQLException;
	
	Single<M> readSingleFrom(Statement stmt)
			throws SQLException, MappedObjectException;

	void readFrom(Statement stmt, Consumer<M> consumer)
			throws SQLException, MappedObjectException;
	
	void readIntoListFrom(Statement stmt, List<M> list) 
		throws SQLException, MappedObjectException;
	
	Single<M> readSingleFrom(ConnectionFacade connect, int concurrency)
			throws SQLException, MappedObjectException;
	
    void readFrom(ConnectionFacade connect, int concurrency, Consumer<M> consumer) 
		throws SQLException, MappedObjectException;
	
    void readIntoListFrom(ConnectionFacade connect, int concurrency, List<M> list) 
		throws SQLException, MappedObjectException;
}
