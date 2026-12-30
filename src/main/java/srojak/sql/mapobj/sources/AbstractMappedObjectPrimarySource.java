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

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import srojak.sql.DatabaseObject;
import srojak.sql.SQLCommon;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.SourceDataModification;
import srojak.sql.query.QueryBuildSession;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractMappedObjectPrimarySource
		extends AbstractMappedObjectDataSource
		implements MappedObjectQueryBuildingSource {
	protected final DatabaseObject _sourceObject;
	protected final List<String> _listRestrict;
	private String _alias;
	private int _keyColumns;

	/**
	 * 
	 */
	protected AbstractMappedObjectPrimarySource(DatabaseObject dbobj, 
			String strAlias, int nKeyColumns) {
		super();
		Objects.requireNonNull(dbobj, "dbobj");
		Objects.requireNonNull(strAlias, "strAlias");
		_sourceObject = dbobj;
		_listRestrict = new LinkedList<String>();
		_alias = strAlias;
		_keyColumns = nKeyColumns;
	}
	
	public DatabaseObject sourceObject() {
		return _sourceObject;
	}
	
	public String sourceAlias() {
		return _alias;
	}

	@Override
	public int countKeyColumns() {
		return _keyColumns;
	}
	
	public boolean hasRestriction() {
		return !_listRestrict.isEmpty();
	}
	
	public void addRestriction(String strExpr) {
		Objects.requireNonNull(strExpr, "strExpr");
		if (strExpr.isBlank()) {
			throw new IllegalArgumentException("strExpr is blank");
		}
		_listRestrict.add(strExpr);
	}
	
	@Override
	public boolean isQueryBuilding() {
		return true;
	}

	@Override
	public void applySourceModification(SourceDataModification annotModif) {
		Objects.requireNonNull(annotModif, "annotModif");
		super.applySourceModification(annotModif);
		_alias = annotModif.sourceAlias();
		if (!_alias.isBlank()) {
			SQLCommon.validateIdentifier(_alias);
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
	
	protected abstract void prepare(QueryBuildSession session);

	@Override
	public QueryBuildSession createQuerySession(ObjectMapping mapping) {
		validateMapping(mapping);
		QueryBuildSession session = new QueryBuildSession(_sourceObject, _alias);
		session.addSelectColumns(mapping.propertiesForDataSources().map(p -> p.getSelectColumn()));
		if (!_listRestrict.isEmpty()) {
			for (String strExpr : _listRestrict) {
				session.addWhereExpr(strExpr);
			}
		}
		prepare(session);
		return session;
	}
}
