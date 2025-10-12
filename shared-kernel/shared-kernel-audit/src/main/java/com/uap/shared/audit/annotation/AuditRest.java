package com.uap.shared.audit.annotation;

import com.uap.shared.audit.model.AuditRestAction;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({METHOD, TYPE})
@Retention(RUNTIME)
public @interface AuditRest {
	AuditRestAction action();

	boolean enabled() default true;
}


