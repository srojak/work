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
package srojak.sql.meta;

import java.sql.DatabaseMetaData;
import java.util.Arrays;

/**
 * @author Stephen
 *
 */
public enum MetaTypeSearchable {
	UNDEFINED(-1),
	NOT_SEARCHABLE(DatabaseMetaData.typePredNone),
	SEARCHABLE_CHARACTER(DatabaseMetaData.typePredChar),
	SEARCHABLE_BASIC(DatabaseMetaData.typePredBasic),
	SEARCHABLE_FULLY(DatabaseMetaData.typeSearchable);
	
	private int _code;
	
	private MetaTypeSearchable(int code) {
		_code = code;
	}
	
	public int code() {
		return _code;
	}
	
	public static MetaTypeSearchable findByCode(int code) {
		return Arrays.stream(values()).filter(e -> e.code() == code).findFirst().orElse(UNDEFINED);
	}
}
