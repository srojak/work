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

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import srojak.core.io.LogFileLocator;
import srojak.core.io.ResourceLocator;
import srojak.core.main.CoreOperations;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObsLevel;
import srojak.core.reflect.ClassReflector;
import srojak.core.result.XResult;
import srojak.numerics.OrderedComparison;
import srojak.utest.TestIdentifier;
import srojak.utest.TestStandardObservers;
import srojak.utest.UnitTestConditionInt;
import srojak.utest.UnitTestSeries;

/**
 * @author Stephen Rojak
 *
 */
public class RemoveCommentsTest1 
		extends TestRemoveCommentsAppBase 
		implements CoreObservers, TestStandardObservers {

	private static final ClassReflector _self = new ClassReflector(RemoveCommentsTest1.class);
	private static final String PREFIX_LOG_FILE = "Text";

	/**
	 * 
	 */
	public RemoveCommentsTest1() {
		super();
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		CoreOperations ops = new CoreOperations(_self);
		ops.initialize();
		
		LogFileLocator locLog = ops.locateImplicitLogFile(PREFIX_LOG_FILE);
		XResult resultLog = ops.openLogFile(locLog);
		
		ops.setObservationCollector(OBS_LOG);
		if (!ops.initializeModules()) {
			System.exit(2);
		}
		
		RemoveCommentsTest1 app = new RemoveCommentsTest1();
		
		UnitTestSeries series = new UnitTestSeries("Remove Comments");
		series.getOptions().setShowStackOnExceptions(true);
		series.setObservationCollector(TEST_OBSV_ERR);
		TestIdentifier idSession = TestIdentifier.name("verify text");

		ResourceLocator locSample = new ResourceLocator(app.getClass(), "sample1.txt");
		XResult resultRead = app.readFile(() -> locSample.getResourceStream(), Locale.ENGLISH,
				StandardCharsets.ISO_8859_1);
		TEST_OBSV_OUT.recordResult(ObsLevel.INFO, ObsLevel.ERROR, resultRead, false);
		String strInput = app.getText();
		String strProcessed = app.removeComments("--", strInput);
		TEST_OBSV_OUT.record(ObsLevel.INFO, "processed text:\n" + strProcessed);
		
		series.expectValueWhere(idSession, "sample1 length",
				UnitTestConditionInt.makeValueCondition(OrderedComparison.EQ, 86), strProcessed.length());
		series.complete();
	}

}
