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

import java.util.List;
import java.util.Objects;

import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCommonCollector;
import srojak.xml.stream.errors.XmlStreamParseErrorDescr;

/**
 * @author Stephen
 *
 */
public class XmlStreamParsing {

	public static void analyzeParseErrors(ObservationCommonCollector collector, ObsLevel level, CollectsStreamParseErrors sourceErrors) {
		Objects.requireNonNull(collector, "collector");
		Objects.requireNonNull(level, "level");
		Objects.requireNonNull(sourceErrors, "sourceErrors");
		List<XmlStreamParseErrorDescr> listErrors = sourceErrors.getParseErrors();
		collector.observe(level, cb -> {
			cb.appendContent("found ").appendContent(listErrors.size()).appendContent(" parse errors");
			for(XmlStreamParseErrorDescr error : listErrors) {
				cb.appendContent("\n  ");
				cb.appendContent(error);
			}
		});
		
	}
}
