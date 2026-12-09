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
package srojak.mantle.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Locale;

import srojak.core.functional.IOSupplier;
import srojak.core.observe.ObservedActivity;
import srojak.core.result.XResult;
import srojak.core.result.XResultStatusCarrier;

/**
 * @author Stephen
 *
 */
public abstract class FileLineReaderCore {
	private FileLineReaderSessionSite _session;

	public FileLineReaderCore() {
		_session = null;
	}
	
	protected boolean isLineComment(String strLine) {
		return false;
	}
	
	protected void start(FileReaderSession session) {
		// base class method does nothing
	}
	
	protected abstract void processLine(FileReaderSession session, 
			boolean isFirst, String strLine);
	
	protected void completed() {
		// base class method does nothing
	}
	
	protected XResult readAndProcessLines(ObservedActivity activity, 
			IOSupplier<InputStream> supplierStream, Locale lcl, Charset charset) {
		XResultStatusCarrier result = new XResultStatusCarrier(activity);
		boolean bFoundFirstLine = false;
		try (InputStream streamIn = supplierStream.get()) {
			InputStreamReader readerStream = new InputStreamReader(streamIn, charset);
			BufferedReader reader = new BufferedReader(readerStream);
			_session = new FileLineReaderSessionSite(lcl, charset);
			start(_session);
			while (true) {
				String strLine = reader.readLine();
				if (strLine == null) {
					break;
				}
				_session.nextLine();
				if (strLine.length() == 0) {
					continue;
				}
				if (isLineComment(strLine)) {
					continue;
				}
				processLine(_session, !bFoundFirstLine, strLine);
				bFoundFirstLine = true;
			}
			result.setValid();
		} catch (IOException exc) {
			if (!result.isValid()) {
				result.caughtException(exc);
			}
		}
		_session = null;
		completed();
		return result;
	}
}
