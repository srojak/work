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
import java.util.TreeMap;
import java.util.stream.Stream;

import srojak.core.excepts.DuplicateKeyException;
import srojak.core.tools.StringMethods;
import srojak.numerics.nullable.encode.EncodedText;
import srojak.numerics.nullable.encode.TextEncoding;

/**
 * @author Stephen Rojak
 *
 */
public class EncodedTextTable 
		extends EncodingStoreCommonBase 
		implements TextEncoding {
	private final Map<String, String> _map;

	/**
	 * @param strName
	 * @param strSource
	 */
	public EncodedTextTable(String strName, String strSource) {
		super(strName, strSource);
		_map = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
		// TODO: how to identify unicode text?
	}

	@Override
	public boolean isUnicode() {
		return _flags.test(FLAGS_IS_UNICODE);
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
	public boolean containsEncodedValue(String value) {
		return _map.containsKey(value);
	}

	@Override
	public Optional<String> getDescriptionFor(String strValue) {
		return Optional.ofNullable(_map.get(strValue));
	}

	@Override
	public Stream<EncodedText> stream() {
		return _map.keySet().stream().map(k -> {
			return new EncodedTextValue(k, _map.get(k));
		});
	}

	void assign(EncodedText encoding) {
		Objects.requireNonNull(encoding, "encoding");
		if (_map.containsKey(encoding.text())) {
			throw new DuplicateKeyException(encoding.text(), "already exists in table");
		}
		_map.put(encoding.text(), encoding.description());
	}

	@Override
	protected void writeOwnContent(PrintWriter writer) {
		_map.keySet().forEach(k -> {
			String strDescr = _map.get(k);
			if (k.contains(" ")) {
				writer.print(StringMethods.encloseInQuotes(k));
			} else {
				writer.print(k);
			}
			writer.print('\t');
			writer.println(strDescr);			
		});
	}
}
