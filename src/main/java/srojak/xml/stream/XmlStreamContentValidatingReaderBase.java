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

import srojak.core.observe.ObsLevel;
import srojak.core.result.XResult;
import srojak.core.result.XResultStatusCarrier;
import srojak.xml.stream.factories.XmlStreamInputFactory;
import srojak.xml.stream.factories.XmlStreamParserFactory;
import srojak.xml.stream.parse.XmlStreamParser;

/**
 * @author Stephen
 *
 */
public abstract class XmlStreamContentValidatingReaderBase<P extends XmlStreamParser> 
		extends XmlStreamContentAndSchemaReaderBase<P> {

	/**
	 * @param parser
	 */
	public XmlStreamContentValidatingReaderBase(XmlStreamParserFactory<P> factory) {
		super(factory);
		super.setValidating(true);
	}
	
	public XmlStreamContentValidatingReaderBase(P parser) {
		super(parser);
		super.setValidating(true);
	}

	@Override
	protected XmlStreamAdapter createAdapter(XmlStreamInputFactory factoryInput, XResultStatusCarrier resultCreate) {
		// check for schema
		if (_schema.isEmpty()) {
			XResult resultSchema = tryLoadSchema();
			resultCreate.copyFrom(resultSchema);
			if (!resultSchema.isValid()) {
				_collectObs.record(ObsLevel.ERROR, "failed to load schema");
				return null;
			}
		} else {
			resultCreate.setValid();
			resultCreate.setModifierFlag(MOD_NO_ACTION_REQD);
		}
		return new XmlStreamValidatingReadAdapter(factoryInput, _schema.get(), _parser);
	}
	
	public XResult loadSchema() {
		return tryLoadSchema();
	}
}
