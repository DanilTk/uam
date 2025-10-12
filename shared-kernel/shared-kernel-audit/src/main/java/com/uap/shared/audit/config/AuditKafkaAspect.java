package com.uap.shared.audit.config;

import com.uap.shared.audit.annotation.AuditKafka;
import com.uap.shared.audit.annotation.AuditKafkaSender;
import com.uap.shared.audit.handler.AuditKafkaHandler;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditKafkaAspect {
	private final AuditKafkaHandler handler;

	@SneakyThrows
	@AfterReturning(pointcut = "@annotation(auditAnnotation)")
	public void audit(JoinPoint joinPoint, AuditKafkaSender auditAnnotation) {
		if (auditAnnotation.enabled()) {
			handler.handle(joinPoint, auditAnnotation.action());
		}
	}

	@SneakyThrows
	@Around("@annotation(auditAnnotation)")
	public Object audit(ProceedingJoinPoint joinPoint, AuditKafka auditAnnotation) {
		if (auditAnnotation.enabled()) {
			handler.handle(joinPoint, auditAnnotation.action());
		}
		return joinPoint.proceed();
	}
}

