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
package srojak.sql.mapobj.properties;

import srojak.core.keys.InterfaceKey;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.mapobj.MappedObject;

/**
 * @author Stephen
 *
 */
public interface MappedObjectProperty {

	InterfaceKey fieldType();
	String fieldName();
	boolean fieldNameEquals(String strName);
	String publicName();
	boolean publicNameEquals(String strName);
	boolean isDataSource();
	boolean isKeyComponent();
	boolean canCreateTextReader();
	NamedNullableTextReader createNamedTextReader();
	// these remap reflection exceptions to InvalidMappedObjectException
	Object getFieldValue(MappedObject instance);
	void setFieldValue(MappedObject instance, Object objValue, boolean bRaisePropertyChange);
	void setFieldToDefault(MappedObject instance);
}
