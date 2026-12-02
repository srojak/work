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

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import srojak.sql.mapobj.MappedPropertyFactoryService;
import srojak.sql.mapobj.propext.MappedObjectDataSourcePropertyFactory;
import srojak.sql.mapobj.propext.MappedRelatedObjectPropertyFactory;
import srojak.sqlserver.data.MappedSqlGeographyPropertyFactory;
import srojak.sqlserver.data.MappedSqlVariantPropertyFactory;

/**
 * @author Stephen
 *
 */
public class SqlSvrMapProptyFactorySvcProvider 
		implements MappedPropertyFactoryService {
	private final List<MappedObjectDataSourcePropertyFactory> _listDataSources;
	
	public SqlSvrMapProptyFactorySvcProvider() {
		_listDataSources = new LinkedList<MappedObjectDataSourcePropertyFactory>();
		_listDataSources.add(new MappedSqlVariantPropertyFactory());
		_listDataSources.add(new MappedSqlGeographyPropertyFactory());
	}	

	@Override
	public MappedObjectDataSourcePropertyFactory getDataSourceFactoryForClass(Class<?> classProperty) {
		Objects.requireNonNull(classProperty, "classProperty");
		for (MappedObjectDataSourcePropertyFactory factory : _listDataSources) {
			if (factory.forClass().isKeyFor(classProperty)) {
				return factory;
			}
		}
		return null;
	}

	@Override
	public MappedRelatedObjectPropertyFactory getRelatedObjectFactoryForClass(Class<?> classProperty) {
		Objects.requireNonNull(classProperty, "classProperty");
		return null;
	}

}
