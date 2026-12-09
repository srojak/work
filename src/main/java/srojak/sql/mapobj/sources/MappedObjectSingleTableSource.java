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

import srojak.sql.DatabaseObject;
import srojak.sql.InvalidSQLIdentifierException;
import srojak.sql.SQLCommon;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.SingleTableSource;
import srojak.sql.mapobj.annots.SourceDataModification;
import srojak.sql.names.DatabaseObjectSimpleName;
import srojak.sql.names.SchemaObjectName;

/**
 * @author Stephen
 *
 */
public class MappedObjectSingleTableSource 
		extends AbstractMappedObjectDataSource {
	private final DatabaseObject _sourceObject;
	private String _alias;
	private final String _restrict;
	private int _keyColumns;
	
	public MappedObjectSingleTableSource(SingleTableSource annotSource) {
		super();
		Objects.requireNonNull(annotSource, "annotSource");
		if (annotSource.schema().isBlank()) {
			_sourceObject = new DatabaseObjectSimpleName(annotSource.name());
		} else {
			_sourceObject = new SchemaObjectName(annotSource.schema(),
					annotSource.name());
		}
		_alias = "";
		_restrict = annotSource.restriction();
		_keyColumns = 0;
	}
	
	public MappedObjectSingleTableSource(DatabaseObject dbobj) {
		super();
		Objects.requireNonNull(dbobj, "dbobj");
		_sourceObject = dbobj;
		_alias = "";
		_restrict = "";
		_keyColumns = 0;
	}
	
	public MappedObjectSingleTableSource(DatabaseObject dbobj, String strRestriction) {
		super();
		Objects.requireNonNull(dbobj, "dbobj");
		Objects.requireNonNull(strRestriction, "strRestriction");
		_sourceObject = dbobj;
		_alias = "";
		_restrict = strRestriction;
		_keyColumns = 0;
	}
	
	public DatabaseObject sourceObject() {
		return _sourceObject;
	}
	
	public String sourceAlias() {
		return _alias;
	}
	
	public boolean hasRestriction() {
		return !_restrict.isEmpty();
	}
	
	public String restriction() {
		return _restrict;
	}

	@Override
	public int countKeyColumns() {
		return _keyColumns;
	}

	@Override
	public void applySourceModification(SourceDataModification annotModif) {
		Objects.requireNonNull(annotModif, "annotModif");
		super.applySourceModification(annotModif);
		_alias = annotModif.sourceAlias();
		if (!SQLCommon.isValidIdentifier(_alias)) {
			throw new InvalidSQLIdentifierException(_alias, "is not a valid identifier");
		}
		if (SQLCommon.isWordReserved(_alias)) {
			throw new InvalidSQLIdentifierException(_alias, "is a reserved word");
		}
		_keyColumns = annotModif.keyColumns();
		if (annotModif.canInsert()) {
			_flags.set(FLAGS_CAN_INSERT);
		}
		if (_keyColumns > 0) {
			if (annotModif.canUpdate()) {
				_flags.set(FLAGS_CAN_UPDATE);
			}
			if (annotModif.canDelete()) {
				_flags.set(FLAGS_CAN_DELETE);
			}
		}
	}

	@Override
	public String stmtRead(ObjectMapping mapping) {
		validateMapping(mapping);
		StringBuilder sbQuery = new StringBuilder("SELECT ");
		sbQuery.append(queryColumns(mapping));
		sbQuery.append("\n\tFROM ");
		sbQuery.append(_sourceObject.fullName());
		if (!_restrict.isBlank()) {
			sbQuery.append("\n\tWHERE ");
			sbQuery.append(_restrict);
		}
		return sbQuery.toString();
	}

}
