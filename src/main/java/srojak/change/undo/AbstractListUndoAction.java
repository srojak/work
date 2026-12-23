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
package srojak.change.undo;

import java.util.List;
import java.util.Objects;

import srojak.change.UndoAction;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractListUndoAction
		implements UndoAction {
	protected final List<?> _list;
	protected final Object _item;
	
	protected AbstractListUndoAction(List<?> list, Object item) {
		Objects.requireNonNull(list, "list");
		Objects.requireNonNull(item, "item");
		_list = list;
		_item = item;
	}

}
