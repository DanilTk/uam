package com.uap.shared.audit.annotation;

import com.uap.shared.model.ProcessingStep;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target(METHOD)
@Retention(RUNTIME)
public @interface AuditKafkaSender {
	ProcessingStep action();

	boolean enabled() default true;
}


