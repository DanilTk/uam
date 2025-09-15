package com.uap.shared.web.config;

import org.zalando.logbook.HeaderFilter;
import org.zalando.logbook.HttpRequest;
import org.zalando.logbook.core.Conditions;
import org.zalando.logbook.core.HeaderFilters;

import java.util.function.Predicate;

import static com.google.common.net.HttpHeaders.DNT;
import static com.google.common.net.HttpHeaders.KEEP_ALIVE;
import static com.google.common.net.HttpHeaders.SEC_CH_UA;
import static com.google.common.net.HttpHeaders.SEC_CH_UA_MOBILE;
import static com.google.common.net.HttpHeaders.SEC_CH_UA_PLATFORM;
import static com.google.common.net.HttpHeaders.SEC_FETCH_MODE;
import static com.google.common.net.HttpHeaders.SEC_FETCH_SITE;
import static com.google.common.net.HttpHeaders.X_CONTENT_TYPE_OPTIONS;
import static com.google.common.net.HttpHeaders.X_FORWARDED_FOR;
import static com.google.common.net.HttpHeaders.X_FORWARDED_PORT;
import static com.google.common.net.HttpHeaders.X_FORWARDED_PROTO;
import static com.google.common.net.HttpHeaders.X_FRAME_OPTIONS;
import static com.google.common.net.HttpHeaders.X_XSS_PROTECTION;
import static jakarta.websocket.HandshakeResponse.SEC_WEBSOCKET_ACCEPT;
import static jakarta.websocket.server.HandshakeRequest.SEC_WEBSOCKET_EXTENSIONS;
import static jakarta.websocket.server.HandshakeRequest.SEC_WEBSOCKET_KEY;
import static jakarta.websocket.server.HandshakeRequest.SEC_WEBSOCKET_PROTOCOL;
import static jakarta.websocket.server.HandshakeRequest.SEC_WEBSOCKET_VERSION;
import static org.springframework.http.HttpHeaders.ACCEPT_ENCODING;
import static org.springframework.http.HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.http.HttpHeaders.CONNECTION;
import static org.springframework.http.HttpHeaders.COOKIE;
import static org.springframework.http.HttpHeaders.EXPIRES;
import static org.springframework.http.HttpHeaders.PRAGMA;
import static org.springframework.http.HttpHeaders.REFERER;
import static org.springframework.http.HttpHeaders.SERVER;
import static org.springframework.http.HttpHeaders.SET_COOKIE;
import static org.springframework.http.HttpHeaders.TRANSFER_ENCODING;
import static org.springframework.http.HttpHeaders.UPGRADE;
import static org.springframework.http.HttpHeaders.USER_AGENT;
import static org.springframework.http.HttpHeaders.VARY;
import static org.zalando.logbook.core.Conditions.contentType;
import static org.zalando.logbook.core.Conditions.requestTo;

public class LogbookGlobalConfig {

	public static HeaderFilter prepareHeaderFilter() {
		return HeaderFilters.removeHeaders(
			PRAGMA,
			CONNECTION,
			ACCEPT_ENCODING,
			TRANSFER_ENCODING,
			AUTHORIZATION,
			SET_COOKIE,
			COOKIE,
			VARY,
			SERVER,
			REFERER,
			EXPIRES,
			USER_AGENT,
			UPGRADE,
			ACCESS_CONTROL_ALLOW_CREDENTIALS,
			DNT,
			X_XSS_PROTECTION,
			X_FRAME_OPTIONS,
			X_CONTENT_TYPE_OPTIONS,
			SEC_CH_UA,
			SEC_CH_UA_PLATFORM,
			SEC_CH_UA_MOBILE,
			SEC_FETCH_SITE,
			SEC_FETCH_MODE,
			X_FORWARDED_PORT,
			X_FORWARDED_FOR,
			X_FORWARDED_PROTO,
			SEC_WEBSOCKET_PROTOCOL,
			SEC_WEBSOCKET_ACCEPT,
			SEC_WEBSOCKET_VERSION,
			SEC_WEBSOCKET_EXTENSIONS,
			SEC_WEBSOCKET_KEY,
			KEEP_ALIVE
		);
	}

	public static Predicate<HttpRequest> prepareExcludedUrls() {
		return Conditions.exclude(
			requestTo("/management/**"),
			requestTo("/api-docs/**"),
			requestTo("/swagger-ui/**"),
			requestTo("/actuator/**"),
			requestTo("/v3/api-docs/**"),
			requestTo("/login-options/**"),
			requestTo("/application-logout/**"),
			requestTo("/error/**"),
			contentType("application/octet-stream")
		);
	}
}
