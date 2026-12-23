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

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

import srojak.core.functional.IOSupplier;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.ObsLevel;
import srojak.core.result.XResult;
import srojak.mantle.io.CompleteFileReader;
import srojak.mantle.text.CommentRemover;
import srojak.utest.lib.TestLoggingAppBase;

/**
 * @author Stephen Rojak
 *
 */
public class TestRemoveCommentsAppBase 
		extends TestLoggingAppBase
		implements CoreObservers {
	private final CompleteFileReader _reader;

	/**
	 * 
	 */
	public TestRemoveCommentsAppBase() {
		super();
		_reader = new CompleteFileReader();
	}

	public XResult readFile(IOSupplier<InputStream> supplierStream, Locale lcl, Charset charset) {
		return _reader.readFrom(supplierStream, lcl, charset);
	}
	
	public String getText() {
		return _reader.getLastText();
	}
	
	public String removeComments(CharSequence cseqLineComment, String strInput) {
		CommentRemover remover = new CommentRemover(cseqLineComment);
		OBS_LOG.record(ObsLevel.DETAIL, "original text:\n" + strInput + "!END");
		OBS_LOG.record(ObsLevel.INFO, "line comment identifier: \"" + cseqLineComment + "\"");
		String strProcessed = remover.removeCommentsFrom(strInput);
		OBS_LOG.record(ObsLevel.INFO, "processed text length: " + strProcessed.length());
		OBS_LOG.record(ObsLevel.DETAIL, "processed text:\n" + strProcessed + "!END");
		return strProcessed;
	}
}
