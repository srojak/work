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
package srojak.sql;

import java.sql.ResultSet;
import java.time.ZoneId;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import srojak.sql.query.SQLDialect;
import srojak.sql.query.SQLDialectS92;

/**
 * @author Stephen
 *
 * Common methods for SQL database access
 */
public class SQLCommon {
	
	private static ZoneId _zoneServer = ZoneId.systemDefault();
	private static Pattern _patternIdentifier
			= Pattern.compile("^[A-Za-z_][A-Za-z_0-9$]*$");
	private static Set<String> _setReservedWords
			= new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
	private static int[] _concurrencyValues;
	private static SQLDialect _dialect = new SQLDialectS92();
	
	static {
		_concurrencyValues = new int[] {
			ResultSet.CONCUR_READ_ONLY,
			ResultSet.CONCUR_UPDATABLE
		};
	}

	/**
	 * Prepare the code base for interpretation of JDBC results.
	 */
	public static void makeReady() {
		
		throw new UnsupportedOperationException("use the initializers");
		
	}
	
	public static boolean isValidIdentifier(String strIdent) {
		Objects.requireNonNull(strIdent, "strIdent");
		Matcher matcher = _patternIdentifier.matcher(strIdent);
		return matcher.matches();
	}
	
	public static int countReservedWords() {
		return _setReservedWords.size();
	}
	
	public static boolean isWordReserved(String strWord) {
		return _setReservedWords.contains(strWord);
	}
	
	public static void addReservedWord(String strWord) {
		Objects.requireNonNull(strWord, "strWord");
		if (strWord.isBlank()) {
			throw new IllegalArgumentException("strWord is blank");
		}
		_setReservedWords.add(strWord);
	}
	
	public static void importReservedWordSet(Set<String> setWords) {
		Objects.requireNonNull(setWords, "setWords");
		_setReservedWords.addAll(setWords);
	}
	
	public static void validateIdentifier(String strIdent) {
		Objects.requireNonNull(strIdent, "strIdent");
		if (strIdent.isBlank()) {
			throw new IllegalArgumentException("strIdent is blank");
		}
		if (!SQLCommon.isValidIdentifier(strIdent)) {
			throw new InvalidSQLIdentifierException(strIdent, "is not a valid identifier");
		}
		if (SQLCommon.isWordReserved(strIdent)) {
			throw new InvalidSQLIdentifierException(strIdent, "is a reserved word");
		}
	}
	
	public static void validateConcurrency(int concurrency) {
		for (int v : _concurrencyValues) {
			if (concurrency == v) {
				return;
			}
		}
		throw new IllegalArgumentException("invalid concurrency");
	}
	
	/**
	 * Get the current value of the implied time zone for the server.
	 * @return The {@code ZoneId} for server date and time data.
	 */
	public static ZoneId getServerZone() {
		return _zoneServer;
	}
	
	/**
	 * Set the value of the implied time zone for the server.
	 * @param idZone The {@code ZoneId} to infer for server date and time data.
	 */
	public static void setServerZone(ZoneId idZone) {
		Objects.requireNonNull(idZone);
		_zoneServer = idZone;
	}
	
	public static SQLDialect getPreferredDialect() {
		return _dialect;
	}
	
	public static void setPreferredDialect(SQLDialect dialect) {
		Objects.requireNonNull(dialect);
		_dialect = dialect;
	}
}
