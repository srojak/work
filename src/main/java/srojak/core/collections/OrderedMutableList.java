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

/**
 * @author Stephen
 *
 */
public interface OrderedMutableList<E> 
		extends OrderedList<E> {
	
	void clear();
	E replace(int index, E itemNew);
	void add(E item);
	void insert(int index, E itemNew);
	boolean addAll(Collection<? extends E> c);
	boolean addAll(OrderedList<? extends E> listSource);
	E remove(int index);
	boolean remove(E item);
}
