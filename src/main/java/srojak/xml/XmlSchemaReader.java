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
package srojak.xml;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.xml.sax.SAXException;

import srojak.core.functional.IOSupplier;
import srojak.core.io.ResourceStreamProvider;
import srojak.core.observe.ObservedActivity;
import srojak.core.result.XResultCarrierOf;
import srojak.core.result.XResultOf;

/**
 * @author Stephen
 *
 */
public class XmlSchemaReader {
	private final SchemaFactory _factory;

	/**
	 * 
	 */
	public XmlSchemaReader() {
		_factory = SchemaFactory.newDefaultInstance();
	}

	public Schema readSchema(StreamSource source) 
			throws SAXException {
		return _factory.newSchema(source);
	}
	

	public Schema readSchemaFrom(IOSupplier<InputStream> source) 
			throws IOException, SAXException {
		Objects.requireNonNull(source, "source");
		Schema schema = null;
		try (InputStream streamIn = source.get()) {
			schema = _factory.newSchema(new StreamSource(streamIn));
		} catch (IOException exc) {
			if (schema == null) {
				throw exc;
			}
		}
		return schema;
	}
	
	public XResultOf<Schema> tryReadSchemaFrom(IOSupplier<InputStream> source) {
		Objects.requireNonNull(source, "source");
		XResultCarrierOf<Schema> result = new XResultCarrierOf<Schema>(ObservedActivity.READ_SCHEMA);
		try (InputStream streamIn = source.get()) {
			Schema schema = _factory.newSchema(new StreamSource(streamIn));
			result.setResult(schema);
		} catch (IOException exc) {
			result.caughtThrowable(exc);
		} catch (SAXException exc) {
			result.caughtThrowable(exc);
		}
		return result;
	}
	
	public XResultOf<Schema> tryReadSchemaFrom(ResourceStreamProvider resource) {
		Objects.requireNonNull(resource, "source");
		return tryReadSchemaFrom(() -> resource.getResourceStream());
	}
	
	public XResultOf<Schema> tryReadSchemaFrom(Path pathFile) {
		Objects.requireNonNull(pathFile, "pathFile");
		return tryReadSchemaFrom(() -> Files.newInputStream(pathFile, StandardOpenOption.READ));	
	}
	
	public XResultOf<Schema> tryReadSchemaText(String strSchema) {
		Objects.requireNonNull(strSchema, "strSchema");
		XResultCarrierOf<Schema> result = new XResultCarrierOf<Schema>(ObservedActivity.READ_SCHEMA);
		SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
		StringReader reader = new StringReader(strSchema);
		try {
			Schema schema = factory.newSchema(new StreamSource(reader));
			result.setResult(schema);
		} catch (SAXException exc) {
			result.caughtThrowable(exc);
		}
		return result;
	}
}
