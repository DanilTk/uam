package com.uap.alpha.scheduling.config;

import com.uap.shared.audit.AuditJob;
import com.uap.shared.util.TimeProvider;
import lombok.RequiredArgsConstructor;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AuditJobListener implements JobListener {
	private final TimeProvider timeProvider;

	@Value("${spring.application.name:unknown-service}")
	private String applicationName;

	@Override
	public String getName() {
		return "AuditJobListener";
	}

	@Override
	public void jobToBeExecuted(JobExecutionContext context) {
		JobDetail jobDetail = context.getJobDetail();
		AuditJob auditJob = jobDetail.getJobClass().getAnnotation(AuditJob.class);
		if (auditJob != null) {
			JobDataMap dataMap = context.getMergedJobDataMap();
			LocalDateTime now = timeProvider.getInstant();
			String correlationId = null;//headers.get("X-Correlation-Id", String.class);
			String methodName = "execute";
			String className = jobDetail.getJobClass().getSimpleName();
			String action = auditJob.action().isEmpty()
				? String.format("%s.%s", className, methodName)
				: auditJob.action();
			String userAgent = "quartz scheduler";
			//send to kafka
		}
	}

	@Override
	public void jobExecutionVetoed(JobExecutionContext context) {

	}

	@Override
	public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {

	}
}
