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

import srojak.core.NameToken;

/**
 * @author Stephen Rojak
 *
 */
public abstract class SetOnceNamedBase
		extends SetOnceBase {
	protected final NameToken _name;

	/**
	 * 
	 */
	public SetOnceNamedBase(NameToken token) {
		super();
		Objects.requireNonNull(token, "token");
		_name = token;
		useActionWhenNotSet(() -> whenNotSet());
	}
	
	public SetOnceNamedBase(String strName) {
		_name = NameToken.factory(strName);
		useActionWhenNotSet(() -> whenNotSet());
	}

	private void whenNotSet() {
		throw new IllegalStateException("value of " + _name.getName() + " has never been set"); 
	}

	@Override
	public void faultIfAlreadySet() {
		if (_flag.get()) {
			throw new IllegalStateException("value of " + _name.getName() + " has already been set");
		}
	}
}
