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
package srojak.collate.impl;

import java.util.Objects;

import srojak.collate.Collation;
import srojak.collate.CollationWithAttribs;

/**
 * @author Stephen
 *
 */
public final class CollationWithAttribsBox
		implements CollationWithAttribs {
	private final Collation _collation;
	private final int _delta;
	
	public CollationWithAttribsBox(Collation collation, int delta) {
		Objects.requireNonNull(collation, "collation");
		_collation = collation;
		_delta = delta;
	}

	@Override
	public Collation collation() {
		return _collation;
	}

	@Override
	public int delta() {
		return _delta;
	}
}
