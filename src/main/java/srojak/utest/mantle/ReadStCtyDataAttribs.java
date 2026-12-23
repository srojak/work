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
import java.util.Locale;

import srojak.core.main.CoreOperations;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObsLevel;
import srojak.core.reflect.ClassReflector;
import srojak.core.result.XResult;
import srojak.mantle.encode.StringToEncodedIntTable;
import srojak.mantle.io.EncodingFileReader;
import srojak.utest.TestIdentifier;
import srojak.utest.TestStandardObservers;
import srojak.utest.UnitTestSeries;
import srojak.utest.lib.TestLoggingAppBase;

/**
 * @author Stephen Rojak
 *
 */
public class ReadStCtyDataAttribs 
		extends TestLoggingAppBase 
		implements CoreObservers, TestStandardObservers {

	private static final ClassReflector _self = new ClassReflector(ReadStCtyDataAttribs.class);
	private static final String PREFIX_LOG_FILE = "FileIO";

	/**
	 * 
	 */
	public ReadStCtyDataAttribs() {
		super();
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		CoreOperations ops = new CoreOperations(_self);
		ops.initialize();
		
		ReadStCtyDataAttribs app = new ReadStCtyDataAttribs();
		app.openLogFile(TEST_OBSV_OUT, PREFIX_LOG_FILE);
		
		UnitTestSeries series = new UnitTestSeries("File Read/Scan/Parse Test");
		series.getOptions().setShowStackOnExceptions(true);
		series.setObservationCollector(TEST_OBSV_ERR);
		TestIdentifier idSession = TestIdentifier.name("verify");
		
		Path pathTestData = Paths.get("..", "testdata").normalize();
		Path pathCodes = pathTestData.resolve("StCtyAttribs.txt");
		TEST_OBSV_OUT.record(ObsLevel.INFO, "reading encodings from " + pathCodes);
		
		EncodingFileReader reader = new EncodingFileReader();
		XResult resultRead
				= reader.readFrom(() -> Files.newInputStream(pathCodes, StandardOpenOption.READ),
						Locale.ROOT, StandardCharsets.UTF_8);
		TEST_OBSV_OUT.recordResult(ObsLevel.INFO, ObsLevel.ERROR, resultRead, false);
		if (resultRead.isValid()) {
			StringToEncodedIntTable table = reader.getStoreAs(StringToEncodedIntTable.class);
			table.stream().forEach(e -> {
				OBS_LOG.record(ObsLevel.INFO, "encoding: " + e);
			});
		}
	}

}
