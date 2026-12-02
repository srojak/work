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
module srojak.core {
	exports srojak.core;
	exports srojak.core.annots;
	exports srojak.core.cancel;
	exports srojak.core.collections;
	exports srojak.core.containers;
	exports srojak.core.data;
	exports srojak.core.events;
	exports srojak.core.excepts;
	exports srojak.core.factories;
	exports srojak.core.faults;
	exports srojak.core.field;
	exports srojak.core.functional;
	exports srojak.core.impl to srojak.kernel;
	exports srojak.core.io;
	exports srojak.core.keys;
	exports srojak.core.logic;
	exports srojak.core.main;
	exports srojak.core.modules;
	exports srojak.core.mutable;
	exports srojak.core.observe;
	exports srojak.core.observe.activity;
	exports srojak.core.observe.adapters;
	exports srojak.core.observe.code;
	exports srojak.core.observe.code.values;
	exports srojak.core.observe.functional;
	exports srojak.core.observe.impl to srojak.kernel, srojak.debug;
	exports srojak.core.observe.sources;
	exports srojak.core.observe.text;
	exports srojak.core.observe.writers;
	exports srojak.core.props;
	exports srojak.core.reflect;
	exports srojak.core.reflect.lib to srojak.kernel, srojak.kernel.modules;
	exports srojak.core.result;
	exports srojak.core.safety;
	exports srojak.core.sequence;
	exports srojak.core.specialized;
	exports srojak.core.text;
	exports srojak.core.time;
	exports srojak.core.tools;
	uses srojak.core.modules.ModuleInitService;
}