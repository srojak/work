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
package srojak.numerics.nullable.encode;

import java.util.Optional;
import java.util.OptionalInt;

import srojak.core.excepts.TokenParseException;
import srojak.core.field.Lazy;

/**
 * @author Stephen Rojak
 *
 */
public final class NullableStringEncdIntValue
		extends NullableEncdIntValueCommon
		implements NullableStringEncdInt {
	private Lazy<String> _decoded;
	
	static StringToIntEncoding getEncodingStoreFromCatalog(String strName) {
		EncodingsCatalog catalog = new EncodingsCatalog();
		return catalog.getEncodingStoreAs(StringToIntEncoding.class, strName);
	}

	/**
	 * @param encodings
	 * @param valueCoded
	 */
	NullableStringEncdIntValue(StringToIntEncoding encodings, int valueCoded) {
		super(encodings, valueCoded);
		_decoded = new Lazy<String>(() -> decodeValue());
	}

	/**
	 * @param encodings
	 */
	NullableStringEncdIntValue(StringToIntEncoding encodings) {
		super(encodings);
		_decoded = new Lazy<String>(() -> STR_NULL);
	}
	
	private String decodeValue() {
		StringToIntEncoding table = getEncodingStoreAs(StringToIntEncoding.class);
		return table.decode(_valueCoded).get();
	}

	@Override
	public StringToIntEncoding getEncodingStore() {
		return getEncodingStoreAs(StringToIntEncoding.class);
	}

	@Override
	public Optional<String> decode() {
		return Optional.of(_decoded.get());
	}

	@Override
	public Optional<String> getDescription() {
		if (_isNull) {
			return Optional.empty();
		} else {
			StringToIntEncoding table = getEncodingStoreAs(StringToIntEncoding.class);
			return table.getDescriptionFor(_decoded.get());
		}
	}

	@Override
	public boolean isEqualTo(NullableStringEncdInt other) {
		if (other == null) {
			return false;
		} else if (_isNull || other.isNull()) {
			return false;
		} else {
			if (!isCommensurableWith(other)) {
				throw new IllegalArgumentException("encodings cannot be compared");
			}
			return _valueCoded == other.encodedValue();
		}
	}

	@Override
	protected String getStringForValue(int valueCoded) {
		return _decoded.get() + " (" + String.valueOf(valueCoded) + ")";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		StringToIntEncoding table = getEncodingStoreAs(StringToIntEncoding.class);		
		if (_isNull) {
			return new NullableStringEncdIntValue(table);
		} else {
			return new NullableStringEncdIntValue(table, _valueCoded);
		}
	}

	static NullableStringEncdIntValue parseTolerant(StringToIntEncoding table, String strInput) {
		if (isInputStringNull(strInput)) {
			return new NullableStringEncdIntValue(table);
		} else {
			OptionalInt optValue = table.encode(strInput);
			if (optValue.isEmpty()) {
				return new NullableStringEncdIntValue(table);
			} else {
				return new NullableStringEncdIntValue(table, optValue.getAsInt());
			}
		}
	}

	static NullableStringEncdIntValue parse(StringToIntEncoding table, String strInput) 
			throws TokenParseException {
		if (isInputStringNull(strInput)) {
			return new NullableStringEncdIntValue(table);
		} else {
			OptionalInt optValue = table.encode(strInput);
			if (optValue.isEmpty()) {
				throw new TokenParseException(strInput, "not defined in encoding " + table.getName());
			} else {
				return new NullableStringEncdIntValue(table, optValue.getAsInt());
			}
		}
	}
}
