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

import srojak.numerics.nullable.NullableInt;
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
 * @see DatabaseMetaData#getColumns(String, String, String, String)
 */
@NonQuerySource
public class MetaTableColumn 
		extends AbstractMappedObjectTyped<MetaTableColumn> {
	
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
	
	@ColumnSource(name = "DATA_TYPE")
	private NullableInt _nDataType;
	
	@TextColumnSource(name = "TYPE_NAME")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrDataTypeName;
	
	@ColumnSource(name = "COLUMN_SIZE")
	private NullableInt _nszColumnSize;
	
	@ColumnSource(name = "DECIMAL_DIGITS")
	private NullableInt _nszDecimalDigits;
	
	@ColumnSource(name = "NUM_PREC_RADIX")
	private NullableInt _nNumericPrecisionRadix;
	
	@ColumnSource(name = "NULLABLE")
	private NullableInt _nCanBeNull;
	
	@TextColumnSource(name = "REMARKS")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrRemarks;
	
	@TextColumnSource(name = "COLUMN_DEF")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrColumnDefault;
	
	@ColumnSource(name = "CHAR_OCTET_LENGTH")
	private NullableInt _nszCharMaxSize;
	
	@ColumnSource(name = "ORDINAL_POSITION")
	private NullableInt _nOrdinal;
	
	@TextColumnSource(name = "IS_NULLABLE")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrIsoNullable;
	
	@TextColumnSource(name = "SCOPE_CATALOG")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrScopeCatalog;
	
	@TextColumnSource(name = "SCOPE_SCHEMA")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrScopeSchema;
	
	@TextColumnSource(name = "SCOPE_TABLE")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrScopeTable;
	
	@TextColumnSource(name = "SOURCE_DATA_TYPE")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrSourceDataType;
	
	@TextColumnSource(name = "IS_AUTOINCREMENT")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrIsAutoincrement;
	
	@TextColumnSource(name = "IS_GENERATEDCOLUMN")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrIsGenerated;

	/**
	 * 
	 */
	public MetaTableColumn() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public MetaTableColumn(ObjectMapping mapping) throws MappedObjectException {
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

	public NullableInt getDataType() {
		return _nDataType;
	}

	public void setDataType(NullableInt dataType) {
		_nDataType = dataType;
	}

	public NullableCollatedString getDataTypeName() {
		return _ncstrDataTypeName;
	}

	public void setDataTypeName(NullableCollatedString dataTypeName) {
		_ncstrDataTypeName = dataTypeName;
	}

	public NullableInt getColumnSize() {
		return _nszColumnSize;
	}

	public void setColumnSize(NullableInt columnSize) {
		_nszColumnSize = columnSize;
	}

	public NullableInt getDecimalDigits() {
		return _nszDecimalDigits;
	}

	public void setDecimalDigits(NullableInt decimalDigits) {
		_nszDecimalDigits = decimalDigits;
	}

	public NullableInt getNumericPrecisionRadix() {
		return _nNumericPrecisionRadix;
	}

	public void setNumericPrecisionRadix(NullableInt numericPrecisionRadix) {
		_nNumericPrecisionRadix = numericPrecisionRadix;
	}

	public NullableInt getCanBeNull() {
		return _nCanBeNull;
	}

	public void setCanBeNull(NullableInt canBeNull) {
		_nCanBeNull = canBeNull;
	}

	public NullableCollatedString getRemarks() {
		return _ncstrRemarks;
	}

	public void setRemarks(NullableCollatedString remarks) {
		_ncstrRemarks = remarks;
	}

	public NullableCollatedString getColumnDefault() {
		return _ncstrColumnDefault;
	}

	public void setColumnDefault(NullableCollatedString columnDefault) {
		_ncstrColumnDefault = columnDefault;
	}

	public NullableInt getCharMaxSize() {
		return _nszCharMaxSize;
	}

	public void setCharMaxSize(NullableInt charMaxSize) {
		_nszCharMaxSize = charMaxSize;
	}

	public NullableInt getOrdinal() {
		return _nOrdinal;
	}

	public void setOrdinal(NullableInt ordinal) {
		_nOrdinal = ordinal;
	}

	public NullableCollatedString getIsoNullable() {
		return _ncstrIsoNullable;
	}

	public void setIsoNullable(NullableCollatedString isoNullable) {
		_ncstrIsoNullable = isoNullable;
	}

	public NullableCollatedString getScopeCatalog() {
		return _ncstrScopeCatalog;
	}

	public void setScopeCatalog(NullableCollatedString scopeCatalog) {
		_ncstrScopeCatalog = scopeCatalog;
	}

	public NullableCollatedString getScopeSchema() {
		return _ncstrScopeSchema;
	}

	public void setScopeSchema(NullableCollatedString scopeSchema) {
		_ncstrScopeSchema = scopeSchema;
	}

	public NullableCollatedString getScopeTable() {
		return _ncstrScopeTable;
	}

	public void setScopeTable(NullableCollatedString scopeTable) {
		_ncstrScopeTable = scopeTable;
	}

	public NullableCollatedString getSourceDataType() {
		return _ncstrSourceDataType;
	}

	public void setSourceDataType(NullableCollatedString sourceDataType) {
		_ncstrSourceDataType = sourceDataType;
	}

	public NullableCollatedString getIsAutoincrement() {
		return _ncstrIsAutoincrement;
	}

	public void setIsAutoincrement(NullableCollatedString isAutoincrement) {
		_ncstrIsAutoincrement = isAutoincrement;
	}

	public NullableCollatedString getIsGenerated() {
		return _ncstrIsGenerated;
	}

	public void setIsGenerated(NullableCollatedString isGenerated) {
		_ncstrIsGenerated = isGenerated;
	}

}
