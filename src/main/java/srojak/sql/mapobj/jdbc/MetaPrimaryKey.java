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
package srojak.sql.mapobj.jdbc;

import java.sql.DatabaseMetaData;

import srojak.numerics.nullable.NullableSmallint;
import srojak.sql.NullableCollatedString;
import srojak.sql.mapobj.AbstractMappedObjectTyped;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.NonQuerySource;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseCollation;

/**
 * @author Stephen Rojak
 *
 * @see DatabaseMetaData#getPrimaryKeys(String, String, String)
 */
@NonQuerySource
public class MetaPrimaryKey 
		extends AbstractMappedObjectTyped<MetaPrimaryKey> {
	
	@TextColumnSource(name = "TABLE_CAT")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrCatalogName;
	
	@TextColumnSource(name = "TABLE_SCHEM")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrSchemaName;
	
	@TextColumnSource(name = "TABLE_NAME")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrTableName;
	
	@TextColumnSource(name = "COLUMN_NAME")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrColumnName;
	
	@ColumnSource(name = "KEY_SEQ")
	private NullableSmallint _nKeySequence;
	
	@TextColumnSource(name = "PK_NAME")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrPrimaryKeyName;

	/**
	 * 
	 */
	public MetaPrimaryKey() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public MetaPrimaryKey(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
		// TODO Auto-generated constructor stub
	}

	public NullableCollatedString getCatalogName() {
		return _ncstrCatalogName;
	}

	public void setCatalogName(NullableCollatedString catalogName) {
		_ncstrCatalogName = catalogName;
	}

	public NullableCollatedString getSchemaName() {
		return _ncstrSchemaName;
	}

	public void setSchemaName(NullableCollatedString schemaName) {
		_ncstrSchemaName = schemaName;
	}

	public NullableCollatedString getTableName() {
		return _ncstrTableName;
	}

	public void setTableName(NullableCollatedString tableName) {
		_ncstrTableName = tableName;
	}

	public NullableCollatedString getColumnName() {
		return _ncstrColumnName;
	}

	public void setColumnName(NullableCollatedString columnName) {
		_ncstrColumnName = columnName;
	}

	public NullableSmallint getKeySequence() {
		return _nKeySequence;
	}

	public void setKeySequence(NullableSmallint keySequence) {
		_nKeySequence = keySequence;
	}

	public NullableCollatedString getPrimaryKeyName() {
		return _ncstrPrimaryKeyName;
	}

	public void setPrimaryKeyName(NullableCollatedString primaryKeyName) {
		_ncstrPrimaryKeyName = primaryKeyName;
	}

}
