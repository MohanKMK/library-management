package com.mohan.sbmongo.dto;

import java.time.LocalDate;

import com.mohan.sbmongo.model.Reservation;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReservationDTO {
	private String id;
	private String reservationNumber;
	private String bookId;
	private String bookTitle;
	private String memberId;
	private String memberName;
	private LocalDate reservationDate;
	private LocalDate expiryDate;
	private Reservation.ReservationStatus status;
	private Boolean notificationSent;
	private LocalDate pickupByDate;
	private String notes;

	@Data
	public static class ReservationCreateRequest {
		@NotBlank(message = "Book ID is required")
		private String bookId;

		@NotBlank(message = "Member ID is required")
		private String memberId;

		private String notes;
	}

	@Data
	public static class ReservationUpdateRequest {
		private Reservation.ReservationStatus status;
		private String notes;
	}
}