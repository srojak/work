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
package srojak.core.containers;

import java.util.Objects;

import srojak.core.NameIdentifiedAndLabeled;

/**
 * @author Stephen
 *
 */
public abstract class NamedAndLabeledBase
		extends AbstractNamedObject
		implements NameIdentifiedAndLabeled {
	private final String _strLabel;
	
	protected NamedAndLabeledBase(String strName, String strLabel) {
		super(strName);
		Objects.requireNonNull(strLabel, "strLabel");
		_strLabel = strLabel;
	}
	
	protected NamedAndLabeledBase(String strName) {
		this(strName, strName);
	}

	@Override
	public boolean isNameEqual(String strText) {
		return _name.equals(strText);
	}
	
	@Override
	public int compareToString(String other) {
		Objects.requireNonNull(other, "other");
		return _name.compareTo(other);
	}

	@Override
	public String getLabel() {
		return _strLabel;
	}

	@Override
	public int hashCode() {
		return _name.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == this)
			return true;
		else if (obj == null) {
			return false;
		} else if (obj instanceof NamedAndLabeledBase other) {
			return _name.equals(other._name);
		} else
			return false;
	}

	protected String makeTaggedName(String strTag) {
		Objects.requireNonNull(strTag, "strTag");
		return strTag + "[" + _name + "]";
	}
}
