package com.mohan.sbmongo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class BookDTO {
	private String id;

	@NotBlank(message = "ISBN is required")
	private String isbn;

	@NotBlank(message = "Title is required")
	private String title;

	@NotNull(message = "Authors list is required")
	private List<String> authors;

	private String publisher;

	@NotNull(message = "Publication year is required")
	@Positive(message = "Publication year must be positive")
	private Integer publicationYear;

	private String edition;
	private String callNumber;
	private String genre;
	private String language;

	@Positive(message = "Pages must be positive")
	private Integer pages;

	@NotNull(message = "Total copies is required")
	@Positive(message = "Total copies must be positive")
	private Integer totalCopies = 1;

	@NotNull(message = "Available copies is required")
	@PositiveOrZero(message = "Available copies cannot be negative")
	private Integer availableCopies = 1;

	private String status;
	private String location;

	@NotNull(message = "Price is required")
	@Positive(message = "Price must be positive")
	private BigDecimal price;

	private List<String> keywords;
	private String description;
	private String imageUrl;
	private LocalDate dateAdded;

	// For search functionality
	@Data
	public static class BookSearchRequest {
		private String keyword;
		private String author;
		private String genre;
		private Integer publicationYear;
		private BigDecimal minPrice;
		private BigDecimal maxPrice;
		private String status;
		private Integer page = 0;
		private Integer size = 10;
		private String sortBy = "title";
		private String sortDirection = "asc";
	}

	// For update operations
	@Data
	public static class BookUpdateRequest {
		private String title;
		private List<String> authors;
		private String publisher;
		private Integer publicationYear;
		private String edition;
		private String callNumber;
		private String genre;
		private String language;
		private Integer pages;
		private Integer totalCopies;
		private BigDecimal price;
		private List<String> keywords;
		private String description;
		private String imageUrl;
		private String location;
		private String status;
	}

	// For creating new book
	@Data
	public static class BookCreateRequest {
		@NotBlank(message = "ISBN is required")
		private String isbn;

		@NotBlank(message = "Title is required")
		private String title;

		@NotNull(message = "Authors list is required")
		private List<String> authors;

		@NotNull(message = "Publication year is required")
		private Integer publicationYear;

		@NotNull(message = "Total copies is required")
		private Integer totalCopies = 1;

		@NotNull(message = "Price is required")
		private BigDecimal price;

		private String publisher;
		private String genre;
		private String description;
	}
}
