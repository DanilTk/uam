package com.uap.alpha.scheduling.config;

import com.uap.alpha.scheduling.job.BaseJob;
import lombok.RequiredArgsConstructor;
import org.quartz.JobDetail;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.CronTriggerFactoryBean;
import org.springframework.scheduling.quartz.JobDetailFactoryBean;

import static org.quartz.DailyTimeIntervalTrigger.MISFIRE_INSTRUCTION_FIRE_ONCE_NOW;

@Configuration
@RequiredArgsConstructor
public class BaseJobConfig {

	@Value("${spring.application.name:unknown-service}")
	private String applicationName;

	@Value("${application.cron.base-job}")
	private String cronExpression;

	@Bean
	public JobDetailFactoryBean baseJobDetail() {
		JobDetailFactoryBean jobDetailFactory = new JobDetailFactoryBean();
		jobDetailFactory.setJobClass(BaseJob.class);
		jobDetailFactory.setDurability(true);
		jobDetailFactory.setName("baseJob");
		jobDetailFactory.setGroup(applicationName);
		return jobDetailFactory;
	}

	@Bean
	public CronTriggerFactoryBean baseJobTrigger(@Qualifier("baseJobDetail") JobDetail jobDetail) {
		CronTriggerFactoryBean triggerFactoryBean = new CronTriggerFactoryBean();
		triggerFactoryBean.setJobDetail(jobDetail);
		triggerFactoryBean.setName("baseJobTrigger");
		triggerFactoryBean.setGroup(applicationName);
		triggerFactoryBean.setCronExpression(cronExpression);
		triggerFactoryBean.setMisfireInstruction(MISFIRE_INSTRUCTION_FIRE_ONCE_NOW);
		return triggerFactoryBean;
	}
}
