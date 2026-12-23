import srojak.collate.names.CollationLongNameLookupService;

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
/**
 * @author Stephen
 *
 */
module srojak.sqlserver {
	requires transitive java.sql;
	requires transitive srojak.core;
	requires transitive srojak.numerics;
	requires transitive srojak.mantle;
	requires transitive srojak.change;
	requires transitive srojak.sql;
	requires transitive srojak.sql.mapobj;
	requires transitive com.microsoft.sqlserver.jdbc;
	exports srojak.sqlserver;
	exports srojak.sqlserver.collate;
	exports srojak.sqlserver.connect;
	exports srojak.sqlserver.data;
	exports srojak.sqlserver.syscat;
	opens srojak.sqlserver.syscat to srojak.sql.mapobj;
	provides srojak.core.modules.ModuleInitService
		with srojak.sqlserver.impl.SqlSvrInitServiceProvider;
	provides srojak.sql.mapobj.MappedPropertyFactoryService
		with srojak.sqlserver.impl.SqlSvrMapProptyFactorySvcProvider;
	provides srojak.collate.names.CollationLongNameLookupService
		with srojak.sqlserver.collate.SqlSvrCollationLookupServiceProvider;
}