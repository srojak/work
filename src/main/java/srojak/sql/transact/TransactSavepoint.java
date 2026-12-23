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

import java.sql.Savepoint;
import java.util.Objects;

import srojak.core.containers.AbstractNameKeyedIgnCase;

/**
 * @author Stephen Rojak
 *
 */
public final class TransactSavepoint
		extends AbstractNameKeyedIgnCase {
	private final int _level;
	private Savepoint _savept;

	/**
	 * @param strName
	 */
	public TransactSavepoint(String strName, int nLevel) {
		super(strName);
		_level = nLevel;
		_savept = null;
	}
	
	public int level() {
		return _level;
	}
	
	public void assignSavepoint(Savepoint savepoint) {
		Objects.requireNonNull(savepoint, "savepoint");
		_savept = savepoint;
	}
	
	public Savepoint getSavepoint() {
		return _savept;
	}

	@Override
	public String toString() {
		return "savept[" + String.valueOf(_level) + ", " + _name + "]";
	}
}
