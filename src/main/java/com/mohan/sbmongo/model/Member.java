package com.mohan.sbmongo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Document
@Data
public class Member {

	@Id
	private String id;

	@Indexed(unique = true)
	@Field("member_id") // This is the field we're querying by
	private String memberId; // Custom ID like LIB-2024-001

	private String firstName;
	private String lastName;

	@Indexed(unique = true)
	private String email;

	private String phone;
	private LocalDate dateOfBirth;

	@Field("member_type")
	private MemberType memberType = MemberType.STANDARD;

	public enum MemberType {
		STUDENT, FACULTY, STANDARD, PREMIUM, CHILD
	}

	@Field("membership_start")
	private LocalDate membershipStart;

	@Field("membership_end")
	private LocalDate membershipEnd;

	@Field("max_books_allowed")
	private Integer maxBooksAllowed = 5;

	@Field("current_loans")
	private List<String> currentLoanIds = new ArrayList<>(); // References to Loan documents

	@Field("reserved_books")
	private List<String> reservedBookIds = new ArrayList<>(); // References to Reservation documents

	private Address address;

	@Data
	public static class Address {
		private String street;
		private String city;
		private String state;
		private String zipCode;
		private String country;
	}

	@Field("is_active")
	private Boolean isActive = true;

	@Field("total_fines")
	private Double totalFines = 0.0;

	@Field("paid_fines")
	private Double paidFines = 0.0;

	@Field("created_at")
	private java.time.LocalDateTime createdAt;

	@Field("updated_at")
	private java.time.LocalDateTime updatedAt;

}
