package com.uap.shared.audit.annotation;

import com.uap.shared.audit.model.AuditJobAction;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({TYPE, METHOD})
@Retention(RUNTIME)
public @interface AuditJob {
	AuditJobAction action();

	boolean enabled() default true;
}


