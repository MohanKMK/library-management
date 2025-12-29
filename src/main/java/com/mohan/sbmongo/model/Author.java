package com.mohan.sbmongo.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Data
@Document(collection = "authors")
public class Author {
	@Id
	private String id;

	@Indexed(unique = true)
	private String authorCode; // AUT-001, AUT-002, etc.

	private String firstName;
	private String lastName;

	@Field("full_name")
	private String fullName; // Generated: firstName + " " + lastName

	private LocalDate dateOfBirth;
	private LocalDate dateOfDeath;
	private String nationality;

	@Field("biography")
	private String biography;

	@Field("genres")
	private List<String> genres = new ArrayList<>(); // Fiction, Science, Poetry, etc.

	@Field("website")
	private String website;

	@Field("email")
	private String email; // Contact email (if living author)

	@Field("awards")
	private List<String> awards = new ArrayList<>();

	@Field("total_books")
	private Integer totalBooks = 0;

	@Field("is_featured")
	private Boolean isFeatured = false;

	@Field("image_url")
	private String imageUrl; // Author photo

	@Field("created_at")
	private LocalDateTime createdAt;

	@Field("updated_at")
	private LocalDateTime updatedAt;

	// Helper method to get full name
	public String getFullName() {
		if (fullName != null && !fullName.isEmpty()) {
			return fullName;
		}
		return firstName + " " + lastName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	// Helper to update full name automatically
	public void updateFullName() {
		this.fullName = firstName + " " + lastName;
	}
}
