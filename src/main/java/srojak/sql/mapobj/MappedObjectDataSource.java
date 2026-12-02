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

import java.util.stream.Stream;

import srojak.core.logic.FlagsIntTest;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;

/**
 * @author Stephen
 *
 */
public interface MappedObjectDataSource {

	FlagsIntTest flags();
	boolean isSingleTable();
	boolean canInsert();
	boolean canUpdate();
	boolean canDelete();
	boolean isValid(); 
	void markValid();
	String[] columnNames(ObjectMapping mapping);
	// This is also transitional
	String queryColumns(ObjectMapping mapping);
	String stmtInsert(ObjectMapping mapping);
	String stmtRead(ObjectMapping mapping);
	String stmtUpdate(ObjectMapping mapping);
	String stmtDelete(ObjectMapping mapping);
	
	static final int FLAGS_VALID = 0x1;
	static final int FLAGS_CAN_INSERT = 0x2;
	static final int FLAGS_CAN_UPDATE = 0x4;
	static final int FLAGS_CAN_DELETE = 0x8;
	static final int FLAGS_SINGLE = 0x10;
}
