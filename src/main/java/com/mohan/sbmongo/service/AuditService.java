package com.mohan.sbmongo.service;

import com.mohan.sbmongo.model.AuditLog;
import com.mohan.sbmongo.repo.AuditLogRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class AuditService {
    
    @Autowired
    private AuditLogRepository auditLogRepository;
    
    public void logAction(String action, String entityType, String entityId, String description) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setEntityType(entityType);
        log.setEntityId(entityId);
        log.setDescription(description);
        log.setUserId("SYSTEM"); // Default for system-initiated actions
        log.setUserType("SYSTEM");
        log.setUsername("system");
        log.setStatus(AuditLog.AuditStatus.SUCCESS);
        log.setTimestamp(LocalDateTime.now());
        log.setIpAddress("127.0.0.1");
        log.setRequestMethod("INTERNAL");
        
        auditLogRepository.save(log);
    }
    
    public void logAction(String action, String entityType, String entityId, 
                         String userId, String userType, String username, 
                         String description) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setEntityType(entityType);
        log.setEntityId(entityId);
        log.setUserId(userId);
        log.setUserType(userType);
        log.setUsername(username);
        log.setDescription(description);
        log.setStatus(AuditLog.AuditStatus.SUCCESS);
        log.setTimestamp(LocalDateTime.now());
        log.setIpAddress("127.0.0.1");
        log.setRequestMethod("API");
        
        auditLogRepository.save(log);
    }
}
