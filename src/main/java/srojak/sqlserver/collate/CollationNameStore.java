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
package srojak.sqlserver.collate;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import srojak.collate.Collation;
import srojak.collate.CollationCatalog;
import srojak.collate.CollationDefinition;
import srojak.collate.CollationWithAttribs;
import srojak.collate.cmprule.CollationComparisonRuleKey;
import srojak.collate.names.CollationLongName;
import srojak.collate.names.CollationLongNameDictionary;

/**
 * @author Stephen
 *
 * @see https://learn.microsoft.com/en-us/sql/relational-databases/collations/collation-and-unicode-support
 */
public class CollationNameStore {
	
	private static final CollationLongNameDictionary _dictionary
		= new CollationLongNameDictionary();

	/**
	 * 
	 */
	public CollationNameStore() {
		
	}
	
	public CollationWithAttribs get(CollationLongName name) {
		return _dictionary.get(name);
	}

	public void initialLoad() {
		// I don't want static initialization because of the mess it makes
		// if it throws an exception.
		if (_dictionary.isEmpty()) {
			CollationCatalog catalog = CollationCatalog.instance();
			
			Collation collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.BIN));
			_dictionary.define(CollationLongName.name("Latin1_General_BIN"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_100_BIN"), collation, 1);
			
			collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.CDPT));
			_dictionary.define(CollationLongName.name("Latin1_General_BIN2"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_100_BIN2"), collation, 1);
			
			collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.CI_AI));
			_dictionary.define(CollationLongName.name("Latin1_General_CI_AI"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_CI_AI_WS"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_CI_AI_KS_WS"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CI_AI"), collation, 1);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CI_AI_WS"), collation, 1);
			
			collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.CI_AS));
			_dictionary.define(CollationLongName.name("Latin1_General_CI_AS"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_CI_AS_WS"), collation);
			// see sys.objects.type
			_dictionary.define(CollationLongName.name("Latin1_General_CI_AS_KS_WS"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CI_AS"), collation, 1);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CI_AS_WS"), collation, 1);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CI_AS_KS_WS"), collation, 1);
			
			collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.CS_AS));
			_dictionary.define(CollationLongName.name("Latin1_General_CS_AS"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_CS_AS_WS"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_CS_AS_KS_WS"), collation);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CS_AS_SC"), collation, 1);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CS_AS_WS_SC"), collation, 1);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CS_AS_KS_WS_SC"), collation, 1);
			// there is no collator that implements CS_AI
			_dictionary.define(CollationLongName.name("Latin1_General_CS_AI"), collation, 5);
			_dictionary.define(CollationLongName.name("Latin1_General_CS_AI_WS"), collation, 5);
			_dictionary.define(CollationLongName.name("Latin1_General_CS_AI_KS_WS"), collation, 5);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CS_AI_SC"), collation, 6);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CS_AI_WS_SC"), collation, 6);
			_dictionary.define(CollationLongName.name("Latin1_General_100_CS_AI_KS_WS_SC"), collation, 1);
			
			collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.SQL_CPG_CI_AI));
			_dictionary.define(CollationLongName.name("SQL_Latin1_General_CP1_CI_AI"), collation);
			
			collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.SQL_CPG_CI_AS));
			_dictionary.define(CollationLongName.name("SQL_Latin1_General_CP1_CI_AS"), collation);
			
			collation = catalog.get(CollationDefinition.compose(Locale.ENGLISH,
					StandardCharsets.ISO_8859_1, CollationComparisonRuleKey.SQL_CPG_CS_AS));
			_dictionary.define(CollationLongName.name("SQL_Latin1_General_CP1_CS_AS"), collation);
		}
	}
}
