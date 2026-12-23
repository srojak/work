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
package srojak.mantle.encode;

import java.io.PrintWriter;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.TreeMap;
import java.util.stream.Stream;

import srojak.core.excepts.DuplicateKeyException;
import srojak.core.tools.StringMethods;
import srojak.numerics.nullable.encode.EncodedIntAndDescription;
import srojak.numerics.nullable.encode.StringAndEncodedInt;
import srojak.numerics.nullable.encode.StringToIntEncoding;

/**
 * @author Stephen Rojak
 *
 */
public class StringToEncodedIntTable
		extends EncodingStoreCommonBase
		implements StringToIntEncoding {
	private final Map<String, EncodedIntEntry> _map;
	
	public StringToEncodedIntTable(String strName, String strSource) {
		super(strName, strSource);
		_map = new TreeMap<String, EncodedIntEntry>(String.CASE_INSENSITIVE_ORDER);
	}

	@Override
	public boolean isEmpty() {
		return _map.isEmpty();
	}

	@Override
	public int size() {
		return _map.size();
	}

	@Override
	public boolean containsEncodedValue(int value) {
		return _map.values().stream().anyMatch(e -> e.isValueEqual(value));
	}

	@Override
	public Optional<String> getDescriptionFor(String strValue) {
		EncodedIntEntry enc = _map.get(strValue);
		if (enc == null) {
			return Optional.empty();
		} else {
			return Optional.of(enc.description());
		}
	}

	@Override
	public OptionalInt encode(String strValue) {
		EncodedIntEntry enc = _map.get(strValue);
		if (enc == null) {
			return OptionalInt.empty();
		} else {
			return OptionalInt.of(enc.value());
		}
	}

	@Override
	public Optional<String> decode(int value) {
		for (String key : _map.keySet()) {
			EncodedIntEntry enc = _map.get(key);
			if (enc.isValueEqual(value)) {
				return Optional.of(key);
			}
		}
		return Optional.empty();
	}

	@Override
	public EncodedIntAndDescription getDecodingFor(String strValue) {
		return _map.get(strValue);
	}

	@Override
	public Stream<StringAndEncodedInt> stream() {
		return _map.keySet().stream().map(k -> {
			EncodedIntEntry enc = _map.get(k);
			return new StringAndEncodedIntValue(k, enc.value(), enc.description());
		});
	}

	void assign(StringAndEncodedInt encoding) {
		Objects.requireNonNull(encoding, "encoding");
		if (_map.containsKey(encoding.key())) {
			throw new DuplicateKeyException(encoding.key(), "already exists in table");
		}
		if (_map.values().stream().anyMatch(e -> e.isValueEqual(encoding.value()))) {
			throw new IllegalArgumentException("value is already defined in table");
		}
		_map.put(encoding.key(), new EncodedIntEntry(encoding.value(), encoding.description()));
	}

	@Override
	protected void writeOwnContent(PrintWriter writer) {
		_map.keySet().forEach(k -> {
			EncodedIntEntry enc = _map.get(k);
			writer.print(enc.value());
			writer.print('\t');
			if (k.contains(" ")) {
				writer.print(StringMethods.encloseInQuotes(k));
			} else {
				writer.print(k);
			}
			writer.print('\t');
			writer.println(enc.description());			
		});
	}
}
