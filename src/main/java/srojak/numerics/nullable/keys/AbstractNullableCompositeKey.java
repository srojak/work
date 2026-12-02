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
package srojak.numerics.nullable.keys;

import java.util.List;
import java.util.Objects;

import srojak.core.excepts.NullValueException;
import srojak.core.tools.ArrayMethods;
import srojak.numerics.NullableComparableValue;
import srojak.numerics.OrderedComparison;
import srojak.numerics.nullable.NullableBoolean;

/**
 * @author Stephen
 *
 */
public abstract class AbstractNullableCompositeKey<K extends NullableCompositeKey<K>> 
		implements NullableCompositeKey<K> {
	private final NullableComparableValue[] _keyParts;

	/**
	 * 
	 */
	public AbstractNullableCompositeKey(List<NullableComparableValue> parts) {
		Objects.requireNonNull(parts, "parts");
		if (parts.isEmpty()) {
			throw new IllegalArgumentException("no constituent parts");
		}
		_keyParts = new NullableComparableValue[parts.size()];
		int idx = 0;
		for (NullableComparableValue component : parts) {
			if (component == null) {
				throw new NullPointerException("parts[" + String.valueOf(idx) + "] is null");
			}
			_keyParts[idx++] = component;
		}
	}

	@Override
	public int size() {
		return _keyParts.length;
	}

	@Override
	public boolean isAnyPartNull() {
		return ArrayMethods.isTrueForAny(_keyParts, p -> p.isNull());
	}

	@Override
	public NullableComparableValue get(int index) {
		Objects.checkIndex(index, _keyParts.length);
		return _keyParts[index];
	}

	@Override
	public boolean isEqual(K obj) {
		if (obj == null) {
			return false;
		} else if (isAnyPartNull() || obj.isAnyPartNull()) {
			return false;
		} else {
			for (int idx = 0; idx < _keyParts.length; idx++) {
				if (_keyParts[idx].compareValueTo(obj.get(idx)) != 0) {
					return false;
				}
			}
			return true;
		}
	}

	@Override
	public int compareTo(K o) {
		Objects.requireNonNull(o, "o");
		if (isAnyPartNull() || o.isAnyPartNull()) {
			throw new NullValueException("at least one operand in comparison is null");
		} else {
			int nCompar = 0;
			for (int idx = 0; idx < _keyParts.length; idx++) {
				nCompar = _keyParts[idx].compareValueTo(o.get(idx));
				if (nCompar != 0) {
					return nCompar;
				}
			}
			return 0;
		}
	}

	@Override
	public NullableBoolean compareTo(OrderedComparison comparison, K other) {
		Objects.requireNonNull(comparison, "comparison");
		Objects.requireNonNull(other, "other");
		if (isAnyPartNull() || other.isAnyPartNull()) {
			return NullableBoolean.fromNull();
		} else {
			boolean bCompar = false;
			for (int idx = 0; idx < _keyParts.length; idx++) {
				int nCompar = _keyParts[idx].compareValueTo(other.get(idx));
				bCompar = comparison.evaluate(nCompar);
				if (!bCompar) {
					break;
				}
			}
			return NullableBoolean.from(bCompar);
		}
	}
}
