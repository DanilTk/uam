package com.uap.alpha.scheduling.job;

import com.uap.shared.config.AuditJob;
import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class BaseJob implements Job {

	@Override
	@AuditJob(action = "AUDIT_JOB")
	public void execute(JobExecutionContext context) {
		log.info("Starting Demo Job.");
	}
}
