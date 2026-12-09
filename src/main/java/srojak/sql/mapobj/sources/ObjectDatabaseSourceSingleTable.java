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
import srojak.sql.mapobj.MappedObjectPropertyMethods;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.pstmt.DeleteStatementAndColumns;
import srojak.sql.pstmt.InsertStatementAndColumns;
import srojak.sql.pstmt.UpdateStatementAndColumns;

/**
 * @author Stephen Rojak
 *
 */
public class ObjectDatabaseSourceSingleTable
		extends AbstractObjectDatabaseSource {
	private final MappedObjectSingleTableSource _srcDecl;
	private final boolean _hasFullKey;
	private final boolean _canUpdate;
	private final boolean _canDelete;
	
	/**
	 * 
	 */
	public ObjectDatabaseSourceSingleTable(ObjectMapping mapping, 
			MappedObjectSingleTableSource sourceDecl) {
		super(mapping);
		Objects.requireNonNull(sourceDecl, "sourceDecl");
		_srcDecl = sourceDecl;
		if (_srcDecl.countKeyColumns() > 0) {
			int nKeyColumns 
				= (int) streamDataSourceProperties()
					.filter(MappedObjectPropertyMethods::predicateIsKey).count();
			_hasFullKey = _srcDecl.countKeyColumns() == nKeyColumns;
		} else {
			_hasFullKey = false;
		}
		if (_srcDecl.canUpdate()) {
			// must have all key columns and at least one non-key column
			if (_hasFullKey) {
				if (streamDataSourceProperties()
						.anyMatch(MappedObjectPropertyMethods::predicateIsUpdatableNonKey)) {
					_canUpdate = true;
				} else {
					_canUpdate = false;
				}
			} else {
				_canUpdate = false;
			}
		} else {
			_canUpdate = false;
		}
		if (_srcDecl.canDelete()) {
			if (_hasFullKey) {
				_canDelete = true;
			} else {
				_canDelete = false;
			}
		} else {
			_canDelete = false;
		}
	}

	@Override
	public boolean queryRequiresPreparedStatement() {
		return false;
	}

	@Override
	protected String generateQueryStatement() {
		StringBuilder sbStatement = new StringBuilder("SELECT ");
		generateSelectColumns(sbStatement);
		sbStatement.append("\n\tFROM ");
		sbStatement.append(_srcDecl.sourceObject().fullName());
		String strAlias = _srcDecl.sourceAlias();
		if (!strAlias.isBlank()) {
			sbStatement.append(' ');
			sbStatement.append(strAlias);
		}
		if (_srcDecl.hasRestriction()) {
			sbStatement.append("\n\tWHERE ");
			sbStatement.append(_srcDecl.restriction());
		}
		return sbStatement.toString();
	}

	@Override
	public boolean canInsert() {
		return _srcDecl.canInsert();
	}

	@Override
	public boolean canUpdate() {
		return _canUpdate;
	}

	@Override
	public boolean canDelete() {
		return _canDelete;
	}

	@Override
	public InsertStatementAndColumns generateInsert() {
		if (!_srcDecl.canInsert()) {
			throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
					"INSERT is not permitted");
		}
		InsertStatementAndColumns sc = new InsertStatementAndColumns(_srcDecl.sourceObject(),
				streamDataSourceProperties()
					.filter(MappedObjectPropertyMethods::predicateIsInsertable)
					.map(MappedObjectPropertyMethods::getColumnBaseName).toList());
		sc.generateText();
		return sc;
	}

	@Override
	public UpdateStatementAndColumns generateUpdate() {
		if (!_canUpdate) {
			throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
					"UPDATE is not permitted");
		}
		UpdateStatementAndColumns sc = new UpdateStatementAndColumns(_srcDecl.sourceObject(),
				_srcDecl.sourceAlias(),
				streamDataSourceProperties()
					.filter(MappedObjectPropertyMethods::predicateIsKey)
					.map(MappedObjectPropertyMethods::getColumnBaseName).toList(),
				streamDataSourceProperties()
					.filter(MappedObjectPropertyMethods::predicateIsUpdatableNonKey)
					.map(MappedObjectPropertyMethods::getColumnBaseName).toList());
		sc.generateText();
		return sc;
	}

	@Override
	public DeleteStatementAndColumns generateDelete() {
		if (!_canDelete) {
			throw new InvalidSQLOperationException(getMappedObjectClassKey().getSimpleName(),
					"DELETE is not permitted");
		}
		DeleteStatementAndColumns sc = new DeleteStatementAndColumns(_srcDecl.sourceObject(),
				_srcDecl.sourceAlias(),
				streamDataSourceProperties()
				.filter(MappedObjectPropertyMethods::predicateIsKey)
				.map(MappedObjectPropertyMethods::getColumnBaseName).toList());
		sc.generateText();
		return sc;
	}
}
