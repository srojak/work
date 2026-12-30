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
package srojak.sql.mapobj.sources;

import java.util.Arrays;
import java.util.List;

import srojak.sql.DatabaseObject;
import srojak.sql.mapobj.annots.PrimaryTableSource;
import srojak.sql.mapobj.annots.SingleTableSource;
import srojak.sql.mapobj.annots.SourceWhere;
import srojak.sql.names.DatabaseObjectSimpleName;
import srojak.sql.names.SQLNamePart;
import srojak.sql.names.SchemaObjectName;
import srojak.sql.query.QueryPartsProvider;

/**
 * @author Stephen Rojak
 *
 */
public class SourceAnnotationInterpreter {
	
	private void addWhereExprs(AbstractMappedObjectPrimarySource source, 
			SourceWhere[] annotsWhere) {
		for (SourceWhere annot : annotsWhere) {
			source.addRestriction(annot.value());
		}
	}

	public MappedObjectSingleTableSource interpret(SingleTableSource annotSource,
			SourceWhere[] annotsWhere) {
		SQLNamePart npName = SQLNamePart.interpret(annotSource.name());
		DatabaseObject dbobj = null;
		if (annotSource.schema().isBlank()) {
			dbobj = new DatabaseObjectSimpleName(npName);
		} else {
			SQLNamePart npSchema = SQLNamePart.interpret(annotSource.schema());
			dbobj = new SchemaObjectName(npSchema, npName);
		}
		MappedObjectSingleTableSource source = new MappedObjectSingleTableSource(dbobj, "", 0);
		addWhereExprs(source, annotsWhere);
		return source;
	}

	public MappedObjectMultiTableSource interpret(PrimaryTableSource annotSource,
			SourceWhere[] annotsWhere, QueryPartsProvider provider) {
		SQLNamePart npName = SQLNamePart.interpret(annotSource.name());
		DatabaseObject dbobj = null;
		if (annotSource.schema().isBlank()) {
			dbobj = new DatabaseObjectSimpleName(npName);
		} else {
			SQLNamePart npSchema = SQLNamePart.interpret(annotSource.schema());
			dbobj = new SchemaObjectName(npSchema, npName);
		}
		MappedObjectMultiTableSource source 
			= new MappedObjectMultiTableSource(dbobj, annotSource.sourceAlias(), 0, provider);
		addWhereExprs(source, annotsWhere);
		return source;
	}
}
