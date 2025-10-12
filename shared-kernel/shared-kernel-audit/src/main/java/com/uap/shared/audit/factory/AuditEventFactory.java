package com.uap.shared.audit.factory;

import com.uap.avro.audit.CreateAuditTrailEvent;
import com.uap.shared.audit.model.AuditEventStatus;
import com.uap.shared.audit.model.AuditJobAction;
import com.uap.shared.audit.model.AuditRestAction;
import com.uap.shared.model.ProcessingStep;
import com.uap.shared.observability.MDCHandler;
import com.uap.shared.util.TimeProvider;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.uap.shared.constant.AppConstant.CORRELATION_ID_HEADER;
import static com.uap.shared.constant.AppConstant.IP;
import static com.uap.shared.constant.AppConstant.SYSTEM_USER;
import static com.uap.shared.constant.AppConstant.UNKNOWN;
import static com.uap.shared.constant.AppConstant.USER_EMAIL_HEADER;

@Component
@RequiredArgsConstructor
public class AuditEventFactory {
	private static final String WEB_AGENT = "web";
	private static final String SCHEDULER_AGENT = "scheduler";
	private static final String KAFKA_AGENT = "kafka";

	private final TimeProvider timeProvider;

	@Value("${spring.application.name:unknown-service}")
	private String applicationName;

	public CreateAuditTrailEvent buildJobAuditEvent(AuditJobAction action, AuditEventStatus auditEventStatus) {
		return CreateAuditTrailEvent.newBuilder()
			.setUserId(SYSTEM_USER)
			.setAction(action.name())
			.setUserName(SYSTEM_USER)
			.setStatus(auditEventStatus.name())
			.setUserAgent(SCHEDULER_AGENT)
			.setServiceName(applicationName)
			.setCorrelationId(MDCHandler.getCorrelationId())
			.setActionDate(timeProvider.getInstant())
			.build();
	}

	public CreateAuditTrailEvent buildMessagingAuditEvent(GenericMessage<?> message, ProcessingStep action) {
		MessageHeaders headers = message.getHeaders();
		String correlationId = headers.get(CORRELATION_ID_HEADER, String.class);
		String sourceIp = headers.get(IP, String.class);

		return CreateAuditTrailEvent.newBuilder()
			.setAction(action.name())
			.setSourceIp(sourceIp)
			.setUserAgent(KAFKA_AGENT)
			.setServiceName(applicationName)
			.setCorrelationId(correlationId)
			.setActionDate(timeProvider.getInstant())
			.build();
	}

	public CreateAuditTrailEvent buildRestAuditEvent(HttpServletRequest request, AuditRestAction action) {
		String username = getUsername(request);
		String sourceIp = request.getRemoteAddr();
		String path = request.getRequestURI() != null ? request.getRequestURI() : null;
		String query = request.getQueryString() != null ? "?" + request.getQueryString() : null;
		Object attributeStatusCode = request.getAttribute("javax.servlet.error.status_code");
		String statusCode = attributeStatusCode != null ? attributeStatusCode.toString() : null;
		Object attributeErrorMessage = request.getAttribute("javax.servlet.error.message");
		String errorMessage = attributeErrorMessage != null ? attributeErrorMessage.toString() : null;
		String clientAgent = request.getHeader("User-Agent");
		String requestMethod = request.getMethod() != null ? request.getMethod() : "UNKNOWN";
		String requestPath = query == null ? path : path + query;

		return CreateAuditTrailEvent.newBuilder()
			.setUserId(username)
			.setAction(action.name())
			.setUserName(username)
			.setUserAgent(WEB_AGENT)
			.setServiceName(applicationName)
			.setCorrelationId(MDCHandler.getCorrelationId())
			.setActionDate(timeProvider.getInstant())
			.setSourceIp(sourceIp)
			.setStatus(statusCode)
			.setErrorMessage(errorMessage)
			.setRequestPath(requestPath)
			.setRequestMethod(requestMethod)
			.setClientAgent(clientAgent)
			.build();

	}

	private String extractField(String json, String fieldName, String optionalDefault) {
		String regex = "\"" + fieldName + "\"\\s*:\\s*\"([^\"]+)\"";
		Matcher matcher = Pattern.compile(regex).matcher(json);

		return matcher.find() ? matcher.group(1) : optionalDefault;
	}

	private String getUsername(HttpServletRequest request) {
		String username = request.getHeader(USER_EMAIL_HEADER);
		if (username == null) {
			return UNKNOWN;
		}

		return username;
	}
}


