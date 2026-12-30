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

import srojak.core.keys.ClassKey;
import srojak.sql.DatabaseObject;
import srojak.sql.SQLCommon;

/**
 * @author Stephen Rojak
 *
 */
public class ObjectSingleTableSourcePublicFactory
		implements MappedObjectDataSourceFactory {
	private final DatabaseObject _sourceObject;
	private final String _alias;
	private final List<String> _listRestrict;
	private int _keyColumns;

	public ObjectSingleTableSourcePublicFactory(DatabaseObject dbobj, String strAlias) {
		Objects.requireNonNull(dbobj, "dbobj");
		SQLCommon.validateIdentifier(strAlias);
		_sourceObject = dbobj;
		_alias = strAlias;
		_listRestrict = new LinkedList<String>();
		_keyColumns = 0;		
	}
	
	public ObjectSingleTableSourcePublicFactory(DatabaseObject dbobj) {
		Objects.requireNonNull(dbobj, "dbobj");
		_sourceObject = dbobj;
		_alias = "";
		_listRestrict = new LinkedList<String>();
		_keyColumns = 0;		
	}
	
	public void addRestriction(String strRestriction) {
		Objects.requireNonNull(strRestriction, "strRestriction");
		_listRestrict.add(strRestriction);
	}
	
	public void setKeyColumnCount(int nKeyColumns) {
		if (nKeyColumns < 0) {
			throw new IllegalArgumentException("nKeyColumns cannot be negative");
		}
		_keyColumns = nKeyColumns;
	}

	@Override
	public ClassKey productClass() {
		return new ClassKey(MappedObjectSingleTableSource.class);
	}

	@Override
	public <S extends MappedObjectDataSource> S create(Class<S> classFor) {
		Objects.requireNonNull(classFor, "classFor");
		MappedObjectSingleTableSource source = new MappedObjectSingleTableSource(_sourceObject, _alias, _keyColumns);
		for (String strExpr : _listRestrict) {
			source.addRestriction(strExpr);
		}
		return classFor.cast(source);
	}
}
