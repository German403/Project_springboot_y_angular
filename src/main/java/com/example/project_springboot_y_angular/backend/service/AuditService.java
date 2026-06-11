package com.example.project_springboot_y_angular.backend.service;

import com.example.project_springboot_y_angular.backend.model.AuditAction;
import com.example.project_springboot_y_angular.backend.model.AuditLog;
import com.example.project_springboot_y_angular.backend.repository.AuditLogRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void log(AuditAction action, int productId) {

        String username =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        String details = action + " - Producto: " + productId + " - Usuario: " + username;

        AuditLog auditLog = new AuditLog(
                action,
                productId,
                username,
                LocalDateTime.now(),
                false,
                details
        );

        System.out.println(auditLog.getUsername());

        auditLogRepository.save(auditLog);
    }
}