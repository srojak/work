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
package srojak.core.field;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author Stephen
 *
 */
public abstract class SetOnceBase 
		implements SetOnceConditions {
	protected final AtomicBoolean _flag;
	private Runnable _doWhenNotSet;
	
	private static void defaultWhenNotSet() {
		throw new IllegalStateException("value has never been set"); 
	}
	
	public SetOnceBase() {
		_flag = new AtomicBoolean(false);
		_doWhenNotSet = SetOnceBase::defaultWhenNotSet;
	}
	
	public void useActionWhenNotSet(Runnable action) {
		Objects.requireNonNull(action, "action");
		_doWhenNotSet = action;
	}

	@Override
	public boolean isEmpty() {
		return !_flag.get();
	}
	
	public void faultIfAlreadySet() {
		if (_flag.get()) {
			throw new IllegalStateException("value has already been set");
		}
	}
	
	protected void gettingValue() {
		if (!_flag.get()) {
			_doWhenNotSet.run();
		}
	}

	protected void settingValue() {
		faultIfAlreadySet();
		_flag.set(true);
	}
}
