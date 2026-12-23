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
package srojak.mantle.io.sessions;

import java.util.function.BiFunction;
import java.util.function.Function;

import srojak.core.keys.ClassKey;
import srojak.numerics.nullable.encode.EncodingStore;
import srojak.numerics.nullable.encode.EncodingStoreLoader;

/**
 * @author Stephen Rojak
 *
 */
class EncodingStoreReaderDescr {
	private final ClassKey _storeClass;
	private final BiFunction<String, String, EncodingStore> _factoryStore;
	private final Function<EncodingStore, EncodingStoreLoader> _factoryLoader;
	private final int _nLineTokens;
	
	public EncodingStoreReaderDescr(Class<?> classStore, int nLineTokens,
			BiFunction<String, String, EncodingStore> factoryStore,
			Function<EncodingStore, EncodingStoreLoader> factoryLoader) {
		_storeClass = new ClassKey(classStore);
		_factoryStore = factoryStore;
		_factoryLoader = factoryLoader;
		_nLineTokens = nLineTokens;
	}
	
	public ClassKey storeKey() {
		return _storeClass;
	}
	
	public boolean keyMatches(Class<?> classToFind) {
		return _storeClass.isKeyFor(classToFind);
	}
	
	public EncodingStore createStore(String strName, String strSource) {
		return _factoryStore.apply(strName, strSource);
	}
	
	public EncodingStoreLoader createLoader(EncodingStore store) {
		return _factoryLoader.apply(store);
	}
	
	public int distinctLineTokens() {
		return _nLineTokens;
	}
}
