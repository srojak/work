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

import java.util.UUID;

import srojak.numerics.nullable.AbstractNullableCts;
import srojak.numerics.nullable.NullableUUID;

/**
 * @author Stephen
 *
 */
public class NullableUUIDCts
		extends AbstractNullableCts {

	public NullableUUIDCts() {
		super(NullableUUID.class);
	}

	@Override
	public Class<?> valueClass() {
		return UUID.class;
	}

	@Override
	public boolean isNullable() {
		return true;
	}

	@Override
	public boolean isComparable() {
		return true;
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
		return NullableUUID.ZERO.toString();
	}

}
