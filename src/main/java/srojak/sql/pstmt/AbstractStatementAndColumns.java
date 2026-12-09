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
package srojak.sql.pstmt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import srojak.sql.DatabaseObject;
import srojak.sql.InvalidSQLIdentifierException;
import srojak.sql.SQLCommon;
import srojak.sql.names.SQLNamePart;

/**
 * @author Stephen
 *
 */
public abstract class AbstractStatementAndColumns 
		implements StatementWithColumnNames {
	private final DatabaseObject _objdb;
	private String _textStatement;

	/**
	 * 
	 */
	public AbstractStatementAndColumns(DatabaseObject objdb) {
		Objects.requireNonNull(objdb, "objdb");
		_objdb = objdb;
		_textStatement = null;
	}
	
	protected void validateObjectAlias(String strAlias) {
		if (strAlias.isBlank()) {
			throw new IllegalArgumentException("strAlias is blank");
		}
		if (!SQLCommon.isValidIdentifier(strAlias)) {
			throw new InvalidSQLIdentifierException(strAlias, "is not a valid identifier");
		}
		if (SQLCommon.isWordReserved(strAlias)) {
			throw new InvalidSQLIdentifierException(strAlias, "is a reserved word");
		}
	}
	
	@Override
	public DatabaseObject getDBObject() {
		return _objdb;
	}

	protected void setStatementText(String strText) {
		if (_textStatement != null) {
			throw new IllegalStateException("statement has already been generated");
		}
		_textStatement = strText;
	}

	@Override
	public String text() {
		if (_textStatement == null) {
			throw new IllegalStateException("statement has not been generated");
		}
		return _textStatement;
	}
}
