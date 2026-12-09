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
package srojak.sql.convert;

import java.util.Objects;

import srojak.collate.Collation;
import srojak.numerics.nullable.text.AbstractNullableTextReader;
import srojak.sql.NullableCollatedString;

/**
 * @author Stephen
 *
 */
public abstract class AbstractNullableCollatedStringReader
		extends AbstractNullableTextReader<NullableCollatedString> {
	protected final Collation _collation;

	/**
	 * 
	 */
	public AbstractNullableCollatedStringReader(Collation collation) {
		super();
		Objects.requireNonNull(collation, "collation");
		_collation = collation;
	}

}
