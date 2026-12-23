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
import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import srojak.sql.ConnectionFacade;
import srojak.sql.DataObjectException;
import srojak.sql.DatabaseAction;
import srojak.sql.DatabaseTransaction;
import srojak.sql.InvalidSQLOperationException;
import srojak.sql.ValueBindingException;
import srojak.sql.collections.JdbcValueBindingList;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.MappedObjectProofing;
import srojak.sql.mapobj.MappedObjectPropertyMethods;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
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

	@Override
	public <M extends MappedObject> int applyInsert(ConnectionFacade connection, List<M> listObjects)
			throws SQLException, ValueBindingException, DataObjectException {
		Objects.requireNonNull(connection, "connection");
		Objects.requireNonNull(listObjects, "listObjects");
		List<M> listWork = listObjects.stream()
				.filter(m -> m.isDirty() && !m.isSourcedFromDatabase()).toList();
		if (listWork.isEmpty()) {
			MappedObjectProofing.recordMiscMessage(DatabaseAction.INSERT, "no qualifying rows");
			return 0;
		}
		Optional<DatabaseTransaction> optTrans = connection.currentTransaction();
		Optional<MappedObjectDataSourceProperty> optIdent = _mapping.getIdentityProperty();
		InsertStatementAndColumns sc = generateInsert();
		PreparedStatement pstmt = prepareStatementFrom(connection, sc);
		int nRows = 0;
		Iterator<M> iterator = listWork.iterator();
		if (optIdent.isEmpty()) {
			while (iterator.hasNext()) {
				M obj = iterator.next();
				nRows += obj.insertSelf(pstmt, sc, optTrans);
			}
		} else {
			MappedObjectDataSourceProperty propertyIdent = optIdent.get();
			while (iterator.hasNext()) {
				M obj = iterator.next();
				nRows += obj.insertSelf(pstmt, sc, optTrans, propertyIdent);
			}
		}
		return nRows;
	}

	@Override
	public <M extends MappedObject> int applyUpdate(ConnectionFacade connection, List<M> listObjects)
			throws SQLException, ValueBindingException, DataObjectException {
		Objects.requireNonNull(connection, "connection");
		Objects.requireNonNull(listObjects, "listObjects");
		List<M> listWork = listObjects.stream()
				.filter(m -> m.isDirty() && m.isSourcedFromDatabase()).toList();
		if (listWork.isEmpty()) {
			MappedObjectProofing.recordMiscMessage(DatabaseAction.UPDATE, "no qualifying rows");
			return 0;
		}
		Optional<DatabaseTransaction> optTrans = connection.currentTransaction();
		UpdateStatementAndColumns sc = generateUpdate();
		PreparedStatement pstmt = prepareStatementFrom(connection, sc);
		int nRows = 0;
		Iterator<M> iterator = listWork.iterator();
		while (iterator.hasNext()) {
			M obj = iterator.next();
			nRows += obj.updateSelf(pstmt, sc, optTrans);
		}
		return nRows;
	}

	@Override
	public <M extends MappedObject> int applyUpdate(ConnectionFacade connection, 
				List<M> listObjects, List<M> listUpdated) 
			throws SQLException, ValueBindingException, DataObjectException {
		// TODO Auto-generated method stub
		Objects.requireNonNull(connection, "connection");
		Objects.requireNonNull(listObjects, "listObjects");
		Objects.requireNonNull(listUpdated, "listUpdated");
		List<M> listWork = listObjects.stream()
				.filter(m -> m.isDirty() && m.isSourcedFromDatabase()).toList();
		if (listWork.isEmpty()) {
			MappedObjectProofing.recordMiscMessage(DatabaseAction.UPDATE, "no qualifying rows");
			return 0;
		}
		Optional<DatabaseTransaction> optTrans = connection.currentTransaction();
		UpdateStatementAndColumns sc = generateUpdate();
		PreparedStatement pstmt = prepareStatementFrom(connection, sc);
		int nRows = 0;
		Iterator<M> iterator = listWork.iterator();
		while (iterator.hasNext()) {
			M obj = iterator.next();
			nRows += obj.updateSelf(pstmt, sc, optTrans);
			listUpdated.add(obj);
		}
		return nRows;
	}

	@Override
	public <M extends MappedObject> int applyDelete(ConnectionFacade connection, List<M> listObjects)
			throws SQLException, ValueBindingException, DataObjectException {
		Objects.requireNonNull(connection, "connection");
		Objects.requireNonNull(listObjects, "listObjects");
		List<M> listWork = listObjects.stream()
				.filter(m -> m.shouldDelete() && m.isSourcedFromDatabase()).toList();
		if (listWork.isEmpty()) {
			MappedObjectProofing.recordMiscMessage(DatabaseAction.DELETE, "no qualifying rows");
			return 0;
		}
		Optional<DatabaseTransaction> optTrans = connection.currentTransaction();
		DeleteStatementAndColumns sc = generateDelete();
		PreparedStatement pstmt = prepareStatementFrom(connection, sc);
		int nRows = 0;
		Iterator<M> iterator = listWork.iterator();
		while (iterator.hasNext()) {
			M obj = iterator.next();
			int nDeleted = obj.deleteSelf(pstmt, sc, optTrans);
			if (optTrans.isEmpty() && nDeleted > 0) {
				listObjects.remove(obj);
			}
			nRows += nDeleted;
		}
		return nRows;
	}

	@Override
	public <M extends MappedObject> int applyDelete(ConnectionFacade connection, 
				List<M> listObjects, List<M> listDeleted) 
			throws SQLException, ValueBindingException, DataObjectException {
		Objects.requireNonNull(connection, "connection");
		Objects.requireNonNull(listObjects, "listObjects");
		Objects.requireNonNull(listDeleted, "listDeleted");
		List<M> listWork = listObjects.stream()
				.filter(m -> m.shouldDelete() && m.isSourcedFromDatabase()).toList();
		if (listWork.isEmpty()) {
			MappedObjectProofing.recordMiscMessage(DatabaseAction.DELETE, "no qualifying rows");
			return 0;
		}
		Optional<DatabaseTransaction> optTrans = connection.currentTransaction();
		DeleteStatementAndColumns sc = generateDelete();
		PreparedStatement pstmt = prepareStatementFrom(connection, sc);
		int nRows = 0;
		Iterator<M> iterator = listWork.iterator();
		while (iterator.hasNext()) {
			M obj = iterator.next();
			int nDeleted = obj.deleteSelf(pstmt, sc, optTrans);
			if (nDeleted > 0) {
				listObjects.remove(obj);
				listDeleted.add(obj);
			}
			nRows += nDeleted;
		}
		return nRows;
	}
}
