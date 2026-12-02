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
package srojak.core.keys;

import java.io.Serializable;

import srojak.core.modules.ModuleName;

/**
 * @author Stephen
 *
 */
public class CollectionNameKey 
		extends AbstractNameEqKeyIgnCase 
		implements CollectionName {

	/**
	 * 
	 */
	private static final long serialClassUID = -355193791139315345L;
	private static final String nameRoot = CollectionName.class.getSimpleName();

	/**
	 * @param strName
	 */
	public CollectionNameKey(String strName) {
		super(strName);
	}

	@Override
	public int compareTo(CollectionName o) {
		return super.commonComparer(o);
	}

	@Override
	protected long getRootId() {
		return serialClassUID;
	}

	@Override
	protected String getRootName() {
		return nameRoot;
	}

}
