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

import java.util.Objects;
import java.util.Optional;

import srojak.core.excepts.TokenParseException;

/**
 * @author Stephen Rojak
 *
 */
public sealed interface NullableStringEncdInt
		extends NullableEncdInt
		permits NullableStringEncdIntValue {

	StringToIntEncoding getEncodingStore();
	
	Optional<String> decode();
	
	Optional<String> getDescription();
	
	boolean isEqualTo(NullableStringEncdInt other);
	
	static NullableStringEncdInt from(StringToIntEncoding encodings, int codedValue) {
		Objects.requireNonNull(encodings, "encodings");
		if (!encodings.containsEncodedValue(codedValue)) {
			throw new IllegalArgumentException("codedValue is not in the set of encodings");
		}
		return new NullableStringEncdIntValue(encodings, codedValue);
	}
	
	static NullableStringEncdInt from(String strEncoding, int codedValue) {
		Objects.requireNonNull(strEncoding, "strEncoding");
		StringToIntEncoding encodings 
			= NullableStringEncdIntValue.getEncodingStoreFromCatalog(strEncoding);
		if (!encodings.containsEncodedValue(codedValue)) {
			throw new IllegalArgumentException("codedValue is not in the set of encodings");
		}
		return new NullableStringEncdIntValue(encodings, codedValue);
	}
	
	static NullableStringEncdInt fromNull(StringToIntEncoding encodings) {
		Objects.requireNonNull(encodings, "encodings");
		if (encodings.isEmpty()) {
			throw new IllegalArgumentException("encodings is empty");
		}
		return new NullableStringEncdIntValue(encodings);
	}
	
	static NullableStringEncdInt fromNull(String strEncoding) {
		Objects.requireNonNull(strEncoding, "strEncoding");
		StringToIntEncoding encodings 
			= NullableStringEncdIntValue.getEncodingStoreFromCatalog(strEncoding);
		return new NullableStringEncdIntValue(encodings);
	}
	
	static NullableStringEncdInt parse(StringToIntEncoding encodings, String strInput) 
			throws TokenParseException {
		Objects.requireNonNull(encodings, "encodings");
		Objects.requireNonNull(strInput, "strInput");
		if (encodings.isEmpty()) {
			throw new IllegalArgumentException("encodings is empty");
		}
		return NullableStringEncdIntValue.parse(encodings, strInput);
	}
	
	static NullableStringEncdInt parse(String strEncoding, String strInput) 
			throws TokenParseException {
		Objects.requireNonNull(strEncoding, "strEncoding");
		Objects.requireNonNull(strInput, "strInput");
		StringToIntEncoding encodings 
			= NullableStringEncdIntValue.getEncodingStoreFromCatalog(strEncoding);
		return NullableStringEncdIntValue.parse(encodings, strInput);
	}
	
	static NullableStringEncdInt parseTolerant(StringToIntEncoding encodings, 
				String strInput) {
		Objects.requireNonNull(encodings, "encodings");
		Objects.requireNonNull(strInput, "strInput");
		if (encodings.isEmpty()) {
			throw new IllegalArgumentException("encodings is empty");
		}
		return NullableStringEncdIntValue.parseTolerant(encodings, strInput);
	}
	
	static NullableStringEncdInt parseTolerant(String strEncoding, String strInput) {
		Objects.requireNonNull(strEncoding, "strEncoding");
		Objects.requireNonNull(strInput, "strInput");
		StringToIntEncoding encodings 
			= NullableStringEncdIntValue.getEncodingStoreFromCatalog(strEncoding);
		return NullableStringEncdIntValue.parseTolerant(encodings, strInput);
	}
}
