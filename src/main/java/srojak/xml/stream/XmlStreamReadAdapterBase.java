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
package srojak.xml.stream;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

import srojak.core.functional.IOSupplier;
import srojak.core.io.FileExistence;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCollector;
import srojak.core.observe.ObservationCollectorCore;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.activity.SingleActivity;
import srojak.core.result.XResult;
import srojak.core.result.XResultModifierFlags;
import srojak.core.result.XResultStatusCarrier;
import srojak.xml.stream.factories.XmlStreamInputFactory;

/**
 * @author Stephen
 *
 */
public abstract class XmlStreamReadAdapterBase 
		implements XResultModifierFlags, XmlStreamAdapter {
	private final XmlStreamInputFactory _factoryInput;

	protected static final ObservedActivity ACTIVITY_READ_STREAM = new SingleActivity("read stream");
	
	public XmlStreamReadAdapterBase(XmlStreamInputFactory factoryInput) {
		Objects.requireNonNull(factoryInput, "factoryInput");		
		_factoryInput = factoryInput;
	}
	
	protected abstract ObservationCollectorCore getObservationCollector();
	
	protected XMLStreamReader createStreamReader(ObservedActivity activity, InputStream streamIn) 
			throws XMLStreamException {
		return _factoryInput.createStreamReader(activity, streamIn);
	}
	
	protected abstract void readCore(InputStream streamIn, XResultStatusCarrier result);
	
	@Deprecated
	public XResult readStream(ObservedActivity activity, InputStream streamIn) {
		Objects.requireNonNull(activity, "activity");
		XResultStatusCarrier result = new XResultStatusCarrier(activity);
		readCore(streamIn, result);
		return result;
	}
	
	@Override
	public XResult openAndRead(ObservedActivity activity, boolean bPermissive, IOSupplier<InputStream> supplierStream) {
		Objects.requireNonNull(activity, "activity");
		Objects.requireNonNull(supplierStream, "supplierStream");
		XResultStatusCarrier result = new XResultStatusCarrier(activity);
		try (InputStream streamIn = supplierStream.get()) {
			readCore(streamIn, result);
		} catch (NoSuchFileException exc) {
			if (bPermissive) {
				// for example, a file that may not exist
				result.setValid();
				result.setModifierFlag(MOD_NO_FILE_TO_READ);
				return result;
			} else {
				result.caughtException(exc);
			}
		} catch (IOException exc) {
			if (result.isValid()) {
				// the exception must have been thrown on close
				result.setModifierFlag(MOD_EXCEPT_ON_CLOSE);
			} else {
				result.caughtException(exc);
			}
		}
		return result;
	}

	protected void openAndReadCore(Path pathFile, FileExistence exists, XResultStatusCarrier result) {
		try (InputStream streamIn = Files.newInputStream(pathFile, StandardOpenOption.READ)) {
			readCore(streamIn, result);
		} catch (NoSuchFileException exc) {
			if (exists.equals(FileExistence.MustExist)) {
				ObservationCollectorCore writer = getObservationCollector();
				writer.record(ObsLevel.ERROR, pathFile.getFileName() + " does not exist");
				result.caughtException(exc);
			} else {
				result.setValid();
				result.setModifierFlag(MOD_NO_FILE_TO_READ);
			}
		} catch (IOException exc) {
			if (result.isValid()) {
				// the exception must have been thrown on close
				result.setValid();
				result.setModifierFlag(MOD_EXCEPT_ON_CLOSE);
			} else {
				result.caughtException(exc);
			}
		}
	}
	
	@Deprecated
	public XResult readFrom(ObservedActivity activity, Path pathFile, FileExistence exists) {
		Objects.requireNonNull(activity, "activity");
		Objects.requireNonNull(pathFile, "pathFile");
		Objects.requireNonNull(exists, "exists");
		XResultStatusCarrier result = new XResultStatusCarrier(activity);
		openAndReadCore(pathFile, exists, result);
		return result;
	}

	@Deprecated
	public XResult readFrom(ObservedActivity activity, String strPath, FileExistence exists) {
		Objects.requireNonNull(activity, "activity");
		Objects.requireNonNull(strPath, "strPath");
		Objects.requireNonNull(exists, "exists");
		XResultStatusCarrier result = new XResultStatusCarrier(activity);
		Path pathFile = Path.of(strPath);
		openAndReadCore(pathFile, exists, result);
		return result;
	}

}
