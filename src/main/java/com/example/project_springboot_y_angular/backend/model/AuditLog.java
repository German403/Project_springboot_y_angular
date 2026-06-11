package com.example.project_springboot_y_angular.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    private AuditAction action;

    private int productId;
    private String username;
    private LocalDateTime createdAt;
    private boolean processed;
    private String details;

    public AuditLog() {}

    public AuditLog(
            AuditAction action,
            int productId,
            String username,
            LocalDateTime createdAt,
            boolean processed,
            String details) {

        this.action = action;
        this.productId = productId;
        this.username = username;
        this.createdAt = createdAt;
        this.processed = processed;
        this.details = details;
    }

    public boolean isProcessed() {
        return processed;
    }

    public void setProcessed(boolean processed) {
        this.processed = processed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public AuditAction getAction() {
        return action;
    }

    public void setAction(AuditAction action) {
        this.action = action;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDetails() { return details; }

    public void setDetails(String details) {
        this.details = details;
    }
}