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

import srojak.collate.Collation;
import srojak.core.keys.ClassKey;
import srojak.core.observe.ObservedActivity;
import srojak.numerics.NullableComparable;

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

	<P extends NullableComparable<P>> Comparator<P> getComparatorForColumnAs(String strColumn);

	ResultSet executeReadQuery(Statement stmt) 
			throws SQLException;

	ResultSet executeReadQuery(Statement stmt, MappedObjectDataSource sourceData) 
			throws SQLException;

	M createInstance() throws MappedObjectException;

	M createInstanceAndPopulateFrom(ResultSet rset) 
			throws MappedObjectException, SQLException;

}