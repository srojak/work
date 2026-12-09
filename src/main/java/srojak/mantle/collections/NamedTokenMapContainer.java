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
package srojak.mantle.collections;

import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

import srojak.core.collections.OrderedList;

/**
 * @author Stephen
 *
 */
public class NamedTokenMapContainer 
		implements NamedTokenMutableMap {
	private final Locale _locale;
	private final Charset _charset;
	private final Map<String, String> _map;
	private final List<String> _listExtra;

	public NamedTokenMapContainer(Locale lcl, Charset charset) {
		Objects.requireNonNull(lcl, "lcl");
		Objects.requireNonNull(charset, "charset");
		_locale = lcl;
		_charset = charset;
		_map = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
		_listExtra = new LinkedList<String>();
	}

	@Override
	public Locale getLocale() {
		return _locale;
	}

	@Override
	public Charset getCharset() {
		return _charset;
	}

	@Override
	public boolean ContainsName(String strName) {
		return _map.containsKey(strName);
	}

	@Override
	public String get(String strName) {
		return _map.get(strName);
	}

	@Override
	public Stream<String> allKeys() {
		return _map.keySet().stream();
	}

	@Override
	public void forEach(BiConsumer<? super String, ? super String> action) {
		Objects.requireNonNull(action, "action");
		_map.forEach(action);
	}

	@Override
	public boolean hasExtraTokens() {
		return !_listExtra.isEmpty();
	}

	@Override
	public int countExtraTokens() {
		return _listExtra.size();
	}

	@Override
	public List<String> extraTokens() {
		return List.copyOf(_listExtra);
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
	public void put(String strName, String strToken) {
		Objects.requireNonNull(strName, "strName");
		// the token can be null;
		_map.put(strName, strToken);
	}

	@Override
	public void addExtraToken(String strToken) {
		Objects.requireNonNull(strToken, "strToken");
		_listExtra.add(strToken);
	}

	@Override
	public void zip(OrderedList<String> names, OrderedList<String> tokens) {
		Objects.requireNonNull(names, "names");
		Objects.requireNonNull(tokens, "tokens");
		Iterator<String> iterNames = names.iterator();
		Iterator<String> iterTokens = tokens.iterator();
		while (iterNames.hasNext()) {
			String strName = iterNames.next();
			if (iterTokens.hasNext()) {
				_map.put(strName, iterTokens.next());
			} else {
				_map.put(strName, null);
			}
		}
		while (iterTokens.hasNext()) {
			_listExtra.add(iterTokens.next());
		}
	}

}
