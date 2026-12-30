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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.Set;

import srojak.collate.Collation;
import srojak.collate.CollationWithAttribs;
import srojak.core.tools.ServiceLoaderMethods;

/**
 * @author Stephen
 *
 * Finds collations for long names.
 * Uses the {@code CollationLongNameLookupService}.
 */
public class CollationLongNameResolver {
	private final List<CollationLongNameLookupService> _listServices;
	
	private static final Map<CollationLongName, CollationWithAttribs> _mapNames
		= new HashMap<CollationLongName, CollationWithAttribs>();
	
	public CollationLongNameResolver() {
		_listServices = ServiceLoaderMethods.loadAndGet(CollationLongNameLookupService.class, i -> ServiceLoader.load(i));
	}
		
	public synchronized Set<CollationLongName> allKnownNames() {
		return _mapNames.keySet();
	}
	
	public synchronized CollationWithAttribs get(CollationLongName name) {
		Objects.requireNonNull(name, "name");
		CollationWithAttribs answer = _mapNames.get(name);
		if (answer != null) {
			return answer;
		}
		for (CollationLongNameLookupService service : _listServices) {
			CollationWithAttribs cwa = service.getCollationFor(name);
			if (cwa != null) {
				if (answer == null || answer.delta() > cwa.delta()) {
					answer = cwa;
				}
			}
		}
		return answer;
	}
	
	public Collation getBestCollationFor(CollationLongName name) {
		CollationWithAttribs answer = get(name);
		if (answer == null) {
			return null;
		} else {
			return answer.collation();
		}
	}
}
