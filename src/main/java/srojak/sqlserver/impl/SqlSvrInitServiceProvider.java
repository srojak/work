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
import srojak.sql.SQLCommon;
import srojak.sql.connect.ConnectionSource;
import srojak.sqlserver.collate.CollationNameStore;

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
}
