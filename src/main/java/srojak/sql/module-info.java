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
module srojak.sql {
	requires transitive java.xml;
	requires transitive java.sql;
	requires transitive srojak.core;
	requires transitive srojak.numerics;
	requires transitive srojak.mantle;
	requires transitive srojak.change;
	requires transitive srojak.collate;
	requires transitive srojak.debug;
	exports srojak.sql;
	exports srojak.sql.collections;
	exports srojak.sql.connect;
	exports srojak.sql.convert;
	exports srojak.sql.elements;
	exports srojak.sql.meta;
	exports srojak.sql.names;
	exports srojak.sql.pstmt;
	exports srojak.sql.query;
	exports srojak.sql.transact;
	exports srojak.sql.valbind;
	provides srojak.core.modules.ModuleInitService
		with srojak.sql.impl.SqlInitServiceProvider;
}