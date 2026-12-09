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
package srojak.collate.impl;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Stream;

import srojak.collate.Collation;
import srojak.collate.CollationCatalog;
import srojak.collate.CollationComparisonRule;
import srojak.collate.CollationDefinition;
import srojak.collate.CollationDefinitionService;

/**
 * @author Stephen
 *
 */
public class CollationDefinitionServiceProvider
		implements CollationDefinitionService {
	private final CollationCatalog _catalog;
	
	public CollationDefinitionServiceProvider() {
		_catalog = new CollationCatalogStore();
		if (!_catalog.isReady()) {
			throw new IllegalStateException("catalog is not ready for use");
		}
	}

	@Override
	public Stream<Collation> allDefinedCollations() {
		List<Collation> list = _catalog.takeSnapshot();
		return list.stream();
	}

	@Override
	public boolean define(Collation collation) {
		Objects.requireNonNull(collation, "collation");
		_catalog.define(collation);
		return true;
	}

	@Override
	public Collation getCollationFor(CollationDefinition defnCollation) {
		Objects.requireNonNull(defnCollation, "defnCollation");
		return _catalog.get(defnCollation);
	}

	@Override
	public Collation getCollationFor(Locale locale, Charset charset, CollationComparisonRule ruleComparison) {
		Objects.requireNonNull(locale, "locale");
		Objects.requireNonNull(charset, "charset");
		Objects.requireNonNull(ruleComparison, "ruleComparison");
		CollationDefinition defnCollation = CollationDefinition.compose(locale, charset, ruleComparison);
		return _catalog.get(defnCollation);
	}
}
