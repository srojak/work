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
 * Restriction:
 * This module may not depend upon srojak.afw or srojak.debug.
 */
module srojak.numerics {
	requires transitive srojak.core;
	exports srojak.numerics;
	exports srojak.numerics.compass;
	exports srojak.numerics.extmath;
	exports srojak.numerics.function;
	exports srojak.numerics.intervals;
	exports srojak.numerics.nullable;
	exports srojak.numerics.nullable.chrstcs to srojak.sql;
	exports srojak.numerics.nullable.encode;
	exports srojak.numerics.nullable.keys;
	exports srojak.numerics.nullable.text;
	exports srojak.numerics.sequence;
	exports srojak.numerics.temporal;
	exports srojak.numerics.vertices;
	exports srojak.numerics.vstore;
	exports srojak.numerics.vstore.collections;
	exports srojak.numerics.vstore.facades;
	exports srojak.numerics.vstore.primitives;
	exports srojak.numerics.weighted;
}