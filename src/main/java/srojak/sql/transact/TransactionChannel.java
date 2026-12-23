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
package srojak.sql.transact;

import java.sql.Connection;
import java.sql.SQLException;

import srojak.core.logic.FlagsShortTest;
import srojak.mantle.OptionalName;

/**
 * @author Stephen Rojak
 *
 */
public interface TransactionChannel {

	FlagsShortTest flags();
	boolean isValid();
	boolean hasBegun();
	boolean isRollbackOnly();
	OptionalName getName();
	void throwIfNotValid(boolean bForRollback);
	void invalidate();
	Connection baseConnection();
	void ExecuteStatement(String strStatement) throws SQLException;
	
	static short FLAGS_IS_ACTIVE = 0x1;
	static short FLAGS_HAS_BEGUN = 0x2;
	static short FLAGS_CAN_ONLY_ROLL_BACK = 0x4;
}
