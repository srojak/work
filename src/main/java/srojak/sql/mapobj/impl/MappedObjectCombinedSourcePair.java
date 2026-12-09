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
import java.util.Objects;

import srojak.sql.mapobj.MappedObjectFactory;
import srojak.sql.mapobj.MappedObjectTyped;
import srojak.sql.mapobj.sources.MappedObjectCombinedSource;
import srojak.sql.mapobj.sources.ObjectDatabaseSource;

/**
 * @author Stephen Rojak
 *
 */
public class MappedObjectCombinedSourcePair<M extends MappedObjectTyped<M>> 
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

}
