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

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import srojak.change.ObjectCapture;
import srojak.core.events.ObjectPropertyChangeOriginator;
import srojak.core.logic.FlagsShortTest;
import srojak.sql.DataObjectException;
import srojak.sql.DatabaseAction;
import srojak.sql.DatabaseTransaction;
import srojak.sql.ValueBindingException;
import srojak.sql.mapobj.impl.MappedObjectInterior;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.pstmt.BindableColumnNames;

/**
 * @author Stephen
 *
 */
public interface MappedObject 
		extends ObjectCapture, MappedObjectInterior, ObjectPropertyChangeOriginator {

	/**
	 * Get the current state of the object flags
	 * @return A read-only accessor to the object flags.
	 */
	FlagsShortTest getMappingFlags();
	
	/**
	 * Does the object have pending modifications?
	 * @return {@code true} if the object has pending modifications.
	 */
	boolean isDirty();
	
	/**
	 * Was the object sourced from the database?
	 * @return {@code true} if the object's data property values were sourced
	 * 	from the database.
	 */
	boolean isSourcedFromDatabase();
	
	/**
	 * Should this object be deleted?
	 * @return {@code true} if the object is marked for deletion.
	 */
	boolean shouldDelete();
	
	/**
	 * Does this object have changes to the database pending for a transaction commit?
	 * @return {@code true} if this object is marked for pending commit.
	 */
	boolean hasPendingCommit();
	
	/**
	 * Mark the object to have been read from text.
	 */
	void markReadFromText();
	
	/**
	 * Mark the object for deletion.
	 */
	void markForDeletion();
	
	/**
	 * Fill the object data properties from a result set.
	 * 
	 * It is implicitly assumed that the result set is populated with columns
	 * corresponding to the columns named in the object's data source properties.
	 * 
	 * @param rset The result set to read.
	 * @throws SQLException If database operations cannot be completed.
	 * @throws MappedObjectException If the object definition is not valid.
	 */
	void fillFromResultSet(ResultSet rset)
			throws SQLException, MappedObjectException;
	
	/**
	 * Assign a value to a related property.
	 * @param strSymbolicName The symbolic name of the related property.
	 * @param objValue The value to assign.
	 */
	void assignValue(String strSymbolicName, Object objValue);
	
	/**
	 * Assign an optional value to a related property.
	 * @param strSymbolicName The symbolic name of the related property.
	 * @param optValue The optional value to assign.
	 */
	void assign(String strSymbolicName, Optional<?> optValue);
	
	/**
	 * Apply internal rules to set flags after a database call.
	 * @param action The category of database call that has just completed.
	 */
	void afterDatabaseAction(DatabaseAction action);
	
	void preInsert();
	
	void preUpdate();
	
	/**
	 * Insert the object's own scalar data into the database.
	 * This form of the call is for use where the object does not have
	 * 	an identity property.
	 * @param pstmt The prepared INSERT statement.
	 * @param bindable The bindable columns in proper order.
	 * @param optTransact Holds the open transaction, if there is one.
	 * @return The number of rows affected.
	 * @throws DataObjectException If the mapped object is not valid.
	 * @throws ValueBindingException If required bindings cannot be performed.
	 * @throws SQLException If database operations cannot be completed.
	 */
	int insertSelf(PreparedStatement pstmt, BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact)
			throws DataObjectException, ValueBindingException, SQLException;
	
	/**
	 * Insert the object's own scalar data into the database.
	 * This form of the call is for use where the object 
	 * 	has an identity property.
	 * @param pstmt The prepared INSERT statement.
	 * @param bindable The bindable columns in proper order.
	 * @param optTransact Holds the open transaction, if there is one.
	 * @param propertyIdentity The identity property.
	 * @return The number of rows affected.
	 * @throws DataObjectException If the mapped object is not valid.
	 * @throws ValueBindingException If required bindings cannot be performed.
	 * @throws SQLException If database operations cannot be completed.
	 */
	int insertSelf(PreparedStatement pstmt, BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact, 
				MappedObjectDataSourceProperty propertyIdentity)
			throws DataObjectException, ValueBindingException, SQLException;
	
	/**
	 * Updates the database with the object's own scalar data.
	 * @param pstmt The prepared UPDATE statement.
	 * @param bindable The bindable columns in proper order.
	 * @param optTransact Holds the open transaction, if there is one.
	 * @return The number of rows affected.
	 * @throws DataObjectException If the mapped object is not valid.
	 * @throws ValueBindingException If required bindings cannot be performed.
	 * @throws SQLException If database operations cannot be completed.
	 */
	int updateSelf(PreparedStatement pstmt, BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact)
			throws DataObjectException, ValueBindingException, SQLException;
	
	/**
	 * Deletes the object's data from the database.
	 * @param pstmt The prepared DELETE statement.
	 * @param bindable The bindable columns in proper order.
	 * @param optTransact Holds the open transaction, if there is one.
	 * @return The number of rows affected.
	 * @throws DataObjectException If the mapped object is not valid.
	 * @throws ValueBindingException If required bindings cannot be performed.
	 * @throws SQLException If database operations cannot be completed.
	 */
	int deleteSelf(PreparedStatement pstmt, BindableColumnNames bindable,
				Optional<DatabaseTransaction> optTransact)
			throws DataObjectException, ValueBindingException, SQLException;
}
