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
package srojak.sql.mapobj;

import java.util.Objects;

import srojak.core.diag.DiagnosticBehavior;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCollectorCore;
import srojak.debug.DebugAccessConsFlags;
import srojak.debug.DebugNexus;
import srojak.debug.DebugSwitch;
import srojak.debug.DebugSwitchTool;
import srojak.sql.DatabaseAction;
import srojak.sql.SQLLogger;

/**
 * @author Stephen
 *
 */
public class MappedObjectProofing {

	private static boolean _validateAssignments = false;
	private static boolean _validateFetches = false;
	private static boolean _proveConstructor = false;
	private static DiagnosticBehavior _dgnbGeneratedSQL
			= DiagnosticBehavior.NULL;
		
	private static final DebugSwitch _swDebugClass;
	private static final DebugSwitch _swDebugSQL;
	
	static {
		DebugNexus debug = new DebugNexus(DebugAccessConsFlags.CONS_NONE);
		Class<?> classThis = MappedObjectProofing.class;
		_swDebugClass = debug.getSwitch(DebugSwitchTool.makeClassKey(classThis));
		_swDebugSQL = debug.getSwitch(DebugSwitchTool.makeClassSubjectKey(classThis, "SQL"));
	}
	
	public static boolean validateAssignments() {
		return _validateAssignments;
	}
	
	public static void setValidateAssignments(boolean bState) {
		_validateAssignments = bState;
	}
	
	public static boolean validateFetches() {
		return _validateFetches;
	}
	
	public static void setValidateFetches(boolean bState) {
		_validateFetches = bState;
	}
	
	public static boolean proveConstructor() {
		return _proveConstructor;
	}
	
	public static void setProveConstructor(boolean bState) {
		_proveConstructor = bState;
	}
	
	public static DiagnosticBehavior getGeneratedSQLBehavior() {
		return _dgnbGeneratedSQL;
	}
	
	public static void setGeneratedSQLBehavior(DiagnosticBehavior behavior) {
		Objects.requireNonNull(behavior, "behavior");
		_dgnbGeneratedSQL = behavior;
	}
	
	public static void recordOptionsTo(ObservationCollectorCore collector) {
		Objects.requireNonNull(collector, "collector");
		collector.observe(ObsLevel.INFO, cb -> {
			cb.appendContent("proofing options:");
			cb.appendContent("\n  validate assignments: ").appendContent(_validateAssignments);
			cb.appendContent("\n  validate fetches: ").appendContent(_validateFetches);
			cb.appendContent("\n  prove constructor: ").appendContent(_proveConstructor);
			cb.appendContent("\n  generated SQL behavior: ").appendContent(_dgnbGeneratedSQL);
		});
	}
	
	public static void recordMiscMessage(DatabaseAction action, String strMessage) {
		Objects.requireNonNull(action, "action");
		Objects.requireNonNull(strMessage, "strMessage");
		_swDebugClass.record(ObsLevel.INFO, () -> action.name() + ": " + strMessage);
	}
	
	public static void recordGeneratedSQL(DatabaseAction action, String strStatement) {
		Objects.requireNonNull(action, "action");
		Objects.requireNonNull(strStatement, "strStatement");
		DiagnosticBehavior behavior = _dgnbGeneratedSQL;
		if (behavior.isActive()) {
			SQLLogger.logSQL(action, strStatement);
		}
	}
}
