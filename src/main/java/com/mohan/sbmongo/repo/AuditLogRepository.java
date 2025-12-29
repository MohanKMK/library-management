package com.mohan.sbmongo.repo;

import com.mohan.sbmongo.model.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {

	// Find by user ID
	List<AuditLog> findByUserId(String userId);

	// Find by user type
	List<AuditLog> findByUserType(String userType);

	// Find by username
	List<AuditLog> findByUsername(String username);

	// Find by entity type
	List<AuditLog> findByEntityType(String entityType);

	// Find by entity ID
	List<AuditLog> findByEntityId(String entityId);

	// Find by entity type and ID
	List<AuditLog> findByEntityTypeAndEntityId(String entityType, String entityId);

	// Find by action
	List<AuditLog> findByAction(String action);

	// Find by status
	List<AuditLog> findByStatus(AuditLog.AuditStatus status);

	// Find by IP address
	List<AuditLog> findByIpAddress(String ipAddress);

	// Find by request method
	List<AuditLog> findByRequestMethod(String requestMethod);

	// Find by timestamp range
	List<AuditLog> findByTimestampBetween(LocalDateTime start, LocalDateTime end);

	// Find successful actions
	@Query("{ 'status': 'SUCCESS' }")
	List<AuditLog> findSuccessfulActions();

	// Find failed actions
	@Query("{ 'status': 'FAILED' }")
	List<AuditLog> findFailedActions();

	// Find recent actions (last X hours)
	@Query("{ 'timestamp': { $gte: ?0 } }")
	List<AuditLog> findRecentActions(LocalDateTime since);

	// Find actions for specific user in time range
	@Query("{ 'userId': ?0, 'timestamp': { $gte: ?1, $lte: ?2 } }")
	List<AuditLog> findByUserAndTimeRange(String userId, LocalDateTime start, LocalDateTime end);

	// Find actions by entity in time range
	@Query("{ 'entityType': ?0, 'entityId': ?1, 'timestamp': { $gte: ?2, $lte: ?3 } }")
	List<AuditLog> findByEntityAndTimeRange(String entityType, String entityId, LocalDateTime start, LocalDateTime end);

	// Count total audit logs
	long count();

	// Count by user
	long countByUserId(String userId);

	// Count by entity type
	long countByEntityType(String entityType);

	// Count by action
	long countByAction(String action);

	// Count by status
	long countByStatus(AuditLog.AuditStatus status);

	// Find with pagination
	Page<AuditLog> findAll(Pageable pageable);

	// Find by user ID with pagination
	Page<AuditLog> findByUserId(String userId, Pageable pageable);

	// Find by entity type with pagination
	Page<AuditLog> findByEntityType(String entityType, Pageable pageable);

	// Find by action with pagination
	Page<AuditLog> findByAction(String action, Pageable pageable);

	// Find recent logs with pagination (sorted by timestamp desc)
	@Query(value = "{}", sort = "{ 'timestamp': -1 }")
	Page<AuditLog> findRecentLogs(Pageable pageable);

	// Find logs for reporting
	@Query("{ 'timestamp': { $gte: ?0, $lte: ?1 } }")
	Page<AuditLog> findLogsForPeriod(LocalDateTime start, LocalDateTime end, Pageable pageable);

	// Find top users by activity count
	@Query(value = "{}", sort = "{ 'userId': 1 }")
	List<AuditLog> findAllGroupByUser();

	// Find most frequent actions
	@Query(value = "{}", sort = "{ 'action': 1 }")
	List<AuditLog> findAllGroupByAction();

	// Check if action exists for entity
	boolean existsByEntityTypeAndEntityIdAndAction(String entityType, String entityId, String action);

	// Find last action for entity
	@Query(value = "{ 'entityType': ?0, 'entityId': ?1 }", sort = "{ 'timestamp': -1 }")
	List<AuditLog> findLastActionForEntity(String entityType, String entityId, Pageable pageable);
}