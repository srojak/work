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
package srojak.sql.transact;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import srojak.change.ObjectCapture;
import srojak.change.ObjectSnapshot;
import srojak.change.UndoAction;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.TraceLevel;
import srojak.core.observe.activity.SingleActivity;
import srojak.core.observe.code.CodeValueMethods;
import srojak.debug.DebugAccessConsFlags;
import srojak.debug.DebugNexus;
import srojak.debug.DebugSwitch;
import srojak.debug.DebugSwitchTool;
import srojak.sql.impl.TransactSaveContext;

/**
 * @author Stephen Rojak
 *
 */
class TransactionData {
	private final LinkedList<TransactSaveContext> _stackContexts;

	private static final DebugSwitch _swDebugClass;
	
	private static final ObservedActivity ACTIVITY_PROCESS_SNAPSHOT
			= new SingleActivity("process snapshot");
	private static final ObservedActivity ACTIVITY_UNDO
			= new SingleActivity("execute undo");
	
	static {
		DebugNexus debug = new DebugNexus(DebugAccessConsFlags.CONS_NONE);
		Class<?> classThis = TransactionData.class;
		_swDebugClass = debug.getSwitch(DebugSwitchTool.makeClassKey(classThis));
	}
	
	static void recordThrowable(ObservedActivity activity, Throwable exc) {
		_swDebugClass.recordThrowable(ObsLevel.ERROR, activity, exc, true);
	}
	
	public TransactionData() {
		_stackContexts = new LinkedList<TransactSaveContext>();
		_stackContexts.push(new TransactSaveContext(0));
	}
	
	public int contextDepth() {
		return _stackContexts.size();
	}
	
	public TransactSaveContext currentContext() {
		return _stackContexts.peek();
	}
	
	public TransactSaveContext openNewContext(int nLevel) {
		TransactSaveContext ctx = new TransactSaveContext(nLevel);
		_stackContexts.push(ctx);
		return ctx;
	}
	
	private void processRollbackLevel(Set<ObjectCapture> setDone, TransactSaveContext context) {
		_swDebugClass.traceEnter(TraceLevel.MEDIUM, 
				() -> "processing context level " + String.valueOf(context.level()));
		_swDebugClass.observe(ObsLevel.DEBUG2, cb -> {
			cb.appendValue(" ", CodeValueMethods.capture("snapshots", context.listSnapshots().size()));
			cb.appendValue(" ", CodeValueMethods.capture("undo actions", context.listUndo().size()));
		});
		for (ObjectSnapshot snap : context.listSnapshots()) {
			ObjectCapture objSource = snap.sourceObject();
			if (!setDone.contains(objSource)) {
				try {
					objSource.revertTo(snap);
				} catch (Exception exc) {
					TransactionData.recordThrowable(ACTIVITY_PROCESS_SNAPSHOT, exc);					
				}
				setDone.add(objSource);
			}
			for (UndoAction undo : context.listUndo()) {
				try {
					undo.undo();
				} catch (Exception exc) {
					TransactionData.recordThrowable(ACTIVITY_UNDO, exc);					
				}
			}
		}
	}

	protected void rollbackToLevel(final int nLevel) {
		_swDebugClass.traceEnter(TraceLevel.HIGH, () -> "rolling back to level " + String.valueOf(nLevel));
		Set<ObjectCapture> setDone = new HashSet<ObjectCapture>();
		List<TransactSaveContext> listWork = _stackContexts.stream()
				.filter(c -> c.level() > nLevel)
				.sorted((c1, c2) -> Integer.compare(c2.level(), c1.level())).toList();
		for (TransactSaveContext context : listWork) {
			processRollbackLevel(setDone, context);
			_stackContexts.remove(context);
		}
	}
	
	protected void commitPending() {
		_swDebugClass.traceEnter(TraceLevel.HIGH, "processing pending commits");
		Set<ObjectCapture> setDone = new HashSet<ObjectCapture>();
		while (!_stackContexts.isEmpty()) {
			TransactSaveContext context = _stackContexts.pop();
			for (ObjectSnapshot snap : context.listSnapshots()) {
				ObjectCapture objSource = snap.sourceObject();
				if (!setDone.contains(objSource)) {
					try {
						objSource.postCommit();
					} catch (Exception exc) {
						TransactionData.recordThrowable(ACTIVITY_PROCESS_SNAPSHOT, exc);					
					}
					setDone.add(objSource);
				}
			}
		}
	}
}
