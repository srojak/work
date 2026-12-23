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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import srojak.core.collections.OrderedArrayList;
import srojak.core.collections.OrderedList;
import srojak.core.main.CoreOperations;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObsLevel;
import srojak.core.reflect.ClassReflector;
import srojak.core.result.XResult;
import srojak.core.specialized.IntegerCounter;
import srojak.core.text.LineCommentAction;
import srojak.mantle.io.FileLineReaderCommon;
import srojak.mantle.io.sessions.FileLineColumnProvider;
import srojak.mantle.io.sessions.FileLineDeclaredFixedCountColumns;
import srojak.mantle.io.sessions.VisibleFileColumnsLineReaderSession;
import srojak.mantle.text.TextLineTokenizerWSDelim;
import srojak.utest.TestIdentifier;
import srojak.utest.TestStandardObservers;
import srojak.utest.UnitTestSeries;
import srojak.utest.lib.TestLoggingAppBase;

/**
 * @author Stephen
 *
 */
public class ReadUSStatesFile 
		extends TestLoggingAppBase 
		implements CoreObservers, TestStandardObservers {

	private static final ClassReflector _self = new ClassReflector(ReadUSStatesFile.class);
	private static final String PREFIX_LOG_FILE = "FileIO";

	/**
	 * 
	 */
	public ReadUSStatesFile() {
		super();
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		CoreOperations ops = new CoreOperations(_self);
		ops.initialize();
		
		ReadUSStatesFile app = new ReadUSStatesFile();
		app.openLogFile(TEST_OBSV_OUT, PREFIX_LOG_FILE);
		
		UnitTestSeries series = new UnitTestSeries("File Read/Scan/Parse Test");
		series.getOptions().setShowStackOnExceptions(true);
		series.setObservationCollector(TEST_OBSV_ERR);
		TestIdentifier idSession = TestIdentifier.name("verify");
		
		DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("M/d/yyyy");
		
		Path pathTestData = Paths.get("..", "testdata").normalize();
		Path pathFile = pathTestData.resolve("USStates.txt");
		FileLineReaderCommon readerLine = new FileLineReaderCommon(new TextLineTokenizerWSDelim());
		OrderedList<String> listColumns = new OrderedArrayList<String>(List.of(
				"Name",
				"Abbrev",
				"Admitted",
				"ReadmitYear"));
		FileLineColumnProvider providerColumns = new FileLineDeclaredFixedCountColumns(listColumns, 0);
		IntegerCounter counter = new IntegerCounter();
		VisibleFileColumnsLineReaderSession readerSession
				= new VisibleFileColumnsLineReaderSession(providerColumns, (n, t) -> {
					String strName = t.get("Name");
					String strAbbrev = t.get("Abbrev");
					String strDate = t.get("Admitted");
					String strReadmit = t.get("ReadmitYear");
					int yearReadmit = 0;
					if (strReadmit != null) {
						yearReadmit = Integer.parseInt(strReadmit);
					}
					final int year2 = yearReadmit;
					LocalDate ldt = LocalDate.parse(strDate, formatDate);
					OBS_LOG.observe(ObsLevel.INFO, cb -> {
						cb.appendContent("line ").appendContent(n);
						cb.appendContent(", name = ").appendContent(strName);
						cb.appendContent(", date = ").appendContent(ldt);
						if (year2 > 0) {
							cb.appendContent(", readmit year = ").appendContent(year2);
						}
					});
					counter.increment();
				});
		readerSession.addLineAction(new LineCommentAction('#'));
		XResult result = readerLine.readFrom(() -> Files.newInputStream(pathFile, StandardOpenOption.READ),
				Locale.ENGLISH, StandardCharsets.UTF_8, readerSession);
		TEST_OBSV_OUT.recordResult(ObsLevel.INFO, ObsLevel.ERROR, result, false);
		TEST_OBSV_OUT.record(ObsLevel.INFO, counter + " states");
	}

}
