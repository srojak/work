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
package srojak.core.diag;

import java.util.Objects;
import java.util.function.Supplier;

import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCollectorCore;
import srojak.core.observe.functional.CodeObservationBuilder;
import srojak.core.observe.functional.CodeObservationBuilderWithInt;

/**
 * @author Stephen Rojak
 *
 */
public class DiagnosticBehaviorCommon 
		implements DiagnosticBehavior {
	private final ObservationCollectorCore _collector;
	private final ObsLevel _level;

	public DiagnosticBehaviorCommon(ObservationCollectorCore collectObs, ObsLevel level) {
		Objects.requireNonNull(collectObs, "collectObs");
		ObsLevel.validateEventLevel(level);
		_collector = collectObs;
		_level = level;
	}

	@Override
	public void record(String strText) {
		_collector.record(_level, strText);
	}

	@Override
	public void record(Supplier<String> message) {
		_collector.record(_level,  message);	
	}

	@Override
	public void observe(CodeObservationBuilder builderMessage) {
		_collector.observe(_level, builderMessage);	
	}

	@Override
	public void observe(int i, CodeObservationBuilderWithInt builderMessage) {
		_collector.observe(_level, i, builderMessage);
	}

}
