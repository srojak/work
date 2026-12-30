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

import srojak.sql.names.DatabaseObjectSimpleName;
import srojak.sql.names.DatabaseSchemaObjectName;
import srojak.sql.names.SQLNamePart;
import srojak.sql.names.SchemaObjectName;

/**
 * @author Stephen
 *
 */
public interface DatabaseObject {

	String fullName();
	
	static DatabaseObject of(String strObject) {
		return new DatabaseObjectSimpleName(SQLNamePart.interpret(strObject));
	}
	
	static DatabaseObject of(String strSchema, String strObject) {
		return new SchemaObjectName(SQLNamePart.interpret(strSchema), 
				SQLNamePart.interpret(strObject));
	}
	
	static DatabaseObject of(String strDatabase, String strSchema, String strObject) {
		return new DatabaseSchemaObjectName(SQLNamePart.interpret(strDatabase), 
				SQLNamePart.interpret(strSchema), SQLNamePart.interpret(strObject));
	}
}
