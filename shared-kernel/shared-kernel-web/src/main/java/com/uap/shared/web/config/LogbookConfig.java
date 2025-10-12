package com.uap.shared.web.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.zalando.logbook.Logbook;
import org.zalando.logbook.core.DefaultSink;
import org.zalando.logbook.core.WithoutBodyStrategy;
import org.zalando.logbook.json.JsonHttpLogFormatter;

@Configuration
public class LogbookConfig {

	@Bean
	@Primary
	public Logbook logbook() {
		return Logbook.builder()
			.headerFilter(LogbookGlobalConfig.prepareHeaderFilter())
			.condition(LogbookGlobalConfig.prepareExcludedUrls())
			.sink(new DefaultSink(new JsonHttpLogFormatter(), new LogbookWriter()))
			.build();
	}

	@Bean
	public Logbook withoutBodyLogbook() {
		return Logbook.builder()
			.headerFilter(LogbookGlobalConfig.prepareHeaderFilter())
			.condition(LogbookGlobalConfig.prepareExcludedUrls())
			.sink(new DefaultSink(new JsonHttpLogFormatter(), new LogbookWriter()))
			.strategy(new WithoutBodyStrategy())
			.build();
	}
}
