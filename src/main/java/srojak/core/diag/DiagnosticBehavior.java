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

import java.util.function.Supplier;

import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCollectorCore;
import srojak.core.observe.functional.CodeObservationBuilder;
import srojak.core.observe.functional.CodeObservationBuilderWithInt;

/**
 * @author Stephen Rojak
 *
 */
public interface DiagnosticBehavior {
	
	static final DiagnosticBehavior NULL
			= new NullDiagnosticBehavior();

	void record(String strText);
	void record(Supplier<String> message);
	void observe(CodeObservationBuilder builderMessage);
	void observe(int i, CodeObservationBuilderWithInt builderMessage);
	
	static DiagnosticBehavior create(ObservationCollectorCore collectObs, ObsLevel level) {
		return new DiagnosticBehaviorCommon(collectObs, level);
	}
}
