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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * @author Stephen
 *
 */
public class OrderedArrayList<E>
		extends CheckedListCommon
		implements OrderedMutableList<E>, ArrayListBased {
	private final ArrayList<E> _list;

	/**
	 * 
	 */
	public OrderedArrayList() {
		super();
		_list = new ArrayList<E>();
	}
	
	public OrderedArrayList(Collection<? extends E> c) {
		super();
		Object[] input = validateCollection(c);
		_list = new ArrayList<E>(input.length);
		addToListFrom(_list, input);
	}
	
	public OrderedArrayList(OrderedList<? extends E> listSource) {
		super();
		Objects.requireNonNull(listSource, "listSource");
		_list = new ArrayList<E>(listSource.size());
		listSource.stream().forEach(e -> _list.add(e));
	}
	
	public OrderedArrayList(int initialCapacity) {
		super();
		_list = new ArrayList<E>(initialCapacity);
	}

	@Override
	public boolean contains(E item) {
		return _list.contains(item);
	}

	@Override
	public int indexOf(E item) {
		return _list.indexOf(item);
	}

	@Override
	public int indexWhere(Predicate<E> predicate) {
		Objects.requireNonNull(predicate, "predicate");
		int idx = 0;
		Iterator<E> iterator = _list.iterator();
		while (iterator.hasNext()) {
			if (predicate.test(iterator.next())) {
				return idx;
			}
			idx++;
		}
		return -1;
	}

	@Override
	public E get(int index) {
		return _list.get(index);
	}

	@Override
	public Iterator<E> iterator() {
		return new ReadOnlyIterator<E>(_list.iterator());
	}

	@Override
	public Collection<E> asCollection() {
		return Collections.unmodifiableCollection(_list);
	}

	@Override
	public void forEach(Consumer<? super E> action) {
		Objects.requireNonNull(action, "action");
		_list.forEach(action);
	}

	@Override
	public Stream<E> stream() {
		return _list.stream();
	}

	@Override
	public boolean isEmpty() {
		return _list.isEmpty();
	}

	@Override
	public int size() {
		return _list.size();
	}

	@Override
	public void ensureCapacity(int minCapacity) {
		_list.ensureCapacity(minCapacity);
	}

	@Override
	public void trimToSize() {
		_list.trimToSize();
	}

	@Override
	public void clear() {
		_list.clear();
	}

	@Override
	public E replace(int index, E itemNew) {
		Objects.requireNonNull(itemNew, "itemNew");
		return _list.set(index, itemNew);
	}

	@Override
	public void add(E item) {
		Objects.requireNonNull(item, "itemw");
		_list.add(item);
	}

	@Override
	public void insert(int index, E itemNew) {
		Objects.requireNonNull(itemNew, "itemNew");
		_list.add(index, itemNew);
	}

	@Override
	public boolean addAll(Collection<? extends E> c) {
		Objects.requireNonNull(c, "c");
        Object[] input = validateCollection(c);
        if (input.length == 0) {
        	return false;
        }
		_list.ensureCapacity(_list.size() + input.length);
		addToListFrom(_list, input);
		return true;
	}

	@Override
	public boolean addAll(OrderedList<? extends E> listSource) {
		Objects.requireNonNull(listSource, "listSource");
		if (listSource.isEmpty()) {
			return false;
		}
		_list.ensureCapacity(_list.size() + listSource.size());
		listSource.stream().forEach(e -> _list.add(e));
		return true;
	}

	@Override
	public E remove(int index) {
		return _list.remove(index);
	}

	@Override
	public boolean remove(E item) {
		return _list.remove(item);
	}

}
