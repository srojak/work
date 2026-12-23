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
module srojak.sql.mapobj {
	requires transitive java.sql;
	requires transitive srojak.core;
	requires transitive srojak.numerics;
	requires transitive srojak.mantle;
	requires transitive srojak.change;
	requires transitive srojak.collate;
	requires transitive srojak.debug;
	requires transitive srojak.sql;
	uses srojak.collate.CollationDefinitionService;
	uses srojak.sql.mapobj.MappedPropertyFactoryService;
	exports srojak.sql.mapobj;
	exports srojak.sql.mapobj.annots;
	exports srojak.sql.mapobj.collections;
	exports srojak.sql.mapobj.inspect;
	exports srojak.sql.mapobj.io;
	exports srojak.sql.mapobj.jdbc;
	exports srojak.sql.mapobj.parse;
	exports srojak.sql.mapobj.properties;
	exports srojak.sql.mapobj.propext;
	exports srojak.sql.mapobj.sources;
	provides srojak.core.modules.ModuleInitService
		with srojak.sql.mapobj.impl.MapObjInitServiceProvider;
	
}