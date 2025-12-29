package com.mohan.sbmongo.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@Document(collection = "audit_logs")
public class AuditLog {
    @Id
    private String id;
    
    @Indexed
    private String action; // CREATE, UPDATE, DELETE, LOGIN, LOGOUT, BORROW, RETURN, etc.
    
    @Field("entity_type")
    private String entityType; // BOOK, MEMBER, LOAN, FINE, etc.
    
    @Field("entity_id")
    @Indexed
    private String entityId;
    
    @Field("user_id")
    @Indexed
    private String userId; // Librarian or Member ID who performed action
    
    @Field("user_type")
    private String userType; // LIBRARIAN, MEMBER, SYSTEM
    
    @Field("username")
    private String username; // Email or username
    
    @Field("description")
    private String description;
    
    @Field("ip_address")
    private String ipAddress;
    
    @Field("user_agent")
    private String userAgent; // Browser/device info
    
    @Field("changes")
    private Map<String, Object> changes; // Before/after changes (for updates)
    
    @Field("status")
    private AuditStatus status = AuditStatus.SUCCESS;
    
    @Field("error_message")
    private String errorMessage; // If action failed
    
    @Field("session_id")
    private String sessionId;
    
    @Field("timestamp")
    @Indexed
    private LocalDateTime timestamp;
    
    @Field("request_method")
    private String requestMethod; // GET, POST, PUT, DELETE
    
    @Field("request_url")
    private String requestUrl;
    
    @Field("duration_ms")
    private Long durationMs; // How long the action took
    
    public enum AuditStatus {
        SUCCESS, FAILED, WARNING
    }
}
