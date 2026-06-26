package com.bank.publicinfo.service;

import org.springframework.stereotype.Service;


public interface AuditService {
    public void logAudit(String entityType, String operationType, Object newEntity, String username);
}
