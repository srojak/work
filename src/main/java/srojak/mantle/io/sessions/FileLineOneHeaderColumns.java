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
package srojak.mantle.io.sessions;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import srojak.core.collections.OrderedArrayList;
import srojak.core.collections.OrderedList;
import srojak.core.collections.OrderedMutableList;
import srojak.mantle.io.FileReaderSessionInfo;
import srojak.mantle.text.StringSubstitution;

/**
 * @author Stephen Rojak
 *
 */
public class FileLineOneHeaderColumns
		extends AbstractFileLineColumnProvider 
		implements FileLineColumnRemapProvider {
	private final List<StringSubstitution> _listRemap;

	/**
	 * 
	 */
	public FileLineOneHeaderColumns() {
		super();
		_listRemap = new LinkedList<StringSubstitution>();
	}
	
	@Override
	public void addRemap(StringSubstitution remap) {
		Objects.requireNonNull(remap, "remap");
		_listRemap.add(remap);
	}
	
	@Override
	public void addRemaps(Collection<StringSubstitution> collection) {
		Objects.requireNonNull(collection, "collection");
		_listRemap.addAll(collection);
	}
	
	protected void processHeaderTokens(OrderedMutableList<String> listHeaders) {
		for (StringSubstitution subst : _listRemap) {
			subst.applyTo(listHeaders);
		}
	}

	@Override
	public void processHeaderLine(FileReaderSessionInfo infoSession, OrderedList<String> listTokens) {
		OrderedMutableList<String> listColumns = new OrderedArrayList<String>(listTokens);
		processHeaderTokens(listColumns);
		acceptColumnList(listColumns);
		_fDeclaresDone.set();
	}

}
