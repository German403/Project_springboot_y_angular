package com.example.project_springboot_y_angular.backend.repository;


import com.example.project_springboot_y_angular.backend.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Integer> {

    List<AuditLog> findByProcessedFalse();

}