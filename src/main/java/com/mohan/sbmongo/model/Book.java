package com.mohan.sbmongo.model;

import java.math.BigDecimal;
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
public class Book {
	@Id
	private String id;

	@Indexed(unique = true)
	private String isbn;

	private String title;

	private List<String> authors;

	private String publisher;

	private Integer publicationYear;

	private String edition;

	@Field("call_number")
	private String callNumber;

	private String genre; // Fiction, Non-fiction, Science, etc.
	private String language;
	private Integer pages;

	@Field("total_copies")
	private Integer totalCopies = 1;

	@Field("available_copies")
	private Integer availableCopies = 1;

	@Field("book_status")
	private BookStatus status = BookStatus.AVAILABLE;

	public enum BookStatus {
		AVAILABLE, BORROWED, RESERVED, UNDER_MAINTENANCE, LOST, DAMAGED
	}

	private String location; // Shelf location
	private BigDecimal price;

	@Field("keywords")
	private List<String> keywords = new ArrayList<>();

	@Field("description")
	private String description;

	@Field("image_url")
	private String imageUrl;

	@Field("date_added")
	private LocalDate dateAdded;

	@Field("created_at")
	private java.time.LocalDateTime createdAt;

	@Field("updated_at")
	private java.time.LocalDateTime updatedAt;
    

}
