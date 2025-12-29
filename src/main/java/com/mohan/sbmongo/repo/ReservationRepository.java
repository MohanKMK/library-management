
package com.mohan.sbmongo.repo;

import com.mohan.sbmongo.model.Reservation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends MongoRepository<Reservation, String> {

	// Find by reservation number
	Optional<Reservation> findByReservationNumber(String reservationNumber);

	// Find by member ID
	List<Reservation> findByMemberId(String memberId);

	// Find by book ID
	List<Reservation> findByBookId(String bookId);

	// Find by status
	List<Reservation> findByStatus(Reservation.ReservationStatus status);

	// Find pending reservations
	@Query("{ 'status': 'PENDING' }")
	List<Reservation> findPendingReservations();

	// Find available for pickup reservations
	@Query("{ 'status': 'AVAILABLE_FOR_PICKUP' }")
	List<Reservation> findAvailableForPickup();

	// Find expired reservations (expiry date passed and still pending)
	@Query("{ 'expiryDate': { $lt: ?0 }, 'status': 'PENDING' }")
	List<Reservation> findExpiredReservations(LocalDate date);

	// Find reservations expiring soon (within X days)
	@Query("{ 'expiryDate': { $gte: ?0, $lte: ?1 }, 'status': 'PENDING' }")
	List<Reservation> findReservationsExpiringBetween(LocalDate startDate, LocalDate endDate);

	// Find by reservation date range
	List<Reservation> findByReservationDateBetween(LocalDate startDate, LocalDate endDate);

	// Find by member and book
	Optional<Reservation> findByMemberIdAndBookId(String memberId, String bookId);

	// Find active reservation by member and book (pending or available)
	@Query("{ 'memberId': ?0, 'bookId': ?1, 'status': { $in: ['PENDING', 'AVAILABLE_FOR_PICKUP'] } }")
	Optional<Reservation> findActiveReservationByMemberAndBook(String memberId, String bookId);

	// Find reservations for a book with specific status
	List<Reservation> findByBookIdAndStatus(String bookId, Reservation.ReservationStatus status);

	// Count total reservations
	long count();

	// Count by status
	long countByStatus(Reservation.ReservationStatus status);

	// Count pending reservations for a book
	long countByBookIdAndStatus(String bookId, Reservation.ReservationStatus status);

	// Count reservations by member
	long countByMemberId(String memberId);

	// Find with pagination
	Page<Reservation> findAll(Pageable pageable);

	// Find by member ID with pagination
	Page<Reservation> findByMemberId(String memberId, Pageable pageable);

	// Find by status with pagination
	Page<Reservation> findByStatus(Reservation.ReservationStatus status, Pageable pageable);

	// Find pending reservations with pagination
	@Query("{ 'status': 'PENDING' }")
	Page<Reservation> findPendingReservations(Pageable pageable);

	// Find reservations that need notification (not sent yet)
	@Query("{ 'notificationSent': false, 'status': 'AVAILABLE_FOR_PICKUP' }")
	List<Reservation> findReservationsNeedingNotification();

	// Check if book has pending reservations
	@Query("{ 'bookId': ?0, 'status': 'PENDING' }")
	boolean existsPendingReservationForBook(String bookId);

	// Find all reservations ordered by reservation date
	@Query(value = "{}", sort = "{ 'reservationDate': -1 }")
	List<Reservation> findAllByOrderByReservationDateDesc();
}