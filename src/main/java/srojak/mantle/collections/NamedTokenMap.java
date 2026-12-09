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
package srojak.mantle.collections;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

import srojak.core.CommonCollectionSize;

/**
 * @author Stephen
 *
 */
public interface NamedTokenMap
		extends CommonCollectionSize {

	Locale getLocale();
	Charset getCharset();
	boolean ContainsName(String strName);
	String get(String strName);
	Stream<String> allKeys();
	void forEach(BiConsumer<? super String, ? super String> action);
	boolean hasExtraTokens();
	int countExtraTokens();
	List<String> extraTokens();
}
