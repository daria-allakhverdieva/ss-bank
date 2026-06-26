package com.bank.publicinfo.service;

import com.bank.publicinfo.entity.Audit;
import com.bank.publicinfo.repository.AuditRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuditServiceImpl implements AuditService {
    private final AuditRepository auditRepository;
    private final ObjectMapper objectMapper;

    public AuditServiceImpl (AuditRepository auditRepository, ObjectMapper objectMapper) {
        this.auditRepository = auditRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public void logAudit(String entityType, String operationType, Object newEntity, String username) {
        Audit audit = new Audit();
        audit.setEntityType(entityType);
        audit.setOperationType(operationType);
        audit.setCreatedBy(username);
        audit.setCreatedAt(LocalDateTime.now());

        // Сериализуем объект в JSON
        try {
            String json = objectMapper.writeValueAsString(newEntity);
            audit.setNewEntityJson(json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize entity to JSON", e);
        }

        auditRepository.save(audit);
    }
}
