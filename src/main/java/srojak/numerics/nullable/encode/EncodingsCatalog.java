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

import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

import srojak.core.excepts.KeyNotFoundException;

/**
 * @author Stephen Rojak
 *
 */
public class EncodingsCatalog {
	private static final Map<String, EncodingStore> _mapEncodings
			= new TreeMap<String, EncodingStore>(String.CASE_INSENSITIVE_ORDER);
	
	public boolean defineConditional(EncodingStore store) {
		Objects.requireNonNull(store, "store");
		if (store.isEmpty()) {
			throw new IllegalArgumentException("store is empty");
		}
		return _mapEncodings.putIfAbsent(store.getName(), store) == null;
	}
	
	public EncodingStore getEncodingStore(String strName) {
		EncodingStore store = _mapEncodings.get(strName);
		if (store == null) {
			throw new KeyNotFoundException(strName, "encodings not found");
		}
		return store;
	}
	
	public <S extends EncodingStore> S getEncodingStoreAs(Class<S> classStore, String strName) {
		Objects.requireNonNull(classStore, "classStore");
		EncodingStore store = getEncodingStore(strName);
		return classStore.cast(store);
	}
}
