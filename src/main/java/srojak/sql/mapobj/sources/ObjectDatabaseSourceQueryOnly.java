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

import java.util.Objects;

import srojak.sql.InvalidSQLOperationException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.pstmt.DeleteStatementAndColumns;
import srojak.sql.pstmt.InsertStatementAndColumns;
import srojak.sql.pstmt.UpdateStatementAndColumns;

/**
 * @author Stephen Rojak
 *
 * The select columns of the query must match, by name,
 * the columns of the mapped object the query fills.
 * This class does not parse SQL queries.
 */
public class ObjectDatabaseSourceQueryOnly
		extends AbstractObjectDatabaseSource {
	private final MappedObjectQueryDataSource _srcDecl;

	/**
	 * @param mapping
	 */
	public ObjectDatabaseSourceQueryOnly(ObjectMapping mapping,
			MappedObjectQueryDataSource sourceDecl) {
		super(mapping);
		Objects.requireNonNull(sourceDecl, "sourceDecl");
		_srcDecl = sourceDecl;
	}

	@Override
	public boolean queryRequiresPreparedStatement() {
		return false;
	}

	@Override
	public boolean canInsert() {
		return false;
	}

	@Override
	public boolean canUpdate() {
		return false;
	}

	@Override
	public boolean canDelete() {
		return false;
	}

	@Override
	protected String generateQueryText(ObjectMapping mapping) {
		return _srcDecl.getQuery();
	}

	@Override
	public InsertStatementAndColumns generateInsert() {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"INSERT is not permitted");
	}

	@Override
	public UpdateStatementAndColumns generateUpdate() {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"UPDATE is not permitted");
	}

	@Override
	public DeleteStatementAndColumns generateDelete() {
		throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
				"DELETE is not permitted");
	}

}
