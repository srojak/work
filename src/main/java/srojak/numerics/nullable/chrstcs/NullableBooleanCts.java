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
package srojak.numerics.nullable.chrstcs;

import srojak.numerics.nullable.AbstractNullableCts;
import srojak.numerics.nullable.NullableBoolean;

/**
 * @author Stephen
 *
 */
public class NullableBooleanCts 
		extends AbstractNullableCts {

	public NullableBooleanCts() {
		super(NullableBoolean.class);
		// TODO Auto-generated constructor stub
	}

	@Override
	public Class<?> valueClass() {
		return boolean.class;
	}

	@Override
	public boolean isNullable() {
		return true;
	}

	@Override
	public boolean isImmutable() {
		return true;
	}

	@Override
	public boolean isCollated() {
		return false;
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
		return true;
	}

	@Override
	public String getNonNullDefaultText() {
		return "0";
	}

}
