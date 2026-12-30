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
package srojak.sql.query;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import srojak.core.Labeled;
import srojak.core.text.LabeledEnvelope;
import srojak.sql.elements.SQLJoinType;

/**
 * @author Stephen Rojak
 *
 */
public abstract class AbstractSQLDialect92Based 
		implements SQLDialect {
	
	protected static final List<Labeled<SQLJoinType>> _listJoins92;
	
	static {
		_listJoins92 = new ArrayList<Labeled<SQLJoinType>>(SQLJoinType.values().length);
		_listJoins92.add(new LabeledEnvelope<SQLJoinType>(SQLJoinType.INNER, "JOIN"));
		_listJoins92.add(new LabeledEnvelope<SQLJoinType>(SQLJoinType.LEFT_OUTER, "LEFT OUTER JOIN"));
		_listJoins92.add(new LabeledEnvelope<SQLJoinType>(SQLJoinType.RIGHT_OUTER, "RIGHT OUTER JOIN"));
		_listJoins92.add(new LabeledEnvelope<SQLJoinType>(SQLJoinType.FULL_OUTER, "FULL OUTER JOIN"));
		_listJoins92.add(new LabeledEnvelope<SQLJoinType>(SQLJoinType.CROSS, "CROSS JOIN"));
	}

	/**
	 * 
	 */
	protected AbstractSQLDialect92Based() {
		
	}

	@Override
	public boolean supportsCTEs() {
		return false;
	}

	@Override
	public String textFor(SQLJoinType joinType) {
		Objects.requireNonNull(joinType, "joinType");
		return _listJoins92.stream().filter(e -> e.isValueEqual(joinType)).findFirst().get().toString();
	}

}
