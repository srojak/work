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

import java.util.Objects;

import srojak.sql.elements.SelectColumn;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.names.SQLNamePart;

/**
 * @author Stephen Rojak
 *
 */
public class MappedObjectPropertyMethods {

	public static boolean predicateIsInsertable(MappedObjectDataSourceProperty property) {
		Objects.requireNonNull(property, "property");
		return !property.isIdentity() && !property.isReadOnly() && !property.doNotInsert();
	}

	public static boolean predicateIsKey(MappedObjectDataSourceProperty property) {
		Objects.requireNonNull(property, "property");
		return property.isKeyComponent();
	}
	
	public static boolean predicateIsUpdatableNonKey(MappedObjectDataSourceProperty property) {
		Objects.requireNonNull(property, "property");
		return !property.isKeyComponent() && !property.isReadOnly();
	}
	
	public static SQLNamePart getColumnBaseName(MappedObjectDataSourceProperty property) {
		Objects.requireNonNull(property, "property");
		SelectColumn column = property.getSelectColumn();
		return column.getQueryColumn().baseName();
	}
}
