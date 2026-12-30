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
package srojak.sql.impl;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import srojak.core.excepts.InitializationCheckedException;
import srojak.core.faults.ExceptionFormatter;
import srojak.core.faults.FaultMethods;
import srojak.core.modules.AbstractModuleInitServiceProvider;
import srojak.numerics.nullable.NullableBoolean;
import srojak.numerics.nullable.NullableDate;
import srojak.numerics.nullable.NullableDateTime;
import srojak.numerics.nullable.NullableDecimal;
import srojak.numerics.nullable.NullableDouble;
import srojak.numerics.nullable.NullableDuration;
import srojak.numerics.nullable.NullableFloat;
import srojak.numerics.nullable.NullableInt;
import srojak.numerics.nullable.NullableLong;
import srojak.numerics.nullable.NullableSmallint;
import srojak.numerics.nullable.NullableTinyint;
import srojak.numerics.nullable.NullableUUID;
import srojak.sql.NullableCollatedString;
import srojak.sql.NullableXML;
import srojak.sql.SQLCommon;
import srojak.sql.elements.SQLDataType;
import srojak.sql.elements.SQLDataTypeDefn;
import srojak.sql.elements.SQLDataTypeTable;

/**
 * @author Stephen
 *
 */
public class SqlInitServiceProvider 
		extends AbstractModuleInitServiceProvider {

	/**
	 * 
	 */
	public SqlInitServiceProvider() {
		super();
	}

	@Override
	protected void init() throws InitializationCheckedException {
		ExceptionFormatter formatter = new SqlExceptionFormatter();
		FaultMethods.useFormatter(formatter);
		
		// load the SQL-92 reserved words
		SQLCommon.importReservedWordSet(createReservedWordSet());
		
		loadDataTypes();
	}

	private Set<String> createReservedWordSet() {
		// source: https://www.contrib.andrew.cmu.edu/~shadow/sql/sql1992.txt
		Set<String> setWords
			= new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
		
		setWords.addAll(List.of(
	       "ABSOLUTE", "ACTION", "ADD", "ALL", "ALLOCATE", "ALTER", "AND"
          , "ANY", "ARE", "AS", "ASC", "ASSERTION", "AT", "AUTHORIZATION", "AVG"
          , "BEGIN", "BETWEEN", "BIT", "BIT_LENGTH", "BOTH", "BY"
          , "CASCADE", "CASCADED", "CASE", "CAST", "CATALOG", "CHAR", "CHARACTER", "CHAR_LENGTH",
          "CHARACTER_LENGTH", "CHECK", "CLOSE", "COALESCE", "COLLATE", "COLLATION"));

		setWords.addAll(List.of(
          "COLUMN", "COMMIT", "CONNECT", "CONNECTION", "CONSTRAINT"
          , "CONSTRAINTS", "CONTINUE"
          , "CONVERT", "CORRESPONDING", "COUNT", "CREATE", "CROSS", "CURRENT"
          , "CURRENT_DATE", "CURRENT_TIME", "CURRENT_TIMESTAMP", "CURRENT_USER", "CURSOR"
          , "DATE", "DAY", "DEALLOCATE", "DEC", "DECIMAL", "DECLARE", "DEFAULT", "DEFERRABLE"));

		setWords.addAll(List.of(
         "DEFERRED", "DELETE", "DESC", "DESCRIBE", "DESCRIPTOR", "DIAGNOSTICS"
          , "DISCONNECT", "DISTINCT", "DOMAIN", "DOUBLE", "DROP"
          , "ELSE", "END", "END-EXEC", "ESCAPE", "EXCEPT", "EXCEPTION"
          , "EXEC", "EXECUTE", "EXISTS", "EXTERNAL", "EXTRACT"
          , "FALSE", "FETCH", "FIRST", "FLOAT", "FOR", "FOREIGN", "FOUND", "FROM", "FULL"));

		setWords.addAll(List.of(
          "GET", "GLOBAL", "GO", "GOTO", "GRANT", "GROUP",
          "HAVING", "HOUR", "IDENTITY", "IMMEDIATE", "IN", "INDEX",
          "INDICATOR", "INITIALLY", "INNER", "INPUT"
          , "INSENSITIVE", "INSERT", "INT", "INTEGER", "INTERSECT", "INTERVAL", "INTO", "IS"
          , "ISOLATION", "JOIN", "KEY"
          , "LANGUAGE", "LAST", "LEADING", "LEFT", "LEVEL", "LIKE", "LOCAL", "LOWER"));

		setWords.addAll(List.of(
          "MATCH", "MAX", "MIN", "MINUTE", "MODULE", "MONTH"
          , "NAMES", "NATIONAL", "NATURAL", "NCHAR", "NEXT", "NO", "NOT", "NULL"
          , "NULLIF", "NUMERIC"
          , "OCTET_LENGTH", "OF", "ON", "ONLY", "OPEN", "OPTION", "OR"
          , "ORDER", "OUTER", "OUTPUT", "OVERLAPS" ));
           
		setWords.addAll(List.of(
          "PAD", "PARTIAL", "POSITION", "PRECISION", "PREPARE", "PRESERVE", "PRIMARY"
          , "PRIOR", "PRIVILEGES", "PROCEDURE", "PUBLIC"
          , "READ", "REAL", "REFERENCES", "RELATIVE", "RESTRICT", "REVOKE", "RIGHT"
          , "ROLLBACK", "ROWS"
          , "SCHEMA", "SCROLL", "SECOND", "SECTION", "SELECT", "SESSION", "SESSION_USER", "SET"
          , "SIZE", "SMALLINT", "SOME", "SPACE", "SQL", "SQLCODE", "SQLERROR", "SQLSTATE" ));

		setWords.addAll(List.of(
          "SUBSTRING", "SUM", "SYSTEM_USER"
          , "TABLE", "TEMPORARY", "THEN", "TIME", "TIMESTAMP", "TIMEZONE_HOUR", "TIMEZONE_MINUTE"
          , "TO", "TRAILING", "TRANSACTION", "TRANSLATE", "TRANSLATION", "TRIM", "TRUE"
          , "UNION", "UNIQUE", "UNKNOWN", "UPDATE", "UPPER", "USAGE", "USER", "USING"
          , "VALUE", "VALUES", "VARCHAR", "VARYING", "VIEW"
          , "WHEN", "WHENEVER", "WHERE", "WITH", "WORK", "WRITE", "YEAR", "ZONE" ));
		
		return setWords;
	}
	
	private void loadDataTypes() {
		SQLDataType[] commonDataTypes = {
			new SQLDataTypeDefn(java.sql.Types.BIT, "BIT",				NullableBoolean.class),
			new SQLDataTypeDefn(java.sql.Types.TINYINT, "TINYINT",		NullableTinyint.class),
			new SQLDataTypeDefn(java.sql.Types.SMALLINT, "SMALLINT",	NullableSmallint.class),
			new SQLDataTypeDefn(java.sql.Types.INTEGER, "INTEGER",		NullableInt.class),
			new SQLDataTypeDefn(java.sql.Types.BIGINT, "BIGINT",		NullableLong.class),
			new SQLDataTypeDefn(java.sql.Types.FLOAT, "FLOAT",			NullableDouble.class),
			new SQLDataTypeDefn(java.sql.Types.REAL, "REAL",			NullableFloat.class),
			new SQLDataTypeDefn(java.sql.Types.DOUBLE, "DOUBLE",		NullableDouble.class),
			new SQLDataTypeDefn(java.sql.Types.NUMERIC, "NUMERIC",		NullableDecimal.class),
			new SQLDataTypeDefn(java.sql.Types.DECIMAL, "DECIMAL",		NullableDecimal.class),
			new SQLDataTypeDefn(java.sql.Types.CHAR, "CHAR",			NullableCollatedString.class),
			new SQLDataTypeDefn(java.sql.Types.VARCHAR, "VARCHAR",		NullableCollatedString.class),
			new SQLDataTypeDefn(java.sql.Types.LONGVARCHAR, "LONGVARCHAR", 
					NullableCollatedString.class),
			new SQLDataTypeDefn(java.sql.Types.DATE, "DATE", 			NullableDate.class),
			new SQLDataTypeDefn(java.sql.Types.TIME, "TIME", 			NullableDuration.class),
			new SQLDataTypeDefn(java.sql.Types.TIMESTAMP, "TIMESTAMP", 	NullableDateTime.class),
			new SQLDataTypeDefn(java.sql.Types.BINARY, "BINARY", null),
			new SQLDataTypeDefn(java.sql.Types.VARBINARY, "VARBINARY", null),
			new SQLDataTypeDefn(java.sql.Types.LONGVARBINARY, "LONGVARBINARY", null),
			new SQLDataTypeDefn(java.sql.Types.NULL, "null", null),
			new SQLDataTypeDefn(java.sql.Types.OTHER, "OTHER", null),
			new SQLDataTypeDefn(java.sql.Types.JAVA_OBJECT, "JAVA_OBJECT", null),
			new SQLDataTypeDefn(java.sql.Types.DISTINCT, "DISTINCT", null),
			new SQLDataTypeDefn(java.sql.Types.STRUCT, "STRUCT", null),
			new SQLDataTypeDefn(java.sql.Types.ARRAY, "ARRAY", null),
			new SQLDataTypeDefn(java.sql.Types.BLOB, "BLOB", null),
			new SQLDataTypeDefn(java.sql.Types.CLOB, "CLOB", null),
			new SQLDataTypeDefn(java.sql.Types.REF, "REF", null),
			new SQLDataTypeDefn(java.sql.Types.DATALINK, "DATALINK", null),
			new SQLDataTypeDefn(java.sql.Types.BOOLEAN, "BOOLEAN", null),
			new SQLDataTypeDefn(java.sql.Types.ROWID, "ROWID", 			NullableUUID.class),
			new SQLDataTypeDefn(java.sql.Types.NCHAR, "NCHAR", 			NullableCollatedString.class),
			new SQLDataTypeDefn(java.sql.Types.NVARCHAR, "NVARCHAR", 	NullableCollatedString.class),
			new SQLDataTypeDefn(java.sql.Types.LONGNVARCHAR, "LONGNVARCHAR", 
					NullableCollatedString.class),
			new SQLDataTypeDefn(java.sql.Types.NCLOB, "NCLOB", null),
			new SQLDataTypeDefn(java.sql.Types.SQLXML, "SQLXML", 		NullableXML.class),
			new SQLDataTypeDefn(java.sql.Types.REF_CURSOR, "REF_CURSOR", null),
			new SQLDataTypeDefn(java.sql.Types.TIME_WITH_TIMEZONE, "TIME_WITH_TIMEZONE", null),
			new SQLDataTypeDefn(java.sql.Types.TIMESTAMP_WITH_TIMEZONE, "TIMESTAMP_WITH_TIMEZONE", null),
		};
		
		for (SQLDataType dt : commonDataTypes) {
			SQLDataTypeTable.define(dt);
		}
	}
}
