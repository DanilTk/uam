package com.uap.shared.audit.config;

import com.uap.shared.audit.annotation.AuditJob;
import com.uap.shared.audit.handler.AuditJobHandler;
import com.uap.shared.observability.MDCHandler;
import lombok.RequiredArgsConstructor;
import org.quartz.JobDetail;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditJobListener implements JobListener {
	private final AuditJobHandler handler;

	@Override
	public String getName() {
		return AuditJobListener.class.getSimpleName();
	}

	@Override
	public void jobToBeExecuted(JobExecutionContext context) {
		JobDetail jobDetail = context.getJobDetail();
		AuditJob auditJob = jobDetail.getJobClass().getAnnotation(AuditJob.class);
		if (auditJob != null) {
			MDCHandler.generateCorrelationId();
			handler.handleStart(auditJob);
		}
	}

	@Override
	public void jobExecutionVetoed(JobExecutionContext context) {
		//ignore
	}

	@Override
	public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {
		JobDetail jobDetail = context.getJobDetail();
		AuditJob auditJob = jobDetail.getJobClass().getAnnotation(AuditJob.class);
		if (auditJob != null) {
			handler.handleEnd(auditJob);
		}
	}
}


