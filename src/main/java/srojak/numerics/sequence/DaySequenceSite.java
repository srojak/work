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
package srojak.numerics.sequence;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

import srojak.core.events.LifeCycleEvent;
import srojak.core.events.LifeCycleListener;
import srojak.core.time.CalendarEvent;
import srojak.core.time.CalendarEventListener;
import srojak.numerics.temporal.YearAndDay;
import srojak.numerics.temporal.YearAndDayValue;

/**
 * @author Stephen Rojak
 *
 */
public class DaySequenceSite 
		extends AbstractSequenceSource
		implements DaySequenceSource, CalendarEventListener, LifeCycleListener {
	private final AtomicInteger _current;
	private YearAndDay _yday;
	private DaySequenceValue _lastValue;
	private boolean _bActive;
	// TODO: tell it the source has gone away

	/**
	 * @param idSeries
	 */
	public DaySequenceSite(long idSeries, LocalDate dtStart) {
		super(idSeries);
		_current = new AtomicInteger(0);
		_yday = new YearAndDayValue(dtStart);
		_lastValue = null;
		_bActive = true;
	}

	@Override
	public DaySequence current() {
		return _lastValue;
	}

	@Override
	public synchronized DaySequence next() {
		int nSequence = _current.incrementAndGet();
		_lastValue = new DaySequenceValue(_yday, nSequence);
		return _lastValue;
	}

	@Override
	public void receive(LifeCycleEvent event) {
		if (event.getID() == LifeCycleEvent.ID_CLOSED) {
			_bActive = false;
		}
	}

	@Override
	public synchronized void setDate(CalendarEvent event) {
		_yday = new YearAndDayValue(event.getDate());
		_current.set(0);
	}

}
