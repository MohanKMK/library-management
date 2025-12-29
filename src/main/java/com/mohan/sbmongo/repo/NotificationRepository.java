package com.mohan.sbmongo.repo;

import com.mohan.sbmongo.model.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificationRepository extends MongoRepository<Notification, String> {

	// Find by notification ID (custom ID)
	Notification findByNotificationId(String notificationId);

	// Find by recipient ID
	List<Notification> findByRecipientId(String recipientId);

	// Find by recipient email
	List<Notification> findByRecipientEmail(String recipientEmail);

	// Find by recipient type
	List<Notification> findByRecipientType(Notification.RecipientType recipientType);

	// Find by type
	List<Notification> findByType(Notification.NotificationType type);

	// Find by status
	List<Notification> findByStatus(Notification.NotificationStatus status);

	// Find by channel
	List<Notification> findByChannel(Notification.Channel channel);

	// Find by priority
	List<Notification> findByPriority(Notification.Priority priority);

	// Find pending notifications
	@Query("{ 'status': 'PENDING' }")
	List<Notification> findPendingNotifications();

	// Find sent notifications
	@Query("{ 'status': 'SENT' }")
	List<Notification> findSentNotifications();

	// Find failed notifications
	@Query("{ 'status': 'FAILED' }")
	List<Notification> findFailedNotifications();

	// Find unread notifications (sent/delivered but not read)
	@Query("{ 'status': { $in: ['SENT', 'DELIVERED'] }, 'readAt': null }")
	List<Notification> findUnreadNotifications();

	// Find unread notifications for recipient
	@Query("{ 'recipientId': ?0, 'status': { $in: ['SENT', 'DELIVERED'] }, 'readAt': null }")
	List<Notification> findUnreadNotificationsByRecipient(String recipientId);

	// Find notifications by related entity
	List<Notification> findByRelatedEntityTypeAndRelatedEntityId(String entityType, String entityId);

	// Find notifications by template
	List<Notification> findByTemplateName(String templateName);

	// Find notifications created between dates
	List<Notification> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

	// Find notifications sent between dates
	List<Notification> findBySentAtBetween(LocalDateTime start, LocalDateTime end);

	// Find scheduled notifications (scheduled for future)
	@Query("{ 'scheduledFor': { $gt: ?0 } }")
	List<Notification> findScheduledNotifications(LocalDateTime currentTime);

	// Find pending notifications due for sending
	@Query("{ 'scheduledFor': { $lte: ?0 }, 'status': 'PENDING' }")
	List<Notification> findPendingNotificationsDue(LocalDateTime currentTime);

	// Count total notifications
	long count();

	// Count by status
	long countByStatus(Notification.NotificationStatus status);

	// Count by type
	long countByType(Notification.NotificationType type);

	// Count by recipient
	long countByRecipientId(String recipientId);

	// Count unread notifications for recipient
	// Count unread notifications for recipient
	@Query(value = "{ 'recipientId': ?0, 'status': { $in: ['SENT', 'DELIVERED'] }, 'readAt': null }", count = true)
	long countUnreadNotificationsByRecipient(String recipientId);

	// Count failed notifications by retry count
	@Query("{ 'status': 'FAILED', 'retryCount': { $lt: ?0 } }")
	long countFailedNotificationsWithRetryLessThan(int maxRetries);

	// Find with pagination
	Page<Notification> findAll(Pageable pageable);

	// Find by recipient ID with pagination
	Page<Notification> findByRecipientId(String recipientId, Pageable pageable);

	// Find by status with pagination
	Page<Notification> findByStatus(Notification.NotificationStatus status, Pageable pageable);

	// Find by type with pagination
	Page<Notification> findByType(Notification.NotificationType type, Pageable pageable);

	// Find pending notifications with pagination
	@Query("{ 'status': 'PENDING' }")
	Page<Notification> findPendingNotifications(Pageable pageable);

	// Find recent notifications (last 7 days)
	@Query("{ 'createdAt': { $gte: ?0 } }")
	List<Notification> findRecentNotifications(LocalDateTime since);

	// Find notifications that need retry (failed with retry count < max)
	@Query("{ 'status': 'FAILED', 'retryCount': { $lt: ?0 } }")
	List<Notification> findNotificationsNeedingRetry(int maxRetries);

	// Find notifications for batch processing
	@Query("{ 'status': 'PENDING', 'scheduledFor': { $lte: ?0 } }")
	List<Notification> findNotificationsReadyForProcessing(LocalDateTime currentTime, Pageable pageable);

	// Find notifications by multiple criteria
	@Query("{ 'type': ?0, 'status': ?1, 'createdAt': { $gte: ?2, $lte: ?3 } }")
	List<Notification> findByTypeAndStatusAndDateRange(Notification.NotificationType type,
			Notification.NotificationStatus status, LocalDateTime startDate, LocalDateTime endDate);

	// Mark notifications as read
	@Query("{ 'recipientId': ?0, 'status': { $in: ['SENT', 'DELIVERED'] }, 'readAt': null }")
	List<Notification> findMarkAsReadCandidates(String recipientId);

	// Check if notification exists for entity
	boolean existsByRelatedEntityTypeAndRelatedEntityIdAndType(String entityType, String entityId,
			Notification.NotificationType type);

	// Find last notification of type for recipient
	@Query(value = "{ 'recipientId': ?0, 'type': ?1 }", sort = "{ 'createdAt': -1 }")
	List<Notification> findLastNotificationByType(String recipientId, Notification.NotificationType type,
			Pageable pageable);
}
