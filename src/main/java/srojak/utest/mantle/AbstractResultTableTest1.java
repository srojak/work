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
package srojak.utest.mantle;

import java.lang.reflect.InvocationTargetException;

import srojak.core.observe.ObsLevel;
import srojak.mantle.impl.ResultChoiceEntry;
import srojak.mantle.restbl.ResultTable;
import srojak.mantle.restbl.ResultTableAbstractBuilder;
import srojak.mantle.restbl.ResultTableCommon;
import srojak.utest.TestStandardObservers;
import srojak.utest.UnitTestSeries;

/**
 * @author Stephen
 *
 */
public class AbstractResultTableTest1
		implements TestStandardObservers {

	/**
	 * @param args
	 * @throws SecurityException 
	 * @throws NoSuchMethodException 
	 * @throws InvocationTargetException 
	 * @throws IllegalArgumentException 
	 * @throws IllegalAccessException 
	 * @throws InstantiationException 
	 */
	public static void main(String[] args) 
			throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, 
				IllegalArgumentException, InvocationTargetException {
		UnitTestSeries series = new UnitTestSeries("AbstractResultTable Test1");
		series.setObservationCollector(TEST_OBSV_ERR);
		series.getOptions().setStopOnFailure(true);
		
		ResultTableAbstractBuilder builder = new ResultTableAbstractBuilder(Integer.class, "Sample");
		builder.addEntry(new ResultChoiceEntry<Integer>(2, 3));
		builder.addEntry(new ResultChoiceEntry<Integer>(3, 4));
		TEST_OBSV_ERR.record(ObsLevel.INFO, "builder has " + builder.size() + " entries");
		ResultTableCommon tableCommon = builder.create();
		@SuppressWarnings("unchecked")
		ResultTable<Integer> table = (ResultTable<Integer>) tableCommon;
		TEST_OBSV_ERR.record(ObsLevel.INFO, "table has " + table.getTotalWidth() + " total width");
	}

}
