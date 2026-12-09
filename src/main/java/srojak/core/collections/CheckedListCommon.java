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
package srojak.core.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * @author Stephen
 *
 */
public abstract class CheckedListCommon {

	public CheckedListCommon() {
		
	}
	
	protected static Object[] validateCollection(Collection<?> c) {
		Objects.requireNonNull(c, "c");
		Object[] a = c.toArray();
		for (Object item : a) {
			Objects.requireNonNull(item, "item in c");
		}
		return a;
	}
	
	protected <T> void addToListFrom(List<T> list, Object[] array) {
		for (Object obj : array) {
			@SuppressWarnings("unchecked")
			T item = (T) obj;
			list.add(item);
		}
	}
	
	public class ReadOnlyIterator<T>
			implements Iterator<T> {
		private final Iterator<T> _iter;
		
		protected ReadOnlyIterator(Iterator<T> base) {
			_iter = base;
		}

		@Override
		public boolean hasNext() {
			return _iter.hasNext();
		}

		@Override
		public T next() {
			return _iter.next();
		}
	}
}
