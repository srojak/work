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
package srojak.core.logic;

import srojak.core.excepts.InvalidOperationException;

/**
 * @author Stephen Rojak
 *
 */
public final class BooleanFlagSetOnly
		extends BooleanFlag {
	
	private static final String FLAG_NAME = "flagSetOnly";

	/**
	 * @param stateInitial
	 */
	public BooleanFlagSetOnly() {
		super(false);
	}

	@Override
	public void clear() {
		throw new InvalidOperationException(FLAG_NAME, "not a valid operation");
	}

	@Override
	public boolean setState(boolean bState) {
		if (!bState) {
			throw new InvalidOperationException(FLAG_NAME, "not a valid operation");
		}
		return super.setState(bState);
	}

	@Override
	public boolean setConditional(boolean expectedValue, boolean newValue) {
		if (!newValue) {
			throw new InvalidOperationException(FLAG_NAME, "not a valid operation");
		}
		return super.setConditional(expectedValue, newValue);
	}
}
