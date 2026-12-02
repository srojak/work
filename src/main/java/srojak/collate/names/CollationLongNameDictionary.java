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
package srojak.collate.names;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import srojak.collate.Collation;
import srojak.collate.CollationWithAttribs;
import srojak.collate.impl.CollationWithAttribsBox;
import srojak.core.CommonCollectionSize;

/**
 * @author Stephen
 *
 */
public class CollationLongNameDictionary
		implements CommonCollectionSize {
	private final Map<CollationLongName, CollationWithAttribs> _map;
	
	public CollationLongNameDictionary() {
		_map = new HashMap<CollationLongName, CollationWithAttribs>();
	}
	
	@Override
	public boolean isEmpty() {
		return _map.isEmpty();
	}

	@Override
	public int size() {
		return _map.size();
	}

	public CollationWithAttribs get(CollationLongName name) {
		return _map.get(name);
	}
	
	public void define(CollationLongName name, Collation collation) {
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(collation, "collation");
		CollationWithAttribs cwa = new CollationWithAttribsBox(collation, 0);
		_map.put(name, cwa);
	}
	
	public void define(CollationLongName name, Collation collation, int factorDelta) {
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(collation, "collation");
		if (factorDelta < 0) {
			throw new IllegalArgumentException("factorDelta cannot be negative");
		}
		CollationWithAttribs cwa = new CollationWithAttribsBox(collation, factorDelta);
		_map.put(name, cwa);
	}
	
	public void define(CollationLongName name, CollationWithAttribs collation) {
		Objects.requireNonNull(name, "name");
		Objects.requireNonNull(collation, "collation");
		_map.put(name, collation);
	}
}
