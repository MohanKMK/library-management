package com.mohan.sbmongo.repo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.mohan.sbmongo.model.Book;

@Repository
public interface BookRepository extends MongoRepository<Book, String> {

	// Find by ISBN (unique)
	Optional<Book> findByIsbn(String isbn);

	// Find by title (case-insensitive)
	List<Book> findByTitleContainingIgnoreCase(String title);

	// Find by author name (authors is List<String>)
	@Query("{ 'authors': { $regex: ?0, $options: 'i' } }")
	List<Book> findByAuthorNameContaining(String authorName);

	// Find by exact author
	@Query("{ 'authors': ?0 }")
	List<Book> findByExactAuthor(String author);

	// Find by genre
	List<Book> findByGenre(String genre);

	// Find by publication year
	List<Book> findByPublicationYear(Integer publicationYear);

	// Find by publication year range
	List<Book> findByPublicationYearBetween(Integer startYear, Integer endYear);

	// Find by publisher
	List<Book> findByPublisherContainingIgnoreCase(String publisher);

	// Find by book status
	List<Book> findByStatus(Book.BookStatus status);

	// Find available books (availableCopies > 0)
	@Query("{ 'availableCopies': { $gt: 0 } }")
	List<Book> findAvailableBooks();

	// Find low stock books (availableCopies <= 5)
	@Query("{ 'availableCopies': { $lte: 5 } }")
	List<Book> findLowStockBooks();

	// Find books with price range
	List<Book> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

	// Find books added after a date
	List<Book> findByDateAddedAfter(LocalDate date);

	// Find books by keyword in title, description, or authors
	@Query("{ '$or': [ " + "{ 'title': { $regex: ?0, $options: 'i' } }, "
			+ "{ 'description': { $regex: ?0, $options: 'i' } }, " + "{ 'authors': { $regex: ?0, $options: 'i' } }, "
			+ "{ 'keywords': { $regex: ?0, $options: 'i' } } " + "] }")
	List<Book> searchByKeyword(String keyword);

	// Advanced search with multiple criteria
	@Query("{ '$and': [ " + "{ 'title': { $regex: ?0, $options: 'i' } }, "
			+ "{ 'genre': { $regex: ?1, $options: 'i' } }, " + "{ 'authors': { $regex: ?2, $options: 'i' } }, "
			+ "{ 'publicationYear': { $gte: ?3, $lte: ?4 } } " + "] }")
	List<Book> advancedSearch(String title, String genre, String author, Integer startYear, Integer endYear);

	// Count total books
	long count();

	// Count available books
	@Query(value = "{ 'availableCopies': { $gt: 0 } }", count = true)
	long countAvailableBooks();

	// Count by genre
	long countByGenre(String genre);

	// Find with pagination
	Page<Book> findAll(Pageable pageable);

	// Find by status with pagination
	Page<Book> findByStatus(Book.BookStatus status, Pageable pageable);

	// Find available books with pagination
	@Query("{ 'availableCopies': { $gt: 0 } }")
	Page<Book> findAvailableBooks(Pageable pageable);

	// Find most borrowed books (sort by totalCopies - availableCopies)
	@Query(value = "{}", sort = "{ 'totalCopies': -1 }")
	List<Book> findMostBorrowedBooks(Pageable pageable);

	// Find newly added books
	List<Book> findByDateAddedOrderByDateAddedDesc(LocalDate date);

	// Check if ISBN exists
	boolean existsByIsbn(String isbn);

	// Delete by ISBN
	void deleteByIsbn(String isbn);

	@Query("{ 'availableCopies': 0 }")
	List<Book> findOutOfStockBooks();
}
