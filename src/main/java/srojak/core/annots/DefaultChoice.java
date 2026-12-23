package srojak.core.annots;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * Identifies the default choice for an enum
 * 
 * @author Stephen Rojak
 *
 */

@Retention(RUNTIME)
@Target(FIELD)
public @interface DefaultChoice {

}
