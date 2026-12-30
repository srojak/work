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
package srojak.sql.mapobj.impl;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

import srojak.collate.Collation;
import srojak.collate.CollationCatalog;
import srojak.collate.CollationComparisonRule;
import srojak.collate.CollationDefinition;
import srojak.collate.CollationWithAttribs;
import srojak.collate.names.CollationLongName;
import srojak.collate.names.CollationLongNameResolver;
import srojak.core.diag.DiagnosticBehavior;
import srojak.core.keys.ClassKey;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservedActivity;
import srojak.core.observe.TraceLevel;
import srojak.core.specialized.IntegerCounter;
import srojak.debug.DebugAccessConsFlags;
import srojak.debug.DebugNexus;
import srojak.debug.DebugSwitch;
import srojak.debug.DebugSwitchTool;
import srojak.sql.mapobj.AbstractMappedObject;
import srojak.sql.mapobj.AbstractMappedObjectTyped;
import srojak.sql.mapobj.MappedObjectException;
import srojak.sql.mapobj.ObjectMapping;
import srojak.sql.mapobj.annots.ColumnCalculation;
import srojak.sql.mapobj.annots.ColumnSource;
import srojak.sql.mapobj.annots.ColumnTimeZone;
import srojak.sql.mapobj.annots.DecimalColumnSource;
import srojak.sql.mapobj.annots.KeyColumn;
import srojak.sql.mapobj.annots.MappedObjectBase;
import srojak.sql.mapobj.annots.NonQuerySource;
import srojak.sql.mapobj.annots.ParseFormat;
import srojak.sql.mapobj.annots.PrimaryTableSource;
import srojak.sql.mapobj.annots.QuerySourceClass;
import srojak.sql.mapobj.annots.RelatedEnum;
import srojak.sql.mapobj.annots.RelatedMappedObject;
import srojak.sql.mapobj.annots.SingleTableSource;
import srojak.sql.mapobj.annots.SourceDataModification;
import srojak.sql.mapobj.annots.SourceWhere;
import srojak.sql.mapobj.annots.TextColumnSource;
import srojak.sql.mapobj.annots.UseCollation;
import srojak.sql.mapobj.annots.UseNamedCollation;
import srojak.sql.mapobj.factories.MapObjPropertyFactoryStore;
import srojak.sql.mapobj.factories.MappedDecimalPropertyFactory;
import srojak.sql.mapobj.factories.MappedTextPropertyFactory;
import srojak.sql.mapobj.properties.MappedObjectDataSourceProperty;
import srojak.sql.mapobj.properties.MappedObjectRelatedProperty;
import srojak.sql.mapobj.propext.MappedObjectDataSourcePropertyFactory;
import srojak.sql.mapobj.propext.MappedRelatedObjectPropertyFactory;
import srojak.sql.mapobj.sources.AbstractMappedObjectDataSource;
import srojak.sql.mapobj.sources.MappedObjectNonQuerySource;
import srojak.sql.mapobj.sources.MappedObjectQuerySource;
import srojak.sql.mapobj.sources.MappedObjectQuerySourceEnvelope;
import srojak.sql.mapobj.sources.SourceAnnotationInterpreter;
import srojak.sql.query.QueryPartsProvider;

/**
 * @author Stephen
 *
 */
public class ObjectMappingProcessor {
	private final ObjectMappingCarrier _mapping;
	private final ClassKey _classMapped;
	private final Map<String, Field> _mapFields;
	private final LinkedList<MappedObjectDataSourceProperty> _listColumns;
	private final LinkedList<MappedObjectRelatedProperty> _listRelated;
	private final CollationCatalog _catlgCollations;
	private final CollationLongNameResolver _resolverCollations;
	
	private static final DebugSwitch _swDebugClass;
	
	static {
		DebugNexus debug = new DebugNexus(DebugAccessConsFlags.CONS_NONE);
		Class<?> classThis = ObjectMappingProcessor.class;
		_swDebugClass = debug.getSwitch(DebugSwitchTool.makeClassKey(classThis));
	}
	
	public ObjectMappingProcessor(ObjectMappingCarrier mapping) {
		Objects.requireNonNull(mapping, "mapping");
		_mapping = mapping;
		_classMapped = _mapping.mappedObjectClass();
		_swDebugClass.traceCodeEnter(TraceLevel.HIGH, cb -> {
			cb.appendContent("processing ").appendContent(_classMapped.getName());
		});
		_mapFields = new HashMap<String, Field>();
		_listColumns = new LinkedList<MappedObjectDataSourceProperty>();
		_listRelated = new LinkedList<MappedObjectRelatedProperty>();
		_catlgCollations = CollationCatalog.instance();
		_resolverCollations = new CollationLongNameResolver();
	}
	
