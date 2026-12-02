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
package srojak.core.modules;

import java.util.Objects;

import srojak.core.keys.AbstractNameEqKey;

/**
 * @author Stephen
 *
 */
public final class ModuleNameKey 
		extends AbstractNameEqKey 
		implements ModuleName {

	/**
	 * 
	 */
	private static final long serialClassUID = -6668074457978347115L;
	private static final String nameRoot = ModuleName.class.getSimpleName();

	/**
	 * @param strName
	 */
	ModuleNameKey(String strName) {
		super(strName);
	}

	@Override
	protected long getRootId() {
		return serialClassUID;
	}

	@Override
	protected String getRootName() {
		return nameRoot;
	}

	@Override
	public int compareTo(ModuleName o) {
		return commonComparer(o);
	}
	
	static String getNameFor(Module module) {
		Objects.requireNonNull(module, "module");
		if (module.isNamed()) {
			return module.getName();
		} else {
			int key = System.identityHashCode(module);
			return "#" + Integer.toHexString(key);
		}
	}
}
