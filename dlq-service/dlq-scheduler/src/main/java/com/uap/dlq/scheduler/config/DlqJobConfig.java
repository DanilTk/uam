package com.uap.dlq.scheduler.config;

import com.uap.dlq.scheduler.job.DlqReprocessJob;
import org.quartz.JobDetail;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.CronTriggerFactoryBean;
import org.springframework.scheduling.quartz.JobDetailFactoryBean;

import static org.quartz.CronTrigger.MISFIRE_INSTRUCTION_FIRE_ONCE_NOW;

@Configuration
public class DlqJobConfig {

	@Value("${backend.schedule.dlq-job.job-key}")
	private String jobKeyName;

	@Value("${backend.schedule.dlq-job.cron}")
	private String cronExpression;

	@Value("${spring.application.name:unknown-service}")
	private String applicationName;

	@Bean
	@ConditionalOnProperty(name = "backend.schedule.dlq-job.enabled", havingValue = "true")
	public JobDetailFactoryBean dlqReprocessJobDetail() {
		JobDetailFactoryBean jobDetailFactory = new JobDetailFactoryBean();
		jobDetailFactory.setJobClass(DlqReprocessJob.class);
		jobDetailFactory.setName(jobKeyName);
		jobDetailFactory.setDurability(true);
		return jobDetailFactory;
	}

	@Bean
	@ConditionalOnProperty(name = "backend.schedule.dlq-job.enabled", havingValue = "true")
	public CronTriggerFactoryBean dlqReprocessJobTrigger(@Qualifier("dlqReprocessJobDetail") JobDetail jobDetail) {
		CronTriggerFactoryBean triggerFactoryBean = new CronTriggerFactoryBean();
		triggerFactoryBean.setJobDetail(jobDetail);
		triggerFactoryBean.setName("exampleJobTrigger");
		triggerFactoryBean.setGroup(applicationName);
		triggerFactoryBean.setCronExpression(cronExpression);
		triggerFactoryBean.setMisfireInstruction(MISFIRE_INSTRUCTION_FIRE_ONCE_NOW);
		return triggerFactoryBean;
	}

}
