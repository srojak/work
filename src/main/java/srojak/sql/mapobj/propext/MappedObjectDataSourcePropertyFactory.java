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
package srojak.sql.mapobj.propext;

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.keys.ClassKey;
import srojak.core.logic.FlagsIntTest;
import srojak.core.logic.FlagsShortTest;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.annots.ColumnCalculation;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.ColumnTimeZone;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.ParseFormat;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectDataSourcePropertyFlags;

/**
 * @author Stephen
 *
 */
public interface MappedObjectDataSourcePropertyFactory 
		extends MappedObjectPropertyFactory, MappedObjectDataSourcePropertyFlags {

	ClassKey forClass();
	boolean isTextField();
	boolean isTimeZonedField();
	FlagsShortTest flagsDefining();
	boolean isInKey();
	FlagsIntTest flagsWorking();
	void apply(ClassKey keyForObject, ColumnSource annotColumn) 
			throws MappedObjectException;
	void apply(ClassKey keyForObject, KeyColumn annotKey) 
			throws MappedObjectException;
	void apply(ClassKey keyForObject, ColumnCalculation annotCalc)
			throws MappedObjectException;
	void apply(ClassKey keyForObject, ColumnTimeZone annotZone) 
			throws MappedObjectException;
	void apply(ClassKey keyForObject, ParseFormat annotFormat)
			throws MappedObjectException;
	MappedObjectDataSourceProperty create(ClassKey keyForObject, DiagnosticBehavior diag) 
			throws MappedObjectException;
}
