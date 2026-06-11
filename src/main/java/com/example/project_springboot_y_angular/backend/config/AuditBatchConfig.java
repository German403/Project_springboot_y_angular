package com.example.project_springboot_y_angular.backend.config;

import com.example.project_springboot_y_angular.backend.model.AuditLog;
import com.example.project_springboot_y_angular.backend.repository.AuditLogRepository;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.TaskExecutorJobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.List;

@Configuration
@EnableBatchProcessing
public class AuditBatchConfig {

    @Bean
    @StepScope // Hace que no se ejecute al inicio de la aplicacion y que espere sl inicio del step
    public ItemReader<AuditLog> auditReader(AuditLogRepository auditLogRepository) {
        List<AuditLog> logs = auditLogRepository.findByProcessedFalse();
        return new ListItemReader<>(logs);
    }

    // Realmente no se hace nigun proceso en si ya que no es necesario para esta tarea pero para el aprendizaje hago que imprima informacion
    @Bean
    public ItemProcessor<AuditLog, AuditLog> auditProcessor() {
        return log -> {
            System.out.println("PROCESANDO -> " + log.getDetails());
            return log;
        };
    }

    @Bean
    public ItemWriter<AuditLog> auditWriter(AuditLogRepository auditLogRepository) {

        return logs -> {
            for (AuditLog log : logs) {
                log.setProcessed(true);
                auditLogRepository.save(log);
                System.out.println("LOG PROCESADO");
            }
        };
    }

    @Bean
    public Step auditStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            ItemReader<AuditLog> reader,
            ItemProcessor<AuditLog, AuditLog> processor,
            ItemWriter<AuditLog> writer) {

        return new StepBuilder(
                "auditStep",
                jobRepository
        )
                // Sirve para hacer bloques de procesado, en este caso 5,
                // es decir tomaria 5 de la lista haria todo el step y luego cogeria otros 5
                .<AuditLog, AuditLog>chunk(5, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job auditJob(JobRepository jobRepository, Step auditStep) {
        return new JobBuilder(
                "auditJob",
                jobRepository
        )
                .start(auditStep)
                .build();
    }
}



//    @Bean
//    public JobLauncher jobLauncher(JobRepository jobRepository) throws Exception {
//
//        TaskExecutorJobLauncher launcher =
//                new TaskExecutorJobLauncher();
//
//        launcher.setJobRepository(jobRepository);
//
//        launcher.afterPropertiesSet();
//
//        return launcher;
//    }
