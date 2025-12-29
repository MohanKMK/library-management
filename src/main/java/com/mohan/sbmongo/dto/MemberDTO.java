package com.mohan.sbmongo.dto;

import java.time.LocalDate;
import java.util.List;

import com.mohan.sbmongo.model.Member;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class MemberDTO {
	private String id;
	private String memberId;

	@NotBlank(message = "First name is required")
	private String firstName;

	@NotBlank(message = "Last name is required")
	private String lastName;

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	private String email;

	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number should be valid")
	private String phone;

	@NotNull(message = "Date of birth is required")
	private LocalDate dateOfBirth;

	private Member.MemberType memberType;
	private LocalDate membershipStart;
	private LocalDate membershipEnd;
	private Integer maxBooksAllowed;
	private List<String> currentLoanIds;
	private List<String> reservedBookIds;
	private Member.Address address;
	private Boolean isActive;
	private Double totalFines;
	private Double paidFines;

	@Data
	public static class AddressDTO {
		@NotBlank(message = "Street is required")
		private String street;

		@NotBlank(message = "City is required")
		private String city;

		@NotBlank(message = "State is required")
		private String state;

		@NotBlank(message = "Zip code is required")
		private String zipCode;

		@NotBlank(message = "Country is required")
		private String country;
	}

	@Data
	public static class MemberCreateRequest {
		@NotBlank(message = "First name is required")
		private String firstName;

		@NotBlank(message = "Last name is required")
		private String lastName;

		@NotBlank(message = "Email is required")
		@Email(message = "Email should be valid")
		private String email;

		@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number should be valid")
		private String phone;

		@NotNull(message = "Date of birth is required")
		private LocalDate dateOfBirth;

		private Member.MemberType memberType = Member.MemberType.STANDARD;
		private AddressDTO address;
	}

	@Data
	public static class MemberUpdateRequest {
		private String firstName;
		private String lastName;
		private String phone;
		private Member.MemberType memberType;
		private AddressDTO address;
	}

	@Data
	public static class MemberSearchRequest {
		private String keyword;
		private String memberType;
		private Boolean active;
		private Integer page = 0;
		private Integer size = 10;
	}
}