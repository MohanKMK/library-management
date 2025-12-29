package com.mohan.sbmongo.dto;

import java.time.LocalDate;

import com.mohan.sbmongo.model.Fine;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FineDTO {
	private String id;
	private String fineNumber;
	private String memberId;
	private String memberName;
	private String loanId;
	private String bookTitle;
	private LocalDate fineDate;

	@Positive(message = "Amount must be positive")
	private Double amount;

	private Fine.FineReason reason;
	private String description;
	private Fine.FineStatus status;
	private LocalDate paymentDate;
	private Fine.PaymentMethod paymentMethod;

	@Data
	public static class FineCreateRequest {
		@NotBlank(message = "Member ID is required")
		private String memberId;

		@NotBlank(message = "Member name is required")
		private String memberName;

		private String loanId;
		private String bookTitle;

		@NotNull(message = "Amount is required")
		@Positive(message = "Amount must be positive")
		private Double amount;

		@NotNull(message = "Reason is required")
		private Fine.FineReason reason;

		private String description;
	}

	@Data
	public static class FinePaymentRequest {
		@NotBlank(message = "Fine ID is required")
		private String fineId;

		@NotNull(message = "Amount is required")
		@Positive(message = "Amount must be positive")
		private Double amount;

		@NotNull(message = "Payment method is required")
		private Fine.PaymentMethod paymentMethod;
	}

	@Data
	public static class FineWaiveRequest {
		@NotBlank(message = "Fine ID is required")
		private String fineId;

		@NotBlank(message = "Reason is required")
		private String reason;

		@NotBlank(message = "Waived by is required")
		private String waivedBy;
	}

	@Data
	public static class FineSearchRequest {
		private String memberId;
		private String status;
		private LocalDate fromDate;
		private LocalDate toDate;
		private Double minAmount;
		private Double maxAmount;
		private Integer page = 0;
		private Integer size = 10;
	}
}
