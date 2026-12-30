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

import java.util.Objects;

import srojak.core.observe.ObsLevel;
import srojak.core.observe.SourceLocation;
import srojak.debug.DebugAccessConsFlags;
import srojak.debug.DebugNexus;
import srojak.debug.DebugSwitch;
import srojak.debug.DebugSwitchTool;

/**
 * @author Stephen Rojak
 *
 */
public class SQLLogger {

	private static final DebugSwitch _swDebugClass;
	private static final DebugSwitch _swDebugDataModify;
	private static final DebugSwitch _swDebugDataDefine;
	private static final DebugSwitch _swDebugControl;
	private static final DebugSwitch _swDebugExec;
	
	static {
		DebugNexus debug = new DebugNexus(DebugAccessConsFlags.CONS_NONE);
		Class<?> classThis = SQLLogger.class;
		_swDebugClass = debug.getSwitch(DebugSwitchTool.makeClassKey(classThis));
		_swDebugDataModify = debug.getSwitch(DebugSwitchTool.makeClassSubjectKey(classThis, "DataModify"));
		_swDebugDataDefine = debug.getSwitch(DebugSwitchTool.makeClassSubjectKey(classThis, "DataDefine"));
		_swDebugControl = debug.getSwitch(DebugSwitchTool.makeClassSubjectKey(classThis, "Control"));
		_swDebugExec = debug.getSwitch(DebugSwitchTool.makeClassSubjectKey(classThis, "Exec"));
	}
	
	public static void logSQL(SourceLocation locOrigin, DatabaseAction action, String strStatement) {
		Objects.requireNonNull(locOrigin, "locOrigin");
		Objects.requireNonNull(action, "action");
		Objects.requireNonNull(strStatement, "strStatement");
		switch (action) {
		case QUERY:
			_swDebugClass.recordAt(ObsLevel.DEBUG, locOrigin, () -> action.name() + ": " + strStatement);
			break;
			
		case INSERT:
		case UPDATE:
		case DELETE:
			_swDebugDataModify.recordAt(ObsLevel.DEBUG, locOrigin, () -> action.name() + ": " + strStatement);
			break;
			
		case EXECUTE:
			_swDebugExec.recordAt(ObsLevel.DEBUG, locOrigin, () -> action.name() + ": " + strStatement);
			break;
			
		case CREATE:
		case ALTER:
		case DROP:
			_swDebugDataDefine.recordAt(ObsLevel.DEBUG, locOrigin, () -> action.name() + ": " + strStatement);
			break;
			
		default:
			_swDebugControl.recordAt(ObsLevel.DEBUG, locOrigin, () -> action.name() + ": " + strStatement);
			break;
		}
	}
}
