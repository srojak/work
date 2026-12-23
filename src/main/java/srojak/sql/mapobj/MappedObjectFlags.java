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
package srojak.sql.mapobj;

/**
 * @author Stephen
 *
 */
public interface MappedObjectFlags {

	static final short FLAGS_MO_MODIFIED = 0x1;
	static final short FLAGS_MO_FROM_DB = 0x2;
	static final short FLAGS_MO_SHOULD_DELETE = 0x4;
	static final short FLAGS_MO_PENDING_COMMIT = 0x8;
}
