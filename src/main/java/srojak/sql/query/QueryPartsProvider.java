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
package srojak.sql.query;

/**
 * @author Stephen Rojak
 *
 */
public interface QueryPartsProvider {
	
	/**
	 * This method is the place to add:
	 * <ul>
	 * <li>joins to tables other than the primary table;</li>
	 * <li>WHERE clause expressions.</li>
	 * </ul>
	 * @param session The session for the query being constructed.
	 */
	void prepare(QueryBuildSession session);
}
