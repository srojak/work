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
package srojak.sql;

import java.sql.SQLException;

import srojak.change.ObjectCapture;
import srojak.change.UndoAction;
import srojak.core.events.LifeCycleEventOriginating;
import srojak.core.observe.HasReplaceableObservationCollector;
import srojak.mantle.OptionalName;

/**
 * @author Stephen Rojak
 *
 */
public interface DatabaseTransaction
		extends AutoCloseable, LifeCycleEventOriginating, HasReplaceableObservationCollector {

	boolean isValid();
	boolean isRollingBack();
	OptionalName getName();
	void beginSelf() throws SQLException;
	void commit() throws SQLException;
	void rollback() throws SQLException;
	void save(String strName) throws SQLException;
	void rollbackTo(String strName) throws SQLException;
	void takeSnapshot(ObjectCapture obj);
	void enterUndoOperation(UndoAction undo);
}
