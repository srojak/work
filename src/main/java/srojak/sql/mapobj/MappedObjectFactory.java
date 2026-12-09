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
package srojak.sql.mapobj;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Comparator;
import java.util.List;

import srojak.collate.Collation;
import srojak.core.collections.OrderedList;
import srojak.core.keys.ClassKey;
import srojak.core.observe.ObservedActivity;
import srojak.mantle.collections.NamedTokenMap;
import srojak.numerics.NullableComparable;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.mapobj.parse.MappedObjectParseDescriptor;
import srojak.sql.mapobj.parse.ParseOptions;
import srojak.sql.mapobj.sources.MappedObjectCombinedSource;
import srojak.sql.mapobj.sources.MappedObjectQueryDataSource;
import srojak.sql.mapobj.sources.MappedObjectSingleTableSource;
import srojak.sql.mapobj.sources.ObjectDatabaseSource;

/**
 * @author Stephen
 *
 * @param <M>
 */
public interface MappedObjectFactory<M extends MappedObjectTyped<M>> {

	ClassKey makesClass();

	/**
	 * @throws MappedObjectException 
	 * 
	 */
	void initialize() 
			throws MappedObjectException;

	ObservedActivity getFactoryActivity();

	Collation getCollationForColumn(String strColumn);

	<P extends NullableComparable<P>> 
			Comparator<P> getComparatorForColumnAs(String strColumn);
	
	ObjectMapping getMappingForObject();
	
	ObjectDatabaseSource getDatabaseSource();
	
	MappedObjectCombinedSource<M> getCombinedSource();
	
	MappedObjectCombinedSource<M> getCombinedSourceUsing(MappedObjectSingleTableSource sourceData);
	
	MappedObjectCombinedSource<M> getCombinedSourceUsing(MappedObjectQueryDataSource sourceData);

	M createInstance() throws MappedObjectException;

	M createInstanceAndPopulateFrom(ResultSet rset) 
			throws MappedObjectException, SQLException;
	
	MappedObjectParseDescriptor createParser(List<NamedNullableTextReader> listOverrides,
				ParseOptions ... options);

	M createInstanceAndPopulateFrom(MappedObjectParseDescriptor parsers,
				OrderedList<String> listTokens);
	
	M createInstanceAndPopulateFrom(MappedObjectParseDescriptor parsers,
				NamedTokenMap mapTokens);
	
	static <M extends MappedObjectTyped<M>> MappedObjectFactory<M> create(Class<M> classObj) {
		return new MappedObjectFactorySite<M>(classObj);
	}
}