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
import srojak.numerics.nullable.encode.NullableEncdText;

/**
 * @author Stephen Rojak
 *
 */
public class NullableEncodedTextCts extends AbstractNullableCts {

	/**
	 * @param classIntf
	 */
	public NullableEncodedTextCts() {
		super(NullableEncdText.class);
	}

	@Override
	public Class<?> valueClass() {
		return String.class;
	}

	@Override
	public boolean isNullable() {
		return true;
	}

	@Override
	public boolean isComparable() {
		// greater than and less than are meaningless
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
		// depends on the encoding
		return null;
	}

}
