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
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.xml.sax.SAXException;

import srojak.core.field.SetOnceValue;
import srojak.core.io.ResourceStreamProvider;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.TraceLevel;
import srojak.core.observe.code.CodeValueMethods;
import srojak.core.result.XResult;
import srojak.core.result.XResultStatusCarrier;
import srojak.xml.stream.factories.XmlStreamParserFactory;
import srojak.xml.stream.parse.XmlStreamParser;

/**
 * @author Stephen
 *
 */
public abstract class XmlStreamContentAndSchemaReaderBase<P extends XmlStreamParser>
		extends XmlStreamContentReaderBase<P> {
	protected final SetOnceValue<Schema> _schema;
	private final SchemaFactory _factorySchema;

	/**
	 * @param factory
	 */
	public XmlStreamContentAndSchemaReaderBase(XmlStreamParserFactory<P> factory) {
		super(factory);
		_schema = new SetOnceValue<Schema>(SetOnceValue.DEFAULT);
		_factorySchema = SchemaFactory.newDefaultInstance();
	}
	
	public XmlStreamContentAndSchemaReaderBase(P parser) {
		super(parser);
		_schema = new SetOnceValue<Schema>(SetOnceValue.DEFAULT);
		_factorySchema = SchemaFactory.newDefaultInstance();
	}
	
	public XmlStreamContentAndSchemaReaderBase(Class<P> classParser) 
			throws NoSuchMethodException, SecurityException, InstantiationException, 
				IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		super(classParser);
		_schema = new SetOnceValue<Schema>(SetOnceValue.DEFAULT);
		_factorySchema = SchemaFactory.newDefaultInstance();
	}
	
	protected void readSchemaCore(XResultStatusCarrier result, InputStream streamIn) {
		Schema schema;
		try {
			schema = _factorySchema.newSchema(new StreamSource(streamIn));
			_schema.set(schema);
			result.setValid();
		} catch (SAXException exc) {
			result.caughtException(exc);
		}
	}
	
	protected XResult readSchemaFrom(ObservedActivity activityGetSchema, ResourceStreamProvider resource) {
		Objects.requireNonNull(activityGetSchema, "activityGetSchema");
		Objects.requireNonNull(resource, "resource");
		_collectObs.traceEnterObject(TraceLevel.HIGH, this, "resource = " + resource.getResourceName());
		XResultStatusCarrier result = new XResultStatusCarrier(activityGetSchema);
		_collectObs.record(ObsLevel.DETAIL, "reading schema from resource " + resource.getResourceName());
		try (InputStream streamIn = resource.getResourceStream()) {
			readSchemaCore(result, streamIn);
		} catch (IOException exc) {
			if (result.isValid()) {
				// the exception must have been thrown on close
				result.setModifierFlag(MOD_EXCEPT_ON_CLOSE);
			} else {
				result.caughtException(exc);
			}
		}
		_collectObs.traceReturnObjectValue(TraceLevel.HIGH, this,
				CodeValueMethods.captureObject(CodeValueMethods.NAME_RETURN, result));
		return result;
	}
	
	protected XResult readSchemaFrom(ObservedActivity activityGetSchema, Path pathFile) {
		Objects.requireNonNull(activityGetSchema, "activityGetSchema");
		Objects.requireNonNull(pathFile, "pathFile");
		_collectObs.traceEnterObject(TraceLevel.HIGH, this, "path = " + pathFile);
		XResultStatusCarrier result = new XResultStatusCarrier(activityGetSchema);
		_collectObs.record(ObsLevel.DETAIL, "reading schema from file " + pathFile);
		try (InputStream streamIn = Files.newInputStream(pathFile, StandardOpenOption.READ)) {
			readSchemaCore(result, streamIn);
		} catch (NoSuchFileException exc) {
			result.caughtException(exc);
		} catch (IOException exc) {
			if (result.isValid()) {
				// the exception must have been thrown on close
				result.setModifierFlag(MOD_EXCEPT_ON_CLOSE);
			} else {
				result.caughtException(exc);
			}
		}
		_collectObs.traceReturnObjectValue(TraceLevel.HIGH, this,
				CodeValueMethods.captureObject(CodeValueMethods.NAME_RETURN, result));
		return result;
	}
	
	protected abstract XResult tryLoadSchema();
}
