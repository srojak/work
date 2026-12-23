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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import srojak.core.excepts.InitializationCheckedException;
import srojak.core.logic.BooleanFlagSetOnly;

/**
 * @author Stephen
 *
 */
public abstract class AbstractModuleInitServiceProvider 
		implements ModuleInitService {
	private final BooleanFlagSetOnly _fRun;
	private List<ModuleName> _listDepends;
	
	protected AbstractModuleInitServiceProvider() {
		_fRun = new BooleanFlagSetOnly();
		_listDepends = List.of();
	}
	
	protected void setDependencies(ModuleName nameFirst, ModuleName ... names) {
		Objects.requireNonNull(nameFirst, "nameFirst");
		Objects.requireNonNull(names, "names");
		_listDepends = new ArrayList<ModuleName>(names.length + 1);
		_listDepends.add(nameFirst);
		Collections.addAll(_listDepends, names);
	}

	@Override
	public final ModuleName forModule() {
		Class<?> classService = getClass();
		return ModuleName.fromModule(classService.getModule());
	}

	@Override
	public boolean hasDependencies() {
		return !_listDepends.isEmpty();
	}

	@Override
	public List<ModuleName> dependencies() {
		return List.copyOf(_listDepends);
	}

	@Override
	public final boolean hasRun() {
		return _fRun.isSet();
	}
	
	protected abstract void init()
			throws InitializationCheckedException;

	@Override
	public final void initialize()
			throws InitializationCheckedException {
		if (!_fRun.isSet()) {
			_fRun.set();
			try {
				init();
			} catch (RuntimeException exc) {
				throw new InitializationCheckedException(getClass(), "exception during initialization", exc);
			}
		}
	}

}
