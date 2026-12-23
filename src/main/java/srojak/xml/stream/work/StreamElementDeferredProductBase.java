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
package srojak.xml.stream.work;

import java.util.Objects;

import javax.xml.namespace.QName;
import javax.xml.stream.Location;

import srojak.core.logic.BooleanFlagSetOnly;

/**
 * @author Stephen
 *
 */
public abstract class StreamElementDeferredProductBase {
	private final QName _nameElement;
	private final Location _locStart;
	private final BooleanFlagSetOnly _fErrors;
	
	public StreamElementDeferredProductBase(QName nameElement, Location locStartElement) {
		Objects.requireNonNull(nameElement, "nameElement");
		Objects.requireNonNull(locStartElement, "locStartElement");
		_nameElement = nameElement;
		_locStart = locStartElement;
		_fErrors = new BooleanFlagSetOnly();
	}
	
	public QName getElementName() {
		return _nameElement;
	}
	
	public Location getStartLocation() {
		return _locStart;
	}
	
	public boolean hasErrors() {
		return _fErrors.isSet();
	}
	
	public void setError() {
		_fErrors.set();
	}
}
