package com.uap.shared.web.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

import static com.google.common.net.HttpHeaders.X_FORWARDED_FOR;
import static com.uap.shared.constant.AppConstant.CORRELATION_ID_HEADER;
import static com.uap.shared.constant.AppConstant.IP;
import static com.uap.shared.constant.AppConstant.REAL_IP;
import static com.uap.shared.constant.AppConstant.REQUEST_ID_HEADER;
import static org.springframework.core.Ordered.HIGHEST_PRECEDENCE;

@Component
@Order(HIGHEST_PRECEDENCE)
public class CorrelationIdFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException,
		ServletException {

		if (request instanceof HttpServletRequest && response instanceof HttpServletResponse) {
			HttpServletRequest httpRequest = (HttpServletRequest) request;
			HttpServletResponse httpResponse = (HttpServletResponse) response;

			String correlationId = httpRequest.getHeader(CORRELATION_ID_HEADER);
			if (StringUtils.isBlank(correlationId)) {
				correlationId = UUID.randomUUID().toString();
			}

			MDC.put(CORRELATION_ID_HEADER, correlationId);
			httpResponse.setHeader(CORRELATION_ID_HEADER, correlationId);

			String requestId = httpRequest.getHeader(REQUEST_ID_HEADER);
			if (StringUtils.isBlank(requestId)) {
				requestId = UUID.randomUUID().toString();
			}

			MDC.put(REQUEST_ID_HEADER, requestId);
			httpResponse.setHeader(REQUEST_ID_HEADER, requestId);

			String requestIp = extractClientIp(httpRequest);
			MDC.put(IP, requestIp);
		}

		try {
			chain.doFilter(request, response);
		} finally {
			MDC.clear();
		}
	}

	private String extractClientIp(HttpServletRequest request) {
		String xff = request.getHeader(X_FORWARDED_FOR);
		if (StringUtils.isNotBlank(xff)) {
			return xff.split(",")[0].trim();
		}

		String xri = request.getHeader(REAL_IP);
		if (StringUtils.isNotBlank(xri)) {
			return xri.trim();
		}

		return request.getRemoteAddr();
	}
}
