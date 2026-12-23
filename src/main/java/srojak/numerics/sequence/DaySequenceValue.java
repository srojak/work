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
package srojak.numerics.sequence;

import java.util.Arrays;
import java.util.Objects;

import srojak.numerics.temporal.YearAndDay;

/**
 * @author Stephen Rojak
 *
 */
final class DaySequenceValue
		implements DaySequence {
	private final YearAndDay _yday;
	private final int _sequence;
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9184665740537133535L;
	
	DaySequenceValue(YearAndDay yday, int nSequence) {
		Objects.requireNonNull(yday, "yday");
		_yday = yday;
		_sequence = nSequence;
	}

	@Override
	public int compareTo(DaySequence o) {
		if (o == null) {
			return 1;
		} else {
			int nCompar = _yday.compareTo(o.dayPart());
			if (nCompar == 0) {
				nCompar = Integer.compare(_sequence, o.sequentialValue());
			}
			return nCompar;
		}
	}

	@Override
	public YearAndDay dayPart() {
		return _yday;
	}

	@Override
	public int sequentialValue() {
		return _sequence;
	}

	@Override
	public long toLong() {
		return (((long) _yday.toInt()) << 32) & (_sequence & 0xFFFFFFFFL);
	}

	@Override
	public int hashCode() {
		int[] hashParts = new int[] { _yday.hashCode(), _sequence };
		return Arrays.hashCode(hashParts);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		} else if (obj == null) {
			return false;
		} else if (obj instanceof DaySequence other) {
			return _yday.equals(other.dayPart())
					&& _sequence == other.sequentialValue();
		} else {
			return false;
		}
	}

	@Override
	public String toString() {
		return _yday.toString() + ", seq=" + String.valueOf(_sequence);
	}
}
