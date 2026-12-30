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
package srojak.core.observe.writers;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.Objects;

import srojak.core.TextMessageRelay;
import srojak.core.faults.FaultFormat;
import srojak.core.faults.FaultMethods;
import srojak.core.faults.StructuredFault;
import srojak.core.observe.ObsFormatOption;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCommon;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.SourceDetail;
import srojak.core.observe.SourceLocation;
import srojak.core.observe.code.CodeFaultObservation;
import srojak.core.observe.code.CodeObservation;

/**
 * @author Stephen
 *
 */
public class ObservationWriterTextRelay 
		extends ObservationWriterStandardBase
		implements ObservationCommon {
	private final TextMessageRelay _relay;

	/**
	 * 
	 */
	public ObservationWriterTextRelay(TextMessageRelay relayText) {
		Objects.requireNonNull(relayText, "relayText");
		_relay = relayText;
		setCanWrite(true);
	}

	@Override
	protected void innerWrite(ObsLevel level, String strText) {
		StringBuilder sb = new StringBuilder(level.getName());
		sb.append(": ");
		sb.append(strText);
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWriteObserved(String strLead, CodeObservation observation, EnumSet<ObsFormatOption> optionsFormat) {
		StringBuilder sb = new StringBuilder();
		observation.writeSelfTo(sb, strLead, optionsFormat);
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWriteObservedFault(String strLead, CodeFaultObservation observation, EnumSet<ObsFormatOption> optionsFormat) {
		StringBuilder sb = new StringBuilder();
		observation.writeSelfTo(sb, strLead, optionsFormat);
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWrite(ObsLevel level, SourceLocation locOrigin, boolean bIsTrace, String strText) {
		StringBuilder sb = new StringBuilder(level.getName());
		SourceDetail esdtl = getEffectiveSourceDetail(bIsTrace);
		if (esdtl.canWrite()) {
			sb.append(' ');
			sb.append(locOrigin.toString(esdtl));
		}
		sb.append(": ");
		sb.append(strText);
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWriteException(ObsLevel level, SourceLocation locOrigin, ObservedActivity activity,
			Exception exc, boolean bShowStack) {
		StringBuilder sb = new StringBuilder(level.getName());
		SourceDetail esdtl = getEffectiveSourceDetail(level);
		if (esdtl.canWrite()) {
			sb.append(' ');
			sb.append(locOrigin.toString(esdtl));
		}
		sb.append(": when ");
		sb.append(activity.describe());
		ObsWriterTextMethods.formatException(sb, exc, bShowStack);
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWriteFault(ObsLevel level, SourceLocation locOrigin, ObservedActivity activity,
			EnumSet<FaultFormat> formats, String strLead, StructuredFault fault) {
		StringBuilder sb = new StringBuilder(level.getName());
		sb.append(strLead);
		SourceDetail esdtl = getEffectiveSourceDetail(level);
		if (esdtl.canWrite()) {
			sb.append(' ');
			sb.append(locOrigin.toString(esdtl));
		}
		sb.append(": when ");
		sb.append(activity.describe());
		if (formats.contains(FaultFormat.Originating)) {
			sb.append(" throwing");
		}
		sb.append(' ');
		FaultMethods.formatFaultTo(sb, formats, fault);
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWriteTimeStamp(ObsLevel level, SourceLocation locOrigin, String strLead, LocalDateTime dtObs) {
		StringBuilder sb = new StringBuilder(level.getName());
		sb.append(strLead);
		SourceDetail esdtl = getEffectiveSourceDetail(level);
		if (esdtl.canWrite()) {
			sb.append(' ');
			sb.append(locOrigin.toString(esdtl));
		}
		sb.append(" time: ");
		sb.append(FORMAT_DATE_TIME_STAMP.get().format(dtObs));
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWriteDiagnostic(String strText) {
		StringBuilder sb = new StringBuilder(ObsWriterTextMethods.LEADER_DIAG);
		sb.append(": ");
		sb.append(strText);
		_relay.writeln(sb.toString());
	}

	@Override
	protected void innerWriteDiagnostic(SourceLocation locOrigin, String strText) {
		StringBuilder sb = new StringBuilder(ObsWriterTextMethods.LEADER_DIAG);
		SourceDetail sdtl = getSourceDetailLevel();
		if (sdtl.canWrite()) {
			sb.append(' ');
			sb.append(locOrigin.toString(sdtl));
		}
		sb.append(": ");
		sb.append(strText);
		_relay.writeln(sb.toString());
	}
}
