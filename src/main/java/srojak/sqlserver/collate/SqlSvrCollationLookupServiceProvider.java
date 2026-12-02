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
package srojak.sqlserver.collate;

import java.util.Objects;

import srojak.collate.CollationWithAttribs;
import srojak.collate.names.CollationLongName;
import srojak.collate.names.CollationLongNameLookupService;

/**
 * @author Stephen
 *
 * @see https://learn.microsoft.com/en-us/sql/relational-databases/collations/collation-and-unicode-support
 */
public class SqlSvrCollationLookupServiceProvider 
		implements CollationLongNameLookupService {
	private final CollationNameStore _store;
	
	public SqlSvrCollationLookupServiceProvider() {
		_store = new CollationNameStore();
	}
	

	@Override
	public CollationWithAttribs getCollationFor(CollationLongName name) {
		Objects.requireNonNull(name, "name");
		return _store.get(name);
	}
}
