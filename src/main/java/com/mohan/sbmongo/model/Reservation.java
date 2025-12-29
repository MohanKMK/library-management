package com.mohan.sbmongo.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Document(collection = "reservations")
public class Reservation {
	@Id
	private String id;

	@Indexed
	private String reservationNumber; // R-2024-001

	@Field("book_id")
	@Indexed
	private String bookId;

	@Field("book_title")
	private String bookTitle;

	@Field("member_id")
	@Indexed
	private String memberId;

	@Field("member_name")
	private String memberName;

	@Field("reservation_date")
	private LocalDate reservationDate;

	@Field("expiry_date")
	private LocalDate expiryDate; // Reservation expires if not picked up

	@Field("status")
	private ReservationStatus status = ReservationStatus.PENDING;

	@Field("notification_sent")
	private Boolean notificationSent = false;

	@Field("pickup_by_date")
	private LocalDate pickupByDate;

	@Field("notes")
	private String notes;

	@Field("created_at")
	private LocalDateTime createdAt;

	public enum ReservationStatus {
		PENDING, AVAILABLE_FOR_PICKUP, COMPLETED, CANCELLED, EXPIRED
	}
}
