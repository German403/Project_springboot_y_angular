package com.example.project_springboot_y_angular.backend.service;

import com.example.project_springboot_y_angular.backend.repository.AuditLogRepository;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

//TODO: tras el correcto funcionamiento del spring scheduler intentar escalarlo a spring batch
@Service
public class AuditScheduler {

    // private final AuditLogRepository auditLogRepository;

    private final JobLauncher jobLauncher;

    @Qualifier("auditJob")
    private final Job auditJob;

    public AuditScheduler(
            JobLauncher jobLauncher,
            Job auditJob) {

        this.jobLauncher = jobLauncher;
        this.auditJob = auditJob;
    }

    @Scheduled(fixedDelay = 60000)
    public void runBatch() throws Exception {

        System.out.println("=== EJECUTANDO AUDITORIA ===");

        JobParameters params =
                new JobParametersBuilder()
                        .addLong(
                                "time",
                                System.currentTimeMillis()
                        )
                        .toJobParameters();

        jobLauncher.run(
                auditJob,
                params
        );
    }

    // fixedRate: Cuenta desde el inicio de la ejecución anterior = Inicio ----20s---- Inicio ----20s---- Inicio
    // fixedDelay: Cuenta desde el final de la ejecución anterior = Inicio -> Fin -> 20s -> Inicio -> Fin -> 20s
//    @Scheduled(fixedDelay = 60000)
//    public void processAuditLogs() {
//
//        System.out.println("=== EJECUTANDO AUDITORIA ===");
//
//        auditLogRepository.findByProcessedFalse()
//                .forEach(log -> {
//
//                    System.out.println(log.getDetails());
//
//                    log.setProcessed(true);
//
//                    auditLogRepository.save(log);
//                });
//    }
}