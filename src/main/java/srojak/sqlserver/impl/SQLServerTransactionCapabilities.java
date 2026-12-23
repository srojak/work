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
package srojak.sqlserver.impl;

import srojak.sql.InvalidSQLIdentifierException;
import srojak.sql.SQLCommon;
import srojak.sql.transact.TransactionCapabilities;

/**
 * @author Stephen Rojak
 *
 */
public class SQLServerTransactionCapabilities
		implements TransactionCapabilities {
	
	private final int SZ_MAX_SAVEPOINT = 32;

	@Override
	public boolean hasTransactions() {
		return true;
	}

	@Override
	public boolean hasSavepoints() {
		return true;
	}

	@Override
	public void validateSavepointName(String strName) {
		if (!SQLCommon.isValidIdentifier(strName)) {
			throw new InvalidSQLIdentifierException(strName, "contains invalid characters");
		}
		if (strName.length() > SZ_MAX_SAVEPOINT) {
			throw new InvalidSQLIdentifierException(strName, "exceeds length limit");
		}
		if (SQLCommon.isWordReserved(strName)) {
			throw new InvalidSQLIdentifierException(strName, "is a reserved word");
		}
	}

}
