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
package srojak.mantle.text;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * @author Stephen Rojak
 *
 */
public class CharsetRules {

	
	private static List<Charset> _listCommonCharsets
			= List.of(StandardCharsets.US_ASCII,
					StandardCharsets.UTF_8,
					StandardCharsets.UTF_16,
					StandardCharsets.ISO_8859_1);	// Latin-1
	
	public static boolean canCharsetBeSimplyCopied(Charset cs) {
		return _listCommonCharsets.stream().anyMatch(c -> c.equals(cs));		
	}
}
