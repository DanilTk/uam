package com.uap.shared.audit.config;

import com.uap.shared.audit.annotation.AuditRest;
import com.uap.shared.audit.handler.AuditRestHandler;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import static org.springframework.core.Ordered.HIGHEST_PRECEDENCE;

@Order(HIGHEST_PRECEDENCE)
@Component
@RequiredArgsConstructor
public class AuditRestInterceptor implements HandlerInterceptor {
	private final AuditRestHandler handler;

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
								Exception ex) {
		if (handler instanceof HandlerMethod method) {
			AuditRest classAudit = method.getBeanType().getAnnotation(AuditRest.class);
			if (classAudit != null && classAudit.enabled()) {
				this.handler.handle(request, classAudit.action());
			}
		}
	}
}


