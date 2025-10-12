package com.uap.dlq.messaging.domain.logging;

import lombok.experimental.UtilityClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.uap.shared.logging.LoggerName.SCHEDULER_LOGGER;

@UtilityClass
public class BaseLoggerFactory {

	public static Logger getSchedulerLogger() {
		return LoggerFactory.getLogger(SCHEDULER_LOGGER.name());
	}

}
