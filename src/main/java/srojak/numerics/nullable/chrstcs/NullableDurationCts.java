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

import java.time.Duration;

import srojak.numerics.nullable.NullableDuration;

/**
 * @author Stephen
 *
 */
public class NullableDurationCts 
		extends AbstractNullableTemporalCts {

	public NullableDurationCts() {
		super(NullableDuration.class);
	}

	@Override
	public Class<?> valueClass() {
		return Duration.class;
	}

	@Override
	protected void formatDefaultText(StringBuilder sb) {
		sb.append("08:00:00");
	}

}
