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
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import srojak.core.main.CoreOperations;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObsLevel;
import srojak.core.reflect.ClassReflector;
import srojak.core.result.XResult;
import srojak.mantle.encode.EncodedTextLoader;
import srojak.mantle.encode.EncodedTextTable;
import srojak.mantle.encode.StringToEncodedIntTable;
import srojak.mantle.io.EncodingFileReader;
import srojak.mantle.io.EncodingFileWriter;
import srojak.utest.TestIdentifier;
import srojak.utest.TestStandardObservers;
import srojak.utest.UnitTestSeries;
import srojak.utest.lib.TestLoggingAppBase;

/**
 * @author Stephen Rojak
 *
 */
public class SplitStCtyDataAttribs 
		extends TestLoggingAppBase 
		implements CoreObservers, TestStandardObservers {

	private static final ClassReflector _self = new ClassReflector(SplitStCtyDataAttribs.class);
	private static final String PREFIX_LOG_FILE = "FileIO";

	/**
	 * 
	 */
	public SplitStCtyDataAttribs() {
		super();
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		CoreOperations ops = new CoreOperations(_self);
		ops.initialize();
		
		SplitStCtyDataAttribs app = new SplitStCtyDataAttribs();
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
		
		StringToEncodedIntTable table = reader.getStoreAs(StringToEncodedIntTable.class);
		
		EncodedTextTable table2 = new EncodedTextTable("StateCountyDataPartial",
				"https://www.ers.usda.gov/data-products/county-level-data-sets/county-level-data-sets-download-data");
		EncodedTextLoader loader = new EncodedTextLoader(table2);
		Pattern pattern1 = Pattern.compile("^(\\w+)_\\d\\d\\d\\d$");
		Set<String> setWork = new HashSet<String>();
		table.stream().forEach(e -> {
			Matcher matcher = pattern1.matcher(e.key());
			if (matcher.matches()) {
				String strMain = matcher.group(1);
				setWork.add(strMain);
			} else if (e.key().equals("CENSUS_2020_POP")) {
				setWork.add("CENSUS_POP");
			} else {
				TEST_OBSV_ERR.record(ObsLevel.WARN, "key fell through: " + e.key());
			}
		});
		setWork.forEach(s -> loader.define(s, s.replace("_", " ").toLowerCase()));
		loader.load();
		
		Path pathCodes2 = pathTestData.resolve("StCtyFront.txt");
		EncodingFileWriter writer = new EncodingFileWriter(table2);
		TEST_OBSV_OUT.record(ObsLevel.INFO, "writing encodings to " + pathCodes2);
		XResult result = writer.writeFile(pathCodes2, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
		TEST_OBSV_OUT.recordResult(ObsLevel.INFO, ObsLevel.ERROR, result, false);
	}

}
