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

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import srojak.change.ObjectSnapshot;
import srojak.change.UndoAction;

/**
 * @author Stephen Rojak
 *
 */
public class TransactSaveContext {
	private final int _level;
	private final List<ObjectSnapshot> _listSnapshots;
	private final List<UndoAction> _listUndo;
	
	public TransactSaveContext(int nLevel) {
		_level = nLevel;
		_listSnapshots = new LinkedList<ObjectSnapshot>();
		_listUndo = new LinkedList<UndoAction>();
	}
	
	public int level() {
		return _level;
	}
	
	public void enterSnapshot(ObjectSnapshot snapshot) {
		Objects.requireNonNull(snapshot, "snapshot");
		for (ObjectSnapshot snap : _listSnapshots) {
			if (snap.isSourceObjectEqual(snapshot.sourceObject())) {
				// the existing snapshot is older; keep that one
				return;
			}
		}
		_listSnapshots.add(snapshot);
	}
	
	public void enterUndo(UndoAction undo) {
		Objects.requireNonNull(undo, "undo");
		_listUndo.add(undo);
	}
	
	public List<ObjectSnapshot> listSnapshots() {
		return _listSnapshots;
	}

	public List<UndoAction> listUndo() {
		return _listUndo;
	}
}
