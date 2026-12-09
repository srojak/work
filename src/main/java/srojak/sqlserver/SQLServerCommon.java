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
package srojak.sqlserver;

import java.util.ServiceLoader;

import srojak.core.logic.BooleanFlag;
import srojak.core.tools.ServiceLoaderMethods;
import srojak.sql.mapobj.MappedObjectInitService;
import srojak.sqlserver.data.MappedSqlGeographyPropertyFactory;
import srojak.sqlserver.data.MappedSqlVariantPropertyFactory;

/**
 * @author Stephen
 *
 */
@Deprecated
public class SQLServerCommon {

	private static final BooleanFlag _fInitialized = new BooleanFlag(false);
	
	public static synchronized void initialize() {
		if (!_fInitialized.getState()) {
			
			
			_fInitialized.set();
		}
	}
	
	private static void loadPropertyFactories() {
		
		MappedObjectInitService service 
				= ServiceLoaderMethods.loadAndGetFirst(MappedObjectInitService.class, i -> ServiceLoader.load(i));
		
		service.initialize();
		service.addDataSourceFactory(new MappedSqlVariantPropertyFactory());
		service.addDataSourceFactory(new MappedSqlGeographyPropertyFactory());
	}
}
