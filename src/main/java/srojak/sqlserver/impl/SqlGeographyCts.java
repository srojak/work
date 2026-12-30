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
package srojak.sqlserver.impl;

import srojak.numerics.nullable.AbstractNullableCts;
import srojak.sqlserver.data.SqlGeography;

/**
 * @author Stephen
 *
 */
public final class SqlGeographyCts 
		extends AbstractNullableCts {

	public SqlGeographyCts() {
		super(SqlGeography.class);
	}

	@Override
	public Class<?> valueClass() {
		return com.microsoft.sqlserver.jdbc.Geography.class;
	}

	@Override
	public boolean isNullable() {
		return true;
	}

	@Override
	public boolean isComparable() {
		return false;
	}

	@Override
	public boolean canStoreInRDB() {
		return true;
	}

	@Override
	public boolean containsPrimitiveValue() {
		return false;
	}

	@Override
	public String getNonNullDefaultText() {
		return "POINT(3 40 5 6)";
	}

}
