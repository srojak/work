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
package srojak.sqlserver.impl;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import com.microsoft.sqlserver.jdbc.ISQLServerConnection;

import srojak.core.excepts.InitializationCheckedException;
import srojak.core.keys.InterfaceKey;
import srojak.core.modules.AbstractModuleInitServiceProvider;
import srojak.core.modules.ModuleName;
import srojak.numerics.nullable.NullableDateTime;
import srojak.numerics.nullable.NullableDateTimeOffset;
import srojak.numerics.nullable.NullableDecimal;
import srojak.numerics.nullable.NullableUUID;
import srojak.sql.SQLCommon;
import srojak.sql.connect.ConnectionSource;
import srojak.sql.elements.SQLDataType;
import srojak.sql.elements.SQLDataTypeDefn;
import srojak.sql.elements.SQLDataTypeTable;
import srojak.sqlserver.collate.CollationNameStore;
import srojak.sqlserver.data.SqlGeography;
import srojak.sqlserver.data.SqlGeometry;
import srojak.sqlserver.data.SqlVariant;

/**
 * @author Stephen
 *
 */
public class SqlSvrInitServiceProvider 
		extends AbstractModuleInitServiceProvider {

	/**
	 * 
	 */
	public SqlSvrInitServiceProvider() {
		super();
		setDependencies(ModuleName.module("srojak.collate"));
	}

	@Override
	protected void init() throws InitializationCheckedException {
		CollationNameStore store = new CollationNameStore();
		store.initialLoad();

		SQLCommon.importReservedWordSet(createReservedWordSet());
		
		InterfaceKey keyConnect = new InterfaceKey(ISQLServerConnection.class);
		ConnectionSource.registerImplementation(keyConnect, 
				c -> new SQLServerConnectionFacade(c));
		
		loadDataTypes();
	}

	private Set<String> createReservedWordSet() {
		Set<String> setWords
				= new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
		// T-SQL reserved words beyond SQL-92
		
		setWords.addAll(List.of(
			"BACKUP", "BREAK", "BROWSE", "BULK", "CHECKPOINT", "CLUSTERED", "COMPUTE", "CONTAINS", "CONTAINSTABLE", 
			"DATABASE", "DBCC", "DENY", "DISK", "DISTRIBUTED", "DUMP"));
		
		setWords.addAll(List.of(
			"ERRLVL", "EXIT", "FILE", "FILLFACTOR", "FREETEXT", "FREETEXTTABLE", "FUNCTION", "HOLDLOCK", "IDENTITYCOL", 
			"IDENTITY_INSERT", "IF", "KILL", "LINENO", "LOAD", "MERGE"));
		
		setWords.addAll(List.of(
			"NOCHECK", "NONCLUSTERED", "OFF", "OFFSETS", "OPENDATASOURCE", "OPENQUERY", "OPENROWSET", "OPENXML", "OVER", 
			"PERCENT", "PIVOT", "PLAN", "PRINT", "PROC", "RAISERROR", "READTEXT", "RECONFIGURE", "REPLICATION", 
			"RESTORE", "RETURN", "REVERT", "ROWCOUNT", "ROWGUIDCOL", "RULE"));
		
		setWords.addAll(List.of(
			"SAVE", "SECURITYAUDIT", "SEMANTICKEYPHRASETABLE", "SEMANTICSIMILARITYDETAILSTABLE", "SEMANTICSIMILARITYTABLE", 
			"SETUSER", "SHUTDOWN", "STATISTICS", "TABLESAMPLE", "TEXTSIZE", "TOP", "TRAN", "TRIGGER", "TRUNCATE", 
			"TRY_CONVERT", "TSEQUAL", "UNPIVOT", "UPDATETEXT", "USE", "WAITFOR", "WHILE", "WITHIN GROUP", "WRITETEXT"));	
		
		return setWords;
	}
	
	private void loadDataTypes() {
		SQLDataType[] vendorDataTypes = {
				new SQLDataTypeDefn(microsoft.sql.Types.DATETIMEOFFSET, "DATETIMEOFFSET", 
						NullableDateTimeOffset.class),
				new SQLDataTypeDefn(microsoft.sql.Types.STRUCTURED, "STRUCTURED", null),
				new SQLDataTypeDefn(microsoft.sql.Types.DATETIME, "DATETIME", 			NullableDateTime.class),
				new SQLDataTypeDefn(microsoft.sql.Types.SMALLDATETIME, "SMALLDATETIME", NullableDateTime.class),
				new SQLDataTypeDefn(microsoft.sql.Types.MONEY, "MONEY", 				NullableDecimal.class),
				new SQLDataTypeDefn(microsoft.sql.Types.SMALLMONEY, "SMALLMONEY", 		NullableDecimal.class),
				new SQLDataTypeDefn(microsoft.sql.Types.GUID, "GUID", 					NullableUUID.class),
				new SQLDataTypeDefn(microsoft.sql.Types.SQL_VARIANT, "SQL_VARIANT", 	SqlVariant.class),
				new SQLDataTypeDefn(microsoft.sql.Types.GEOMETRY, "GEOMETRY", 			SqlGeometry.class),
				new SQLDataTypeDefn(microsoft.sql.Types.GEOGRAPHY, "GEOGRAPHY", 		SqlGeography.class),
				new SQLDataTypeDefn(microsoft.sql.Types.VECTOR, "VECTOR", null),
				new SQLDataTypeDefn(microsoft.sql.Types.JSON, "JSON", null)
		};
		
		for (SQLDataType dt : vendorDataTypes) {
			SQLDataTypeTable.define(dt);
		}
	}
}
