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
package srojak.kernel.services;

import srojak.core.keys.ClassKey;
import srojak.kernel.KernelSequenceKey;
import srojak.numerics.sequence.LongSequenceSource;
import srojak.numerics.sequence.SequenceSourceCommon;

/**
 * @author Stephen
 *
 */
public interface KernelSequenceService 
		extends KernelService {

	void assignSequence(ClassKey keyClass);
	void assignDatedSequence(ClassKey keyClass);
	
	void assignSequence(KernelSequenceKey keySequence);
	void assignDatedSequence(KernelSequenceKey keySequence);
	
	<S extends SequenceSourceCommon> S getSequenceFor(ClassKey keyClass, Class<S> classSource);
	<S extends SequenceSourceCommon> S getSequenceFor(KernelSequenceKey keySequence, Class<S> classSource);
}
