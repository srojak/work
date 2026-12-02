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
package srojak.sqlserver.syscat;

import java.util.Objects;

import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.MappedObjectTyped;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.SingleTableSource;

/**
 * @author Stephen
 *
 */
@SingleTableSource(name = "objects", schema = "sys", canInsert = false,
					canUpdate = false, canDelete = false,
					restriction = "NOT type IN ( 'S' )")
public class SysObject 
		extends SysObjectCommon
		implements MappedObjectTyped<SysObject> {

	/**
	 * 
	 */
	public SysObject() {
		super();
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public SysObject(ObjectMapping mapping) 
			throws MappedObjectException {
		super(mapping);
	}

	@Override
	public boolean isEqual(SysObject obj) {
		Objects.requireNonNull(obj, "obj");
		return testEquality(obj);
	}
	
}
