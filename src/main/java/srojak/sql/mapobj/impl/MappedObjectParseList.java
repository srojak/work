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
package srojak.sql.mapobj.impl;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

import srojak.core.keys.ClassKey;
import srojak.core.logic.BooleanFlag;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.parse.MappedObjectParseDescriptor;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;

/**
 * @author Stephen
 *
 */
public class MappedObjectParseList
		implements MappedObjectParseDescriptor {
	private final ClassKey _classMapped;
	private final List<NamedNullableTextReader> _listParse;
	private final BooleanFlag _fValidated;
	
	public MappedObjectParseList(ClassKey classMappedObject, boolean bValidated,
			Collection<NamedNullableTextReader> parsers) {
		Objects.requireNonNull(classMappedObject, "classMappedObject");
		Objects.requireNonNull(parsers, "parsers");
		_classMapped = classMappedObject;
		_listParse = new ArrayList<NamedNullableTextReader>(parsers);
		_fValidated = new BooleanFlag(bValidated);
	}

	@Override
	public ClassKey isForClass() {
		return _classMapped;
	}

	@Override
	public boolean isValidated() {
		return _fValidated.getState();
	}

	@Override
	public void validateUsing(ObjectMapping mapping) throws MappedObjectException {
		Objects.requireNonNull(mapping, "mapping");
		if (!mapping.isValid()) {
			throw new MappedObjectException(mapping.mappedObjectClass(), "mapping is invalid");
		}
		if (!_classMapped.equals(mapping.mappedObjectClass())) {
			throw new IllegalArgumentException("mapping is not for this class");
		}
		if (!_fValidated.getState()) {
			for (NamedNullableTextReader nnp : _listParse) {
				MappedObjectDataSourceProperty property = mapping.getPropertyForColumnNamed(nnp.getName());
				if (property == null) {
					throw new MappedObjectException(_classMapped, "no data source property for " + nnp.getName());
				}
			}
			_fValidated.set();
		}
	}

	@Override
	public Stream<NamedNullableTextReader> stream() {
		return _listParse.stream();
	}

	@Override
	public void prepareAll(Locale lcl, Charset charset) {
		if (!_fValidated.getState()) {
			throw new IllegalStateException("parser is not validated");
		}
		_listParse.forEach(p -> p.prepare(lcl, charset));
	}

	@Override
	public void resetAll() {
		_listParse.forEach(p -> p.reset());
	}

	@Override
	public NamedNullableTextReader getReaderFor(String strName) {
		Optional<NamedNullableTextReader> opt
			= _listParse.stream().filter(r -> r.isNameEqual(strName)).findFirst();
		return opt.orElse(null);
	}

}
