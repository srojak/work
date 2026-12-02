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
package srojak.sqlserver.impl;

import srojak.core.excepts.InitializationCheckedException;
import srojak.core.modules.AbstractModuleInitServiceProvider;
import srojak.core.modules.ModuleName;
import srojak.sqlserver.collate.CollationNameStore;

/**
 * @author Stephen
 *
 */
public class SqlSvrInitServiceProvider 
		extends AbstractModuleInitServiceProvider {

	/**
	 * 
	 */
	public SqlSvrInitServiceProvider() {
		super();
		setDependencies(ModuleName.module("srojak.collate"));
	}

	@Override
	protected void init() throws InitializationCheckedException {
		CollationNameStore store = new CollationNameStore();
		store.initialLoad();

	}

}
