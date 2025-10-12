package com.uap.dlq.scheduler.config;

import com.uap.shared.audit.config.AuditJobListener;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.springframework.boot.autoconfigure.quartz.QuartzProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.scheduling.quartz.SpringBeanJobFactory;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
public class SchedulerConfig {

	@Bean
	public SchedulerFactoryBean schedulerFactoryBean(DataSource quartzDataSource, QuartzProperties quartzProperties,
													 Trigger[] triggers, JobDetail[] jobDetails,
													 ApplicationContext applicationContext,
													 AuditJobListener auditJobListener) {
		SchedulerFactoryBean factory = new SchedulerFactoryBean();
		factory.setDataSource(quartzDataSource);
		factory.setTriggers(triggers);
		factory.setJobDetails(jobDetails);
		factory.setOverwriteExistingJobs(true);
		factory.setQuartzProperties(getProperties(quartzProperties));
		factory.setJobFactory(springBeanJobFactory(applicationContext));
		factory.setGlobalJobListeners(auditJobListener);

		return factory;
	}

	private Properties getProperties(QuartzProperties quartzProperties) {
		Properties props = new Properties();
		props.putAll(quartzProperties.getProperties());
		return props;
	}

	@Bean
	public SpringBeanJobFactory springBeanJobFactory(ApplicationContext applicationContext) {
		AutowiringSpringBeanJobFactory jobFactory = new AutowiringSpringBeanJobFactory();
		jobFactory.setApplicationContext(applicationContext);
		return jobFactory;
	}
}
