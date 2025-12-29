package com.mohan.sbmongo.dto;

import java.time.LocalDate;
import java.util.List;

import com.mohan.sbmongo.model.Librarian;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class LibrarianDTO {
	private String id;
	private String employeeId;

	@NotBlank(message = "First name is required")
	private String firstName;

	@NotBlank(message = "Last name is required")
	private String lastName;

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	private String email;

	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number should be valid")
	private String phone;

	private LocalDate hireDate;
	private String position;
	private String department;
	private Boolean isActive;
	private String username;
	private Librarian.Role role;
	private List<String> permissions;

	@Data
	public static class LibrarianCreateRequest {
		@NotBlank(message = "First name is required")
		private String firstName;

		@NotBlank(message = "Last name is required")
		private String lastName;

		@NotBlank(message = "Email is required")
		@Email(message = "Email should be valid")
		private String email;

		@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number should be valid")
		private String phone;

		@NotBlank(message = "Username is required")
		private String username;

		@NotBlank(message = "Password is required")
		private String password;

		private String position;
		private String department;
		private Librarian.Role role = Librarian.Role.LIBRARIAN;
	}

	@Data
	public static class LibrarianUpdateRequest {
		private String firstName;
		private String lastName;
		private String phone;
		private String position;
		private String department;
		private Librarian.Role role;
		private Boolean isActive;
	}

	@Data
	public static class LoginRequest {
		@NotBlank(message = "Username is required")
		private String username;

		@NotBlank(message = "Password is required")
		private String password;
	}

	@Data
	public static class LoginResponse {
		private String token;
		private String tokenType = "Bearer";
		private LibrarianDTO librarian;
		private List<String> permissions;
		private LocalDate expiryDate;

		public LoginResponse(String token, LibrarianDTO librarian) {
			this.token = token;
			this.librarian = librarian;
		}
	}

	@Data
	public static class ChangePasswordRequest {
		@NotBlank(message = "Old password is required")
		private String oldPassword;

		@NotBlank(message = "New password is required")
		@Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$", message = "Password must be at least 8 characters with letters and numbers")
		private String newPassword;

		@NotBlank(message = "Confirm password is required")
		private String confirmPassword;
	}
}
