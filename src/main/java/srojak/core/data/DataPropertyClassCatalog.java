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
package srojak.core.data;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

import srojak.core.excepts.DuplicateKeyException;
import srojak.core.keys.InterfaceKey;

/**
 * @author Stephen
 *
 */
public class DataPropertyClassCatalog {
	
	private static final List<DataPropertyClassCts> _listChrstcs
			= new LinkedList<DataPropertyClassCts>();

	public static Optional<DataPropertyClassCts> getFor(InterfaceKey intfKey) {
		return _listChrstcs.stream().filter(e -> e.isKeyEqual(intfKey)).findFirst();
	}
	
	public static Stream<DataPropertyClassCts> streamAll() {
		return _listChrstcs.stream();
	}
	
	public static void define(DataPropertyClassCts characteristic) {
		Objects.requireNonNull(characteristic, "characteristic");
		if (_listChrstcs.stream().anyMatch(e -> e.isKeyEqual(characteristic.key()))) {
			throw new DuplicateKeyException(characteristic.key());
		}
		_listChrstcs.add(characteristic);
	}
}
