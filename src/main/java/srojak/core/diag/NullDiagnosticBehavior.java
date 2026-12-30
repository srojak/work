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

import srojak.core.observe.functional.CodeObservationBuilder;
import srojak.core.observe.functional.CodeObservationBuilderWithInt;

/**
 * @author Stephen Rojak
 *
 */
public class NullDiagnosticBehavior
		implements DiagnosticBehavior {

	public NullDiagnosticBehavior() {
		
	}

	@Override
	public void record(String strText) {
		// has no effect		
	}

	@Override
	public void record(Supplier<String> message) {
		// has no effect		
	}

	@Override
	public void observe(CodeObservationBuilder builderMessage) {
		// has no effect		
	}

	@Override
	public void observe(int i, CodeObservationBuilderWithInt builderMessage) {
		// has no effect
	}

}
