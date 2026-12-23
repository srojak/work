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

import srojak.core.SingletonReadOnly;
import srojak.core.events.LifeCycleEvent;
import srojak.core.events.LifeCycleEventOriginating;
import srojak.core.events.LifeCycleListener;
import srojak.core.events.StateChangeCodes;
import srojak.core.events.StateChangeEvent;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCollectorCore;
import srojak.core.observe.ObservedActivity;

/**
 * @author Stephen
 *
 */
public class SingletonLifeCycleContainer<T extends LifeCycleEventOriginating>
		extends SingletonContainer<T>
		implements SingletonReadOnly<T> {
	private final ObjectLifeCycleListener _listenerLife;
	
	public SingletonLifeCycleContainer() {
		super();
		_listenerLife = new ObjectLifeCycleListener();
	}

	@Override
	protected void release(T obj) {
		if (obj instanceof AutoCloseable objClose) {
			try {
				objClose.close();
			} catch (Exception exc) {
				ObservationCollectorCore obsErr = getObservationCollector();
				obsErr.recordThrowable(ObsLevel.ERROR, ObservedActivity.CLOSE, exc, false);
			}
		}
		obj.removeLifeCycleListener(_listenerLife);
	}

	@Override
	protected void receive(T objNew) {
		objNew.addLifeCycleListener(_listenerLife);
	}
	
	
	private class ObjectLifeCycleListener
			implements LifeCycleListener {

		@Override
		public void receive(LifeCycleEvent event) {
			if (event.getID() == LifeCycleEvent.ID_CLOSED) {
				vacate(event.getSource());
			}
		}
		
	}
}
