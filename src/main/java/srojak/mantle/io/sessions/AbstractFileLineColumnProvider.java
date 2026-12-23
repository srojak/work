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
package srojak.mantle.io.sessions;

import java.util.Collection;
import java.util.Objects;

import srojak.core.collections.OrderedArrayList;
import srojak.core.collections.OrderedList;
import srojak.core.logic.BooleanFlagSetOnly;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractFileLineColumnProvider 
		implements FileLineColumnProvider {
	protected final BooleanFlagSetOnly _fDeclaresDone;
	private OrderedList<String> _listColumns;
	
	protected AbstractFileLineColumnProvider() {
		_fDeclaresDone = new BooleanFlagSetOnly();
		_listColumns = null;
	}
	
	protected void acceptColumns(Collection<String> columns) {
		Objects.requireNonNull(columns, "columns");
		_listColumns = new OrderedArrayList<String>(columns);
	}
	
	protected void acceptColumnList(OrderedList<String> listColumns) {
		Objects.requireNonNull(listColumns, "listColumns");
		_listColumns = listColumns;
	}
	
	@Override
	public boolean hasCompletedDataHeader() {
		return _fDeclaresDone.isSet();
	}

	@Override
	public boolean hasValidListOfColumns() {
		return _listColumns != null && !_listColumns.isEmpty();
	}

	@Override
	public OrderedList<String> columns() {
		return _listColumns;
	}

}
