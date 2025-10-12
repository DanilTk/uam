package com.uap.dlq.scheduler.config;

import jakarta.annotation.PostConstruct;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import static com.uap.dlq.messaging.domain.logging.BaseLoggerFactory.getSchedulerLogger;

@Component
public class QuartzJobCleaner {

	@Value("${backend.schedule.dlq-job.enabled}")
	private boolean reportEnabled;

	@Value("${backend.schedule.dlq-job.job-key}")
	private String jobKeyName;

	private final Scheduler scheduler;

	public QuartzJobCleaner(Scheduler scheduler) {
		this.scheduler = scheduler;
	}

	/**
	 * Cleans up the Quartz job if data synchronization is disabled.
	 * This method is executed automatically after the bean is initialized.
	 *
	 * @throws SchedulerException if an error occurs while interacting with the scheduler
	 */
	@PostConstruct
	public void cleanUpJob() throws SchedulerException {
		if (!reportEnabled) {
			JobKey jobKey = new JobKey(jobKeyName);
			if (scheduler.checkExists(jobKey)) {
				scheduler.deleteJob(jobKey);
				getSchedulerLogger().info("Quartz job removed: {}", jobKey);
			}
		}
	}
}
