package com.mohan.sbmongo.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@Document(collection = "notifications")
public class Notification {
    @Id
    private String id;
    
    @Indexed
    private String notificationId; // Custom ID: NOT-2024-001
    
    @Field("type")
    private NotificationType type;
    
    @Field("recipient_id")
    @Indexed
    private String recipientId; // Member or Librarian ID
    
    @Field("recipient_type")
    private RecipientType recipientType; // MEMBER, LIBRARIAN, ALL
    
    @Field("recipient_email")
    private String recipientEmail;
    
    @Field("recipient_name")
    private String recipientName;
    
    @Field("subject")
    private String subject;
    
    @Field("message")
    private String message;
    
    @Field("priority")
    private Priority priority = Priority.MEDIUM;
    
    @Field("status")
    private NotificationStatus status = NotificationStatus.PENDING;
    
    @Field("channel")
    private Channel channel = Channel.EMAIL; // Where to send
    
    @Field("sent_at")
    private LocalDateTime sentAt;
    
    @Field("read_at")
    private LocalDateTime readAt;
    
    @Field("created_at")
    private LocalDateTime createdAt;
    
    @Field("scheduled_for")
    private LocalDateTime scheduledFor; // For scheduled notifications
    
    @Field("template_name")
    private String templateName; // Email template
    
    @Field("template_data")
    private Map<String, Object> templateData; // Data for template
    
    @Field("related_entity_type")
    private String relatedEntityType; // BOOK, LOAN, FINE, etc.
    
    @Field("related_entity_id")
    private String relatedEntityId;
    
    @Field("retry_count")
    private Integer retryCount = 0;
    
    @Field("error_message")
    private String errorMessage;
    
    public enum NotificationType {
        DUE_REMINDER,
        OVERDUE_ALERT,
        RESERVATION_AVAILABLE,
        RESERVATION_EXPIRED,
        MEMBERSHIP_EXPIRY,
        MEMBERSHIP_RENEWED,
        NEW_BOOK_ARRIVAL,
        FINE_ISSUED,
        FINE_PAID,
        ACCOUNT_ACTIVATED,
        ACCOUNT_DEACTIVATED,
        PASSWORD_RESET,
        WELCOME,
        SYSTEM_ALERT,
        PROMOTIONAL
    }
    
    public enum RecipientType {
        MEMBER,
        LIBRARIAN,
        ALL_MEMBERS,
        ALL_LIBRARIANS,
        SPECIFIC_GROUP
    }
    
    public enum Priority {
        LOW, MEDIUM, HIGH, URGENT
    }
    
    public enum NotificationStatus {
        PENDING,
        SENT,
        DELIVERED,
        READ,
        FAILED,
        CANCELLED
    }
    
    public enum Channel {
        EMAIL,
        SMS,
        PUSH,
        IN_APP,
        ALL
    }
}
