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
package srojak.sql.impl;

import java.sql.DatabaseMetaData;
import java.sql.SQLException;

import srojak.sql.InvalidSQLIdentifierException;
import srojak.sql.SQLCommon;
import srojak.sql.transact.TransactionCapabilities;

/**
 * @author Stephen Rojak
 *
 */
public class TransactCapsFromMetaData
		implements TransactionCapabilities {
	private final boolean _hasTran;
	private final boolean _hasSave;
	private final int _maxSaveChars;
	
	public TransactCapsFromMetaData(DatabaseMetaData metadata) throws SQLException {
		_hasTran = metadata.supportsTransactions();
		_hasSave = metadata.supportsSavepoints();
		int nChars = metadata.getMaxTableNameLength();
		_maxSaveChars = nChars > 0 ? nChars : -1;
	}

	@Override
	public boolean hasTransactions() {
		return _hasTran;
	}

	@Override
	public boolean hasSavepoints() {
		return _hasSave;
	}

	@Override
	public void validateSavepointName(String strName) {
		if (!SQLCommon.isValidIdentifier(strName)) {
			throw new InvalidSQLIdentifierException(strName, "contains invalid characters");
		}
		if (_maxSaveChars > 0) {
			if (strName.length() > _maxSaveChars) {
				throw new InvalidSQLIdentifierException(strName, "exceeds length limit");
			}
		}
		if (SQLCommon.isWordReserved(strName)) {
			throw new InvalidSQLIdentifierException(strName, "is a reserved word");
		}
	}
}
