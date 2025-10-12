package com.uap.alpha.domain.config;

import com.uap.alpha.domain.client.OmegaServiceClient;
import com.uap.shared.observability.MDCHandler;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.zalando.logbook.Logbook;
import org.zalando.logbook.spring.webflux.LogbookExchangeFilterFunction;

import static com.uap.shared.constant.AppConstant.CORRELATION_ID_HEADER;

@Configuration
public class WebClientConfig {

	@Value("${backend.client-url.omega-service}")
	private String bServiceUrl;

	@Bean
	public OmegaServiceClient serviceBWebClient(@Qualifier("withoutBodyLogbook") Logbook logbook) {
		WebClient webClient = getWebClient(logbook);
		HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(WebClientAdapter.create(webClient))
			.build();
		return factory.createClient(OmegaServiceClient.class);
	}

	public WebClient getWebClient(Logbook logbook) {
		return WebClient.builder()
			.baseUrl(bServiceUrl)
			.filter(correlationIdFilter())
			.filter(new LogbookExchangeFilterFunction(logbook))
			.build();
	}

	private ExchangeFilterFunction correlationIdFilter() {
		return (clientRequest, next) -> {

			String correlationId = MDCHandler.getOrCreateCorrelationId();

			ClientRequest newRequest = ClientRequest.from(clientRequest)
				.header(CORRELATION_ID_HEADER, correlationId)
				.build();

			return next.exchange(newRequest);
		};
	}
}
