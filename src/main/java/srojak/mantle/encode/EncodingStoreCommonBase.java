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
package srojak.mantle.encode;

import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

import srojak.core.GlobalFormats;
import srojak.core.containers.AbstractNameKeyedIgnCase;
import srojak.core.logic.FlagsInt;
import srojak.core.logic.FlagsIntTest;
import srojak.numerics.nullable.encode.EncodingFileStrings;
import srojak.numerics.nullable.encode.EncodingStore;

/**
 * @author Stephen Rojak
 *
 */
public abstract class EncodingStoreCommonBase
		extends AbstractNameKeyedIgnCase
		implements EncodingStore, EncodingFileStrings {
	protected final FlagsInt _flags;
	private final String _strSource;
	private LocalDateTime _ldtLastChanged;
	
	/**
	 * @param strName
	 */
	protected EncodingStoreCommonBase(String strName, String strSource) {
		super(strName);
		Objects.requireNonNull(strSource, "strSource");
		if (strSource.isBlank()) {
			throw new IllegalArgumentException("strSource is blank");
		}
		_flags = new FlagsInt();
		_strSource = strSource;
		_ldtLastChanged = LocalDate.EPOCH.atStartOfDay();
	}

	@Override
	public FlagsIntTest flags() {
		return _flags;
	}

	@Override
	public String source() {
		return _strSource;
	}

	@Override
	public LocalDateTime lastChanged() {
		return _ldtLastChanged;
	}

	void setLastChanged(LocalDateTime ldtValue) {
		Objects.requireNonNull(ldtValue, "ldtValue");
		_ldtLastChanged = ldtValue;
	}
	
	protected abstract void writeOwnContent(PrintWriter writer);

	@Override
	public void writeSelfTo(PrintWriter writer) {
		Objects.requireNonNull(writer, "writer");
		LocalDateTime ldtNow = LocalDateTime.now();
		writer.print("# created ");
		writer.println(GlobalFormats.FORMAT_DATE_TIME_STAMP.format(ldtNow));
		writer.println("$" + STR_NAME + " " + getName());
		writer.println("$" + STR_SOURCE + " " + _strSource);
		writer.println("$" + STR_STORE_TYPE + " " + getClass().getName());
		writer.println("$" + STR_AS_OF + " " + _ldtLastChanged.toString());
		writeOwnContent(writer);
		writer.println("$" + STR_END);
	}
}
