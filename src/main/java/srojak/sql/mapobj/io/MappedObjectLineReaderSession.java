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
package srojak.sql.mapobj.io;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;

import srojak.core.excepts.InitializationRuntimeException;
import srojak.core.excepts.TokenParseException;
import srojak.core.field.SetOnceValue;
import srojak.mantle.collections.NamedTokenMap;
import srojak.mantle.io.FileReaderSessionInfo;
import srojak.mantle.io.sessions.AbstractFileMappedLineReaderSession;
import srojak.mantle.io.sessions.FileLineColumnProvider;
import srojak.numerics.nullable.text.NamedNullableTextReader;
import srojak.sql.mapobj.MappedObject;
import srojak.sql.mapobj.MappedObjectFactory;
import srojak.sql.mapobj.parse.MappedObjectParseDescriptor;
import srojak.sql.mapobj.parse.ParseOptions;

/**
 * @author Stephen Rojak
 *
 */
public class MappedObjectLineReaderSession<M extends MappedObject>
		extends AbstractFileMappedLineReaderSession {
	private final MappedObjectFactory<M> _factory;
	private final List<M> _listData;
	private final SetOnceValue<MappedObjectParseDescriptor> _parser;
	private Consumer<M> _postProc;

	/**
	 * @param providerColumns
	 */
	public MappedObjectLineReaderSession(MappedObjectFactory<M> factory,
			FileLineColumnProvider providerColumns, List<M> listData) {
		super(providerColumns);
		Objects.requireNonNull(factory, "factory");
		Objects.requireNonNull(listData, "listData");
		_factory = factory;
		_parser = new SetOnceValue<MappedObjectParseDescriptor>(SetOnceValue.DEFAULT);
		_listData = listData;
		_postProc = m -> { };
	}
	
	public void assignParser(MappedObjectParseDescriptor parser) {
		_parser.set(parser);
	}
	
	public void createParser(List<NamedNullableTextReader> listOverrides,
			ParseOptions ... options) {
		_parser.set(_factory.createParser(listOverrides, options));
	}
	
	public void setPostProcessor(Consumer<M> postProcessor) {
		Objects.requireNonNull(postProcessor, "postProcessor");
		_postProc = postProcessor;
	}

	@Override
	public void start(Locale lcl, Charset charset) {
		if (_parser.isEmpty()) {
			throw new InitializationRuntimeException(getClass(), "no parser");
		}
		super.start(lcl, charset);
		_parser.get().prepareAll(lcl, charset);
	}

	@Override
	protected void processLine(FileReaderSessionInfo infoSession, NamedTokenMap mapTokens) 
			throws TokenParseException {
		M obj = _factory.createInstanceAndPopulateFrom(_parser.get(), mapTokens);
		_postProc.accept(obj);
		_listData.add(obj);
	}
}
