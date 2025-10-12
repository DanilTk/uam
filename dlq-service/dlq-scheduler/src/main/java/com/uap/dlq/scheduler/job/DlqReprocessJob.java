package com.uap.dlq.scheduler.job;

import com.uap.dlq.messaging.domain.service.DlqProcessingService;
import com.uap.shared.audit.annotation.AuditJob;
import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.uap.dlq.messaging.domain.logging.BaseLoggerFactory.getSchedulerLogger;
import static com.uap.shared.audit.model.AuditJobAction.DLQ_REPROCESS_JOB;

@Slf4j
@Component
@AuditJob(action = DLQ_REPROCESS_JOB)
public class DlqReprocessJob implements Job {

	@Autowired
	private DlqProcessingService dlqProcessingService;

	@Override
	public void execute(JobExecutionContext context) {
		getSchedulerLogger().info("Starting DLQ reprocessing job");
		dlqProcessingService.retryDlq();
		getSchedulerLogger().info("DLQ reprocessing job completed successfully");
	}
}
