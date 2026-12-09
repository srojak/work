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
package srojak.sql.elements;

import java.util.Objects;

import srojak.sql.InvalidSQLIdentifierException;
import srojak.sql.SQLCommon;
import srojak.sql.names.SQLNamePart;

/**
 * @author Stephen
 *
 */
public final class SourceColumnName 
		implements FullyQualifiedColumnName {
	private final SQLNamePart _baseName;
	private final String _sourceAlias;
	
	/**
	 * 
	 */
	public SourceColumnName(SQLNamePart nameBase, String strSourceAlias) {
		Objects.requireNonNull(nameBase, "nameBase");
		Objects.requireNonNull(strSourceAlias, "strSourceAlias");
		if (strSourceAlias.isBlank()) {
			throw new IllegalArgumentException("strSourceAlias is blank");
		}
		if (!SQLCommon.isValidIdentifier(strSourceAlias)) {
			throw new InvalidSQLIdentifierException(strSourceAlias, "is not a valid identifier");
		}
		if (SQLCommon.isWordReserved(strSourceAlias)) {
			throw new InvalidSQLIdentifierException(strSourceAlias, "is a reserved word");
		}
		_baseName = nameBase;
		_sourceAlias = strSourceAlias;
	}
	
	public SourceColumnName(SQLNamePart nameBase) {
		Objects.requireNonNull(nameBase, "nameBase");
		_baseName = nameBase;
		_sourceAlias = "";
	}

	@Override
	public String fullName() {
		if (_sourceAlias.length() == 0) {
			return _baseName.toString();
		} else {
			return _sourceAlias + "." + _baseName.toString();
		}
	}

	@Override
	public SQLNamePart baseName() {
		return _baseName;
	}

	@Override
	public boolean requiresAlias() {
		return false;
	}

}
