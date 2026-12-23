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
package srojak.sql.connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import javax.sql.DataSource;

import srojak.core.keys.InterfaceKey;
import srojak.core.observe.ObsLevel;
import srojak.debug.DebugAccessConsFlags;
import srojak.debug.DebugNexus;
import srojak.debug.DebugSwitch;
import srojak.debug.DebugSwitchTool;
import srojak.sql.ConnectionFacade;
import srojak.sql.impl.ConnectionFacadeCommonImpl;

/**
 * @author Stephen Rojak
 *
 */
public class ConnectionSource {
	
	private static final List<RegisteredWrapper> _listRegistered
			= new LinkedList<RegisteredWrapper>();
	private static final DebugSwitch _swDebugClass;
	
	static {
		DebugNexus debug = new DebugNexus(DebugAccessConsFlags.CONS_NONE);
		Class<?> classThis = ConnectionSource.class;
		_swDebugClass = debug.getSwitch(DebugSwitchTool.makeClassKey(classThis));
	}
	
	public static void registerImplementation(InterfaceKey keyIntf, ConnectionWrapper wrapper) {
		Objects.requireNonNull(keyIntf, "keyIntf");
		Objects.requireNonNull(wrapper, "wrapper");
		_swDebugClass.observe(ObsLevel.DEBUG, cb -> {
			cb.appendContent("registering interface ").appendContent(keyIntf);
		});
		_listRegistered.add(new RegisteredWrapper(keyIntf, wrapper));
	}

	private static ConnectionFacade wrap(Connection connect) throws SQLException {
		Class<?> classConnect = connect.getClass();
		for (RegisteredWrapper rw : _listRegistered) {
			if (rw.matches(classConnect)) {
				return rw.wrap(connect);
			}
		}
		
		return new ConnectionFacadeCommonImpl(connect);
	}
	
	public static ConnectionFacade wrapConnection(Connection connect) throws SQLException {
		Objects.requireNonNull(connect, "connect");
		_swDebugClass.recordClassOf(ObsLevel.DEBUG, "connection", connect);
		ConnectionFacade facade = wrap(connect);
		_swDebugClass.recordClassOf(ObsLevel.DEBUG, "facade", facade);
		return facade;
	}
	
	public static ConnectionFacade connect(String strUrl) throws SQLException {
		Objects.requireNonNull(strUrl, "strUrl");
		Connection connect = DriverManager.getConnection(strUrl);
		return wrapConnection(connect);
	}
	
	public static ConnectionFacade connect(String strUrl, String strUser, String strPassword) 
			throws SQLException {
		Objects.requireNonNull(strUrl, "strUrl");
		Objects.requireNonNull(strUser, "strUser");
		Objects.requireNonNull(strPassword, "strPassword");
		Connection connect = DriverManager.getConnection(strUrl, strUser, strPassword);
		return wrapConnection(connect);
	}
	
	public static ConnectionFacade open(DataSource dsource) throws SQLException {
		Objects.requireNonNull(dsource, "dsource");
		Connection connect = dsource.getConnection();
		return wrapConnection(connect);
	}
	
	public static ConnectionFacade open(DataSource dsource, String strUser, String strPassword) 
			throws SQLException {
		Objects.requireNonNull(dsource, "dsource");
		Objects.requireNonNull(strUser, "strUser");
		Objects.requireNonNull(strPassword, "strPassword");
		Connection connect = dsource.getConnection(strUser, strPassword);
		return wrapConnection(connect);
	}
	
	private static class RegisteredWrapper {
		private final InterfaceKey _keyInterface;
		private final ConnectionWrapper _wrapper;
		
		public RegisteredWrapper(InterfaceKey keyIntf, ConnectionWrapper wrapper) {
			_keyInterface = keyIntf;
			_wrapper = wrapper;
		}
		
		public boolean matches(Class<?> classConnection) {
			return _keyInterface.isKeyFor(classConnection);
		}
		
		public ConnectionFacade wrap(Connection connection) throws SQLException {
			return _wrapper.wrap(connection);
		}
	}
}