	private <T> T createInstanceOf(Class<T> classObject) {
		Constructor<T> constr;
		try {
			constr = classObject.getDeclaredConstructor();
			return constr.newInstance();
		} catch (InstantiationException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException | NoSuchMethodException | SecurityException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, ObservedActivity.INIT, exc);
		}
		return null;
	}

	public AbstractMappedObjectDataSource getSource() 
			throws MappedObjectException {
		IntegerCounter errors = new IntegerCounter();
		AbstractMappedObjectDataSource sourceMapped = null;
		SourceDataModification annotModif = null;
		SourceAnnotationInterpreter interpreter = new SourceAnnotationInterpreter();
		Annotation[] annots = _classMapped.getAnnotations();
		SourceWhere[] annotsWhere = _classMapped.getAnnotationsByType(SourceWhere.class);
		for (Annotation annot : annots) {
			if (annot instanceof SingleTableSource a) {
				if (sourceMapped != null) {
					_mapping.recordError(errors, "multiple definining annotations");
				} else {
					sourceMapped = interpreter.interpret(a, annotsWhere);
				}
			} else if (annot instanceof PrimaryTableSource a) {
				if (sourceMapped != null) {
					_mapping.recordError(errors, "multiple definining annotations");
				} else {
					Class<?> classQueryForm = a.queryProviderClass();
					if (!QueryPartsProvider.class.isAssignableFrom(classQueryForm)) {
						_mapping.recordError(errors, classQueryForm.getName() 
								+ "does not implment the QueryPartsProvider interface");
					} else {
						QueryPartsProvider provider = (QueryPartsProvider) createInstanceOf(classQueryForm);
						if (provider == null) {
							_mapping.recordError(errors, "could not create an instance of " 
									+ classQueryForm.getName());
						} else {
							sourceMapped = interpreter.interpret(a, annotsWhere, provider);
						}
					}
				}
			} else if (annot instanceof QuerySourceClass a) {
				if (sourceMapped != null) {
					_mapping.recordError(errors, "multiple definining annotations");
				} else {
					Class<?> classQuery = a.value();
					if (!MappedObjectQuerySource.class.isAssignableFrom(classQuery)) {
						_mapping.recordError(errors, classQuery.getName() 
								+ "does not implment the MappedObjectQuerySource interface");
					} else {
						MappedObjectQuerySource sourceQuery = (MappedObjectQuerySource) createInstanceOf(classQuery);
						if (sourceQuery == null) {
							_mapping.recordError(errors, "could not create an instance of " + classQuery.getName());
						} else {
							sourceMapped = new MappedObjectQuerySourceEnvelope(sourceQuery);
						}
					}
				}
			} else if (annot instanceof NonQuerySource a) {
				if (sourceMapped != null) {
					_mapping.recordError(errors, "multiple definining annotations");
				} else {
					sourceMapped = new MappedObjectNonQuerySource();
				}
			} else if (annot instanceof SourceDataModification a) {
				annotModif = a;
			}
		}
		if (sourceMapped == null) {
			_mapping.recordError(errors, "no source defined");
		}
		if (errors.value() > 0) {
			throw new MappedObjectException(_classMapped, "improper source definition");
		}
		if (annotModif != null) {
			sourceMapped.applySourceModification(annotModif);
		}
		return sourceMapped;
	}
	
	public void findFields()
			throws MappedObjectException {
		Field[] fields = _classMapped.getDeclaredFields();
		final int nFields = fields.length;
		_swDebugClass.record(ObsLevel.DEBUG, () -> "read " + nFields + " fields from " + _classMapped);
		for (Field f : fields) {
			_mapFields.put(f.getName(), f);
		}
		Class<?> classSuper = _classMapped.getReferencedSuperclass();
		while (!Object.class.equals(classSuper)) {
			if (classSuper.equals(AbstractMappedObject.class)
					|| classSuper.equals(AbstractMappedObjectTyped.class)) {
				break;
			}
			MappedObjectBase annotBase = classSuper.getAnnotation(MappedObjectBase.class);
			fields = classSuper.getDeclaredFields();
			final int nFields2 = fields.length;
			final String strSuper = classSuper.getName();
			if (annotBase != null) {
				_swDebugClass.record(ObsLevel.DEBUG, () -> "read " + nFields2 + " fields from " + strSuper);
				for (Field f : fields) {
					_mapFields.putIfAbsent(f.getName(), f);
				}
			} else {
				if (nFields2 > 0) {
					_swDebugClass.record(ObsLevel.WARN, "class " + classSuper 
							+ " is not marked as a base class but it has " + nFields2 + " fields");
				}
			}
			classSuper = classSuper.getSuperclass();
		}
	}
	
	public void evaluateFields(DiagnosticBehavior diag)  
			throws MappedObjectException {
		IntegerCounter errors = new IntegerCounter();
		Set<String> setColumns = new HashSet<String>();
		Set<String> setSymbols = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
		diag.record(() -> "processing fields for " + _classMapped.getSimpleName());
		loopFields:
		for (Field field : _mapFields.values()) {
			KeyColumn kc = field.getAnnotation(KeyColumn.class);
			ColumnCalculation ccalc = field.getAnnotation(ColumnCalculation.class);
			ColumnSource cs = field.getAnnotation(ColumnSource.class);
			ParseFormat pfmt = field.getAnnotation(ParseFormat.class);
			if (cs != null) {
				if (setColumns.contains(cs.name())) {
					_mapping.recordError(errors, "duplicate column name \"" + cs.name() + "\"");
					continue loopFields;
				}
				MappedObjectDataSourcePropertyFactory factory = MapObjPropertyFactoryStore.getForDataSource(field.getType());
				if (factory == null) {
					_mapping.recordError(errors, "field " + field.getName() + " has unrecognized data type");
					continue loopFields;
				}
				factory.reset();
				factory.setField(field);
				field.setAccessible(true);
				factory.apply(_classMapped, cs);
				if (kc != null) {
					factory.apply(_classMapped, kc);
					_mapping.applyFlag(true, ObjectMapping.FLAGS_IS_KEYED);
				}
				if (ccalc != null) {
					factory.apply(_classMapped, ccalc);
				}
				if (pfmt != null) {
					factory.apply(_classMapped, pfmt);
				}
				if (factory.isTimeZonedField()) {
					ColumnTimeZone tzc = field.getAnnotation(ColumnTimeZone.class);
					if (tzc != null) {
						factory.apply(_classMapped, tzc);
					}
				}
				MappedObjectDataSourceProperty property = factory.create(_classMapped, diag);
				_listColumns.add(property);
				setColumns.add(property.columnName());
				continue loopFields;
			}
			
			TextColumnSource tcs = field.getAnnotation(TextColumnSource.class);
			if (tcs != null) {
				if (setColumns.contains(tcs.name())) {
					_mapping.recordError(errors, "duplicate column name \"" + tcs.name() + "\"");
					continue loopFields;
				}
				MappedObjectDataSourcePropertyFactory factory = MapObjPropertyFactoryStore.getForDataSource(field.getType());
				if (factory == null) {
					_mapping.recordError(errors, "field " + field.getName() + " has unrecognized data type");
					continue loopFields;
				}
				UseCollation annotCollation = field.getAnnotation(UseCollation.class);
				UseNamedCollation annotSQLColl = field.getAnnotation(UseNamedCollation.class);
				if (annotCollation == null && annotSQLColl == null) {
					_mapping.recordError(errors, "field " + field.getName() + " does not define its collation");
					continue loopFields;
				}
				if (factory instanceof MappedTextPropertyFactory factoryText) {
					factoryText.reset();
					factoryText.setField(field);
					field.setAccessible(true);
					factoryText.apply(_classMapped, tcs);
					if (kc != null) {
						factoryText.apply(_classMapped, kc);
						_mapping.applyFlag(true, ObjectMapping.FLAGS_IS_KEYED);
					}
					if (ccalc != null) {
						factoryText.apply(_classMapped, ccalc);
					}
					Collation collation = null;
					if (annotCollation != null) {
						Locale lcl = Locale.forLanguageTag(annotCollation.locale());
						Charset charSet = Charset.forName(annotCollation.charSet());
						CollationComparisonRule ruleCompare = CollationComparisonRule.forName(annotCollation.comparisonRule());
						CollationDefinition definition = CollationDefinition.compose(lcl, charSet, ruleCompare);
						collation = _catlgCollations.get(definition);
						if (collation == null) {
							_mapping.recordError(errors, "undefined collation " + definition);
							continue loopFields;
						}
					} else {					
						CollationLongName nameColl = CollationLongName.name(annotSQLColl.value());
						CollationWithAttribs cwa = _resolverCollations.get(nameColl);
						if (cwa == null) {
							_mapping.recordError(errors, "unrecognized collation " + nameColl);
							continue loopFields;
						}
						if (cwa.delta() > annotSQLColl.delta()) {
							_mapping.recordError(errors, "collation " + cwa.collation() + " not suitable");
							continue loopFields;
						}
						collation = cwa.collation();
					}
					factoryText.setCollation(collation);
					MappedObjectDataSourceProperty property = factoryText.create(_classMapped, diag);
					_listColumns.add(property);
					setColumns.add(property.columnName());
				} else {
					_mapping.recordError(errors, "field" + field.getName() + " is not a text field");
				}
				continue loopFields;
			}
			
			DecimalColumnSource dcs = field.getAnnotation(DecimalColumnSource.class);
			if (dcs != null) {
				if (setColumns.contains(dcs.name())) {
					_mapping.recordError(errors, "duplicate column name \"" + dcs.name() + "\"");
					continue loopFields;
				}
				MappedObjectDataSourcePropertyFactory factory = MapObjPropertyFactoryStore.getForDataSource(field.getType());
				if (factory == null) {
					_mapping.recordError(errors, "field " + field.getName() + " has unrecognized data type");
					continue loopFields;
				}
				if (factory instanceof MappedDecimalPropertyFactory factoryDec) {
					factoryDec.reset();
					factoryDec.setField(field);
					field.setAccessible(true);
					factoryDec.apply(_classMapped, dcs);
					if (kc != null) {
						factoryDec.apply(_classMapped, kc);
						_mapping.applyFlag(true, ObjectMapping.FLAGS_IS_KEYED);
					}
					if (ccalc != null) {
						factoryDec.apply(_classMapped, ccalc);
					}
					MappedObjectDataSourceProperty property = factoryDec.create(_classMapped, diag);
					_listColumns.add(property);
					setColumns.add(property.columnName());
				} else {
					_mapping.recordError(errors, "field" + field.getName() + " is not a decimal field");
				}
				continue loopFields;
			}
			
			RelatedMappedObject annotRelated = field.getAnnotation(RelatedMappedObject.class);
			if (annotRelated != null) {
				if (setSymbols.contains(annotRelated.name())) {
					_mapping.recordError(errors, "duplicate symbolic name \"" + annotRelated.name() + "\"");
					continue loopFields;
				}
				MappedRelatedObjectPropertyFactory factory = MapObjPropertyFactoryStore.getForRelatedObject(field.getType());
				if (factory == null) {
					_mapping.recordError(errors, "field " + field.getName() + " has unrecognized data type");
					continue loopFields;
				}
				factory.reset();
				factory.setField(field);
				field.setAccessible(true);
				factory.apply(_classMapped, annotRelated);
				MappedObjectRelatedProperty property = factory.create(_classMapped, diag);
				_listRelated.add(property);
				setSymbols.add(property.symbolicName());
				continue loopFields;
			}
			
			RelatedEnum annotRelEnum = field.getAnnotation(RelatedEnum.class);
			if (annotRelEnum != null) {
				if (setSymbols.contains(annotRelEnum.name())) {
					_mapping.recordError(errors, "duplicate symbolic name \"" + annotRelEnum.name() + "\"");
					continue loopFields;
				}
				MappedRelatedObjectPropertyFactory factory = MapObjPropertyFactoryStore.getForRelatedObject(field.getType());
				if (factory == null) {
					_mapping.recordError(errors, "field " + field.getName() + " has unrecognized data type");
					continue loopFields;
				}
				factory.reset();
				factory.setField(field);
				field.setAccessible(true);
				factory.apply(_classMapped, annotRelEnum);
				MappedObjectRelatedProperty property = factory.create(_classMapped, diag);
				_listRelated.add(property);
				setSymbols.add(property.symbolicName());
				continue loopFields;
			}
		}
		
		if (_listColumns.isEmpty()) {
			_mapping.recordError(errors, "no mapped columns defined");
		}
		
		if (errors.value() > 0) {
			throw new MappedObjectException(_classMapped, "one or more improper property definitions");
		}
	}
	
	public void applyProperties(MappedObjectPropertyStore store) {
		_swDebugClass.traceCodeEnter(TraceLevel.MEDIUM, cb -> {
			cb.appendContent(_listColumns.size()).appendContent(" columns, ");
			cb.appendContent(_listRelated.size()).appendContent(" related objects");
		});
		store.applyProperties(_listColumns, _listRelated);
	}
	
	public Constructor<?> getMappingConstructor() 
				throws MappedObjectException {
		Constructor<?> constructor = null;
		try {
			constructor = _classMapped.getReferencedClass().getDeclaredConstructor(ObjectMapping.class);
		} catch (NoSuchMethodException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR, _mapping.getProcessActivity(), exc);
			throw new MappedObjectException(_classMapped, "no mapping constructor", exc);
		} catch (SecurityException exc) {
			_swDebugClass.recordThrowable(ObsLevel.ERROR,  _mapping.getProcessActivity(), exc);
			throw new MappedObjectException(_classMapped, "mapping constructor is inaccessible", exc);
		}
		return constructor;
	}
}
