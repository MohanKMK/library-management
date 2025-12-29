package com.mohan.sbmongo.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Document(collection = "fines")
public class Fine {
	@Id
	private String id;

	@Indexed
	private String fineNumber; // F-2024-001

	@Field("member_id")
	@Indexed
	private String memberId;

	@Field("member_name")
	private String memberName;

	@Field("loan_id")
	private String loanId;

	@Field("book_title")
	private String bookTitle;

	@Field("fine_date")
	private LocalDate fineDate;

	@Field("amount")
	private Double amount;

	@Field("reason")
	private FineReason reason;

	@Field("description")
	private String description;

	@Field("status")
	private FineStatus status = FineStatus.UNPAID;

	@Field("payment_date")
	private LocalDate paymentDate;

	@Field("payment_method")
	private PaymentMethod paymentMethod;

	@Field("created_at")
	private LocalDateTime createdAt;

	public enum FineReason {
		OVERDUE, DAMAGE, LOST_BOOK, OTHER
	}

	public enum FineStatus {
		UNPAID, PAID, WAIVED, PARTIALLY_PAID
	}

	public enum PaymentMethod {
		CASH, CARD, ONLINE, CHECK
	}
}
