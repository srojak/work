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
package srojak.core.impl;

import java.util.LinkedList;
import java.util.Objects;

import srojak.core.modules.ModuleName;

/**
 * @author Stephen
 *
 */
public class ModuleInitRecord {
	private final LinkedList<ModuleName> _listDone;
	
	public ModuleInitRecord() {
		_listDone = new LinkedList<ModuleName>();
	}
	
	public boolean findInDoneList(ModuleName nameModule) {
		return _listDone.stream().anyMatch(m -> m.equals(nameModule));
	}
	
	public void completed(ModuleName nameModule) {
		Objects.requireNonNull(nameModule, "nameModule");
		_listDone.add(nameModule);
	}
}
