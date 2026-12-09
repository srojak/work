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
package srojak.sql.mapobj;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import srojak.core.logic.FlagsShortTest;
import srojak.sql.BindableDataObject;
import srojak.sql.DatabaseAction;

/**
 * @author Stephen
 *
 */
public interface MappedObject 
		extends BindableDataObject {

	FlagsShortTest getMappingFlags();
	boolean isDirty();
	boolean isSourcedFromDatabase();
	boolean shouldDelete();
	void markReadFromText();
	void markForDeletion();
	void fillFromResultSet(ResultSet rset) throws SQLException, MappedObjectException;
	void assignValue(String strSymbolicName, Object objValue);
	void assign(String strSymbolicName, Optional<?> optValue);
	void afterDatabaseAction(DatabaseAction action);
}
