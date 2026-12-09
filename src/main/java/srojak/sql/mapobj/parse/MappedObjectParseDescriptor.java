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
package srojak.sql.mapobj.parse;

import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Stream;

import srojak.core.keys.ClassKey;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.impl.MappedObjectParseList;

/**
 * @author Stephen
 *
 */
public interface MappedObjectParseDescriptor {

	ClassKey isForClass();
	boolean isValidated();
	void validateUsing(ObjectMapping mapping)
			throws MappedObjectException; 
	Stream<NamedNullableTextReader> stream();
	void prepareAll(Locale lcl, Charset charset);
	void resetAll();
	NamedNullableTextReader getReaderFor(String strName);
	
	static MappedObjectParseDescriptor createUnvalidated(Class<?> classMappedObject,
			Collection<NamedNullableTextReader> parsers) {
		Objects.requireNonNull(classMappedObject, "classMappedObject");
		return new MappedObjectParseList(new ClassKey(classMappedObject), false, parsers);
	}
}
