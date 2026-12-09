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

import srojak.numerics.nullable.NullableBoolean;
import srojak.numerics.nullable.NullableInt;
import srojak.numerics.nullable.NullableSmallint;
import srojak.sql.NullableCollatedString;
import srojak.sql.mapobj.AbstractMappedObjectTyped;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.NonQuerySource;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseCollation;
import srojak.sql.meta.MetaTypeNullable;
import srojak.sql.meta.MetaTypeSearchable;

/**
 * @author Stephen
 *
 * @see DatabaseMetaData#getTypeInfo()
 */
@NonQuerySource
public class MetaTypeInfo 
		extends AbstractMappedObjectTyped<MetaTypeInfo> {
	
	@TextColumnSource(name = "TYPE_NAME")
	@KeyColumn(ordinal = 1)
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrTypeName;
	
	@ColumnSource(name = "DATA_TYPE")
	private NullableInt _nDataType;
	
	@ColumnSource(name = "PRECISION")
	private NullableInt _nPrecision;
	
	@TextColumnSource(name = "LITERAL_PREFIX")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrLiteralPrefix;
	
	@TextColumnSource(name = "LITERAL_SUFFIX")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrLiteralSuffix;
	
	@TextColumnSource(name = "CREATE_PARAMS")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrCreateParams;
	
	@ColumnSource(name = "NULLABLE")
	private NullableSmallint _nCanBeNull;
	
	@ColumnSource(name = "CASE_SENSITIVE")
	private NullableBoolean _nbIsCaseSensitive;
	
	@ColumnSource(name = "SEARCHABLE")
	private NullableSmallint _nSearchable;
	
	@ColumnSource(name = "UNSIGNED_ATTRIBUTE")
	private NullableBoolean _nbIsUnsigned;
	
	@ColumnSource(name = "FIXED_PREC_SCALE")
	private NullableBoolean _nbIsFixedPrecision;
	
	@ColumnSource(name = "AUTO_INCREMENT")
	private NullableBoolean _nbCanAutoIncrement;
	
	@TextColumnSource(name = "LOCAL_TYPE_NAME")
	@UseCollation(locale = "en", charSet = "Latin1", comparisonRule = "CI_AI")
	private NullableCollatedString _ncstrLocalTypeName;
	
	@ColumnSource(name = "MINIMUM_SCALE")
	private NullableSmallint _nMinimumScale;
	
	@ColumnSource(name = "MAXIMUM_SCALE")
	private NullableSmallint _nMaximumScale;
	
	@ColumnSource(name = "NUM_PREC_RADIX")
	private NullableInt _nNumericPrecisionRadix;

	/**
	 * 
	 */
	public MetaTypeInfo() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param mapping
	 * @throws MappedObjectException
	 */
	public MetaTypeInfo(ObjectMapping mapping) throws MappedObjectException {
		super(mapping);
		// TODO Auto-generated constructor stub
	}

	public NullableCollatedString getTypeName() {
		return _ncstrTypeName;
	}

	public void setTypeName(NullableCollatedString typeName) {
		_ncstrTypeName = typeName;
	}

	public NullableInt getDataType() {
		return _nDataType;
	}

	public void setDataType(NullableInt dataType) {
		_nDataType = dataType;
	}

	public NullableInt getPrecision() {
		return _nPrecision;
	}

	public void setPrecision(NullableInt precision) {
		_nPrecision = precision;
	}

	public NullableCollatedString getLiteralPrefix() {
		return _ncstrLiteralPrefix;
	}

	public void setLiteralPrefix(NullableCollatedString literalPrefix) {
		_ncstrLiteralPrefix = literalPrefix;
	}

	public NullableCollatedString getLiteralSuffix() {
		return _ncstrLiteralSuffix;
	}

	public void setLiteralSuffix(NullableCollatedString literalSuffix) {
		_ncstrLiteralSuffix = literalSuffix;
	}

	public NullableCollatedString getCreateParams() {
		return _ncstrCreateParams;
	}

	public void setCreateParams(NullableCollatedString createParams) {
		_ncstrCreateParams = createParams;
	}

	public NullableSmallint canBeNull() {
		return _nCanBeNull;
	}
	
	public MetaTypeNullable interpretNullable() {
		if (_nCanBeNull.isNull()) {
			return MetaTypeNullable.UNDEFINED;
		} else {
			return MetaTypeNullable.findByCode(_nCanBeNull.value());
		}
	}

	public void setCanBeNull(NullableSmallint canBeNull) {
		_nCanBeNull = canBeNull;
	}

	public NullableBoolean isCaseSensitive() {
		return _nbIsCaseSensitive;
	}

	public void setIsCaseSensitive(NullableBoolean isCaseSensitive) {
		_nbIsCaseSensitive = isCaseSensitive;
	}

	public NullableSmallint getSearchable() {
		return _nSearchable;
	}

	public void setSearchable(NullableSmallint searchable) {
		_nSearchable = searchable;
	}
	
	public MetaTypeSearchable interpretSearchable() {
		if (_nSearchable.isNull()) {
			return MetaTypeSearchable.UNDEFINED;
		} else {
			return MetaTypeSearchable.findByCode(_nSearchable.value());
		}
	}

	public NullableBoolean isUnsigned() {
		return _nbIsUnsigned;
	}

	public void setIsUnsigned(NullableBoolean isUnsigned) {
		_nbIsUnsigned = isUnsigned;
	}

	public NullableBoolean isFixedPrecision() {
		return _nbIsFixedPrecision;
	}

	public void setIsFixedPrecision(NullableBoolean isFixedPrecision) {
		_nbIsFixedPrecision = isFixedPrecision;
	}

	public NullableBoolean canAutoIncrement() {
		return _nbCanAutoIncrement;
	}

	public void setCanAutoIncrement(NullableBoolean canAutoIncrement) {
		_nbCanAutoIncrement = canAutoIncrement;
	}

	public NullableCollatedString getLocalTypeName() {
		return _ncstrLocalTypeName;
	}

	public void setLocalTypeName(NullableCollatedString localTypeName) {
		_ncstrLocalTypeName = localTypeName;
	}

	public NullableSmallint getMinimumScale() {
		return _nMinimumScale;
	}

	public void setMinimumScale(NullableSmallint minimumScale) {
		_nMinimumScale = minimumScale;
	}

	public NullableSmallint getMaximumScale() {
		return _nMaximumScale;
	}

	public void setMaximumScale(NullableSmallint maximumScale) {
		_nMaximumScale = maximumScale;
	}

	public NullableInt getNumericPrecisionRadix() {
		return _nNumericPrecisionRadix;
	}

	public void setNumericPrecisionRadix(NullableInt numericPrecisionRadix) {
		_nNumericPrecisionRadix = numericPrecisionRadix;
	}

}
