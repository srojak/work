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
package srojak.mantle.encode;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

import srojak.numerics.nullable.encode.EncodingStoreLoader;

/**
 * @author Stephen Rojak
 *
 */
public abstract class EncodingStoreLoaderBase
		implements EncodingStoreLoader {
	private LocalDateTime _ldtChanged;

	protected EncodingStoreLoaderBase() {
		_ldtChanged = LocalDateTime.now();
	}
	
	@Override
	public void setChanged(LocalDateTime ldtValue) {
		Objects.requireNonNull(ldtValue, "ldtValue");
		_ldtChanged = ldtValue;
	}
	
	protected void applyChangedTo(EncodingStoreCommonBase store) {
		Objects.requireNonNull(store, "store");
		store.setLastChanged(_ldtChanged.truncatedTo(ChronoUnit.MINUTES));
	}
}
