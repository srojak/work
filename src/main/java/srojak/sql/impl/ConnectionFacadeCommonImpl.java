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
package srojak.sql.impl;

import java.sql.Connection;
import java.sql.SQLException;

import srojak.mantle.OptionalName;
import srojak.sql.ConnectionFacade;
import srojak.sql.DatabaseTransaction;
import srojak.sql.connect.AbstractConnectionFacade;

/**
 * @author Stephen Rojak
 *
 */
public class ConnectionFacadeCommonImpl 
		extends AbstractConnectionFacade 
		implements ConnectionFacade {
	
	public ConnectionFacadeCommonImpl(Connection connect) {
		super(connect);
		try {
			if (_connectBase.isClosed()) {
				throw new IllegalArgumentException("connection is closed");
			}
		} catch (SQLException exc) {
			throw new IllegalArgumentException("base connection", exc);
		}
	}

	@Override
	protected DatabaseTransaction createTransaction(OptionalName name) {
		return new DatabaseTransactionCommonImpl(_connectBase, name, _capsTran.get());
	}

}
