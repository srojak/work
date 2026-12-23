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
package srojak.utest.mantle;

import srojak.mantle.collections.SortedListComparable;

/**
 * @author Stephen
 *
 */
public class SortedListTest1 {
	private final SortedListComparable<String> _list;
	
	public SortedListTest1() {
		_list = new SortedListComparable<String>(String.class);
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		SortedListTest1 app = new SortedListTest1();
		app._list.add("first");
		app._list.add("second");
		app._list.add("third");
		app._list.add("fourth");
		app._list.add("fifth");
		app._list.add("sixth");
		app._list.add("seventh");
		app._list.add("eighth");
		app._list.add("ninth");
		app._list.add("tenth");
		StringBuilder sb = new StringBuilder("list items:");
		app._list.forEach(s -> {
			sb.append("\n    ");
			sb.append(s);
		});
		System.out.println(sb.toString());
	}

}
