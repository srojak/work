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
package srojak.numerics.nullable.text;

import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

import srojak.core.excepts.InvalidOperationException;
import srojak.numerics.NullableValue;

/**
 * @author Stephen
 *
 */
public abstract class AbstractNullableTemporalTextReader<N extends NullableValue> 
		extends AbstractNullableTextReader<N> {
	private final DateTimeFormatterSelector _selector;
	private DateTimeFormatter _formatter;

	/**
	 * 
	 */
	public AbstractNullableTemporalTextReader(DateTimeFormatterSelector selectFormatter) {
		Objects.requireNonNull(selectFormatter, "selectFormatter");
		_selector = selectFormatter;
		_formatter = null;
	}
	
	@Override
	public void prepare(Locale lcl, Charset charset) {
		super.prepare(lcl, charset);
		_formatter = _selector.select(lcl, charset);
		if (_formatter == null) {
			throw new InvalidOperationException(getClass().getSimpleName(), 
					"null formatter set by selector");
		}
	}

	protected ZonedDateTime parseAsZonedDateTime(String strInput) {
		Objects.requireNonNull(strInput, "strInput");
		if (_formatter == null) {
			throw new IllegalStateException("no formatter has been set");
		}
		return ZonedDateTime.parse(strInput, _formatter);
	}
	
	protected LocalDate parseAsLocalDate(String strInput) {
		Objects.requireNonNull(strInput, "strInput");
		if (_formatter == null) {
			throw new IllegalStateException("no formatter has been set");
		}
		return LocalDate.parse(strInput, _formatter);
	}
	
	protected OffsetDateTime parseAsOffsetDateTime(String strInput) {
		Objects.requireNonNull(strInput, "strInput");
		if (_formatter == null) {
			throw new IllegalStateException("no formatter has been set");
		}
		return OffsetDateTime.parse(strInput, _formatter);
	}
	
	@Override
	public void reset() {
		super.reset();
		if (!_flags.test(FLAGS_FIXED)) {
			_formatter = null;
		}
	}

}
