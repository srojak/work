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
package srojak.change;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractObjectSnapshot 
		implements ObjectSnapshot {
	protected final ObjectCapture _objSource;
	protected final List<ObjectPropertyValue> _listProperties;

	/**
	 * 
	 */
	public AbstractObjectSnapshot(ObjectCapture objSource) {
		Objects.requireNonNull(objSource, "objSource");
		_objSource = objSource;
		_listProperties = new LinkedList<ObjectPropertyValue>();
	}

	@Override
	public Class<?> classObject() {
		return _objSource.getClass();
	}

	@Override
	public ObjectCapture sourceObject() {
		return _objSource;
	}

	@Override
	public boolean isSourceObjectEqual(Object obj) {
		return _objSource == obj;
	}

	@Override
	public List<ObjectPropertyValue> propertyValues() {
		return List.copyOf(_listProperties);
	}

}
