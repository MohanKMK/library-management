package com.mohan.sbmongo.service;



import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mohan.sbmongo.exception.BusinessRuleException;
import com.mohan.sbmongo.exception.DuplicateResourceException;
import com.mohan.sbmongo.exception.ResourceNotFoundException;
import com.mohan.sbmongo.exception.ValidationException;
import com.mohan.sbmongo.model.Book;
import com.mohan.sbmongo.repo.BookRepository;

@Service
public class BookService {
    
    @Autowired
    private BookRepository bookRepository;
    
    // Create a new book
    public Book createBook(Book book) {
        // Validate ISBN uniqueness
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new DuplicateResourceException("Book", "ISBN", book.getIsbn());
        }
        
        // Set default values
        book.setAvailableCopies(book.getTotalCopies());
        book.setStatus(Book.BookStatus.AVAILABLE);
        book.setDateAdded(LocalDate.now());
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());
        
        // Generate call number if not provided
        if (book.getCallNumber() == null || book.getCallNumber().isEmpty()) {
            book.setCallNumber(generateCallNumber(book));
        }
        
        // Initialize authors list if null
        if (book.getAuthors() == null) {
            book.setAuthors(new ArrayList<>());
        }
        
        // Initialize keywords list if null
        if (book.getKeywords() == null) {
            book.setKeywords(new ArrayList<>());
        }
        
        Book savedBook = bookRepository.save(book);
        
        System.out.println("📚 Book created: " + savedBook.getTitle() + " (ID: " + savedBook.getId() + ")");
        
        return savedBook;
    }
    
    // Get book by ID
    public Book getBookById(String id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book", "id", id));
    }
    
    // Get book by ISBN
    public Book getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
            .orElseThrow(() -> new ResourceNotFoundException("Book", "ISBN", isbn));
    }
    
    // Update book
    public Book updateBook(String id, Book bookDetails) {
        return bookRepository.findById(id).map(book -> {
            boolean updated = false;
            
            // Update fields if provided
            if (bookDetails.getTitle() != null && !bookDetails.getTitle().equals(book.getTitle())) {
                book.setTitle(bookDetails.getTitle());
                updated = true;
            }
            
            if (bookDetails.getAuthors() != null && !bookDetails.getAuthors().equals(book.getAuthors())) {
                book.setAuthors(bookDetails.getAuthors());
                updated = true;
            }
            
            if (bookDetails.getPublisher() != null && !bookDetails.getPublisher().equals(book.getPublisher())) {
                book.setPublisher(bookDetails.getPublisher());
                updated = true;
            }
            
            if (bookDetails.getPublicationYear() != null && !bookDetails.getPublicationYear().equals(book.getPublicationYear())) {
                book.setPublicationYear(bookDetails.getPublicationYear());
                updated = true;
            }
            
            if (bookDetails.getGenre() != null && !bookDetails.getGenre().equals(book.getGenre())) {
                book.setGenre(bookDetails.getGenre());
                updated = true;
            }
            
            // Update total copies (adjust available copies accordingly)
            if (bookDetails.getTotalCopies() != null && !bookDetails.getTotalCopies().equals(book.getTotalCopies())) {
                int diff = bookDetails.getTotalCopies() - book.getTotalCopies();
                book.setTotalCopies(bookDetails.getTotalCopies());
                book.setAvailableCopies(book.getAvailableCopies() + diff);
                if (book.getAvailableCopies() < 0) {
                    throw new BusinessRuleException("Cannot reduce copies below borrowed count");
                }
                updated = true;
            }
            
            if (bookDetails.getPrice() != null && !bookDetails.getPrice().equals(book.getPrice())) {
                book.setPrice(bookDetails.getPrice());
                updated = true;
            }
            
            if (bookDetails.getDescription() != null && !bookDetails.getDescription().equals(book.getDescription())) {
                book.setDescription(bookDetails.getDescription());
                updated = true;
            }
            
            if (updated) {
                book.setUpdatedAt(LocalDateTime.now());
                System.out.println("📝 Book updated: " + book.getTitle() + " (ID: " + id + ")");
            }
            
            return bookRepository.save(book);
        }).orElseThrow(() -> new ResourceNotFoundException("Book", "id", id));
    }
    
    // Delete book
    public void deleteBook(String id) {
        Book book = getBookById(id);
        
        // Check if book has available copies (can't delete if borrowed)
        if (book.getAvailableCopies() < book.getTotalCopies()) {
            throw new BusinessRuleException("Cannot delete book with borrowed copies");
        }
        
        bookRepository.deleteById(id);
        
        System.out.println("🗑️ Book deleted: " + book.getTitle() + " (ID: " + id + ")");
    }
    
    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    // Search books
    public List<Book> searchBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return bookRepository.findAll();
        }
        return bookRepository.searchByKeyword(keyword.trim());
    }
    
    // Get available books
    public List<Book> getAvailableBooks() {
        return bookRepository.findAvailableBooks();
    }
    
    // Get books by author
    public List<Book> getBooksByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new ValidationException("Author name cannot be empty");
        }
        return bookRepository.findByAuthorNameContaining(author);
    }
    
    // Borrow a book
    public Book borrowBook(String bookId) {
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new ResourceNotFoundException("Book", "id", bookId));
        
        if (book.getAvailableCopies() <= 0) {
            throw new BusinessRuleException("No copies available for borrowing");
        }
        
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        
        if (book.getAvailableCopies() == 0) {
            book.setStatus(Book.BookStatus.BORROWED);
        }
        
        book.setUpdatedAt(LocalDateTime.now());
        
        System.out.println("📥 Book borrowed: " + book.getTitle());
        
        return bookRepository.save(book);
    }
    
    // Return a book
    public Book returnBook(String bookId) {
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new ResourceNotFoundException("Book", "id", bookId));
        
        if (book.getAvailableCopies() >= book.getTotalCopies()) {
            throw new BusinessRuleException("All copies are already available");
        }
        
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        
        if (book.getAvailableCopies() > 0 && book.getStatus() == Book.BookStatus.BORROWED) {
            book.setStatus(Book.BookStatus.AVAILABLE);
        }
        
        book.setUpdatedAt(LocalDateTime.now());
        
        System.out.println("📤 Book returned: " + book.getTitle());
        
        return bookRepository.save(book);
    }
    
    // Get book statistics
    public Map<String, Object> getBookStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        List<Book> allBooks = bookRepository.findAll();
        
        stats.put("totalBooks", allBooks.size());
        stats.put("totalCopies", allBooks.stream().mapToInt(Book::getTotalCopies).sum());
        stats.put("availableCopies", allBooks.stream().mapToInt(Book::getAvailableCopies).sum());
        stats.put("borrowedCopies", allBooks.stream()
            .mapToInt(book -> book.getTotalCopies() - book.getAvailableCopies()).sum());
        
        Map<String, Long> statusCount = allBooks.stream()
            .collect(Collectors.groupingBy(
                book -> book.getStatus().name(),
                Collectors.counting()
            ));
        stats.put("statusDistribution", statusCount);
        
        Map<String, Long> genreCount = allBooks.stream()
            .filter(book -> book.getGenre() != null)
            .collect(Collectors.groupingBy(
                Book::getGenre,
                Collectors.counting()
            ));
        stats.put("genreDistribution", genreCount);
        
        return stats;
    }
    
    // Get all unique authors
    public Set<String> getAllAuthors() {
        List<Book> allBooks = bookRepository.findAll();
        Set<String> allAuthors = new HashSet<>();
        
        for (Book book : allBooks) {
            if (book.getAuthors() != null) {
                allAuthors.addAll(book.getAuthors());
            }
        }
        
        return allAuthors.stream()
            .filter(author -> author != null && !author.trim().isEmpty())
            .sorted()
            .collect(Collectors.toCollection(LinkedHashSet::new));
    }
    
    // Generate call number
    private String generateCallNumber(Book book) {
        String genreCode = "GEN";
        if (book.getGenre() != null && !book.getGenre().isEmpty()) {
            genreCode = book.getGenre().substring(0, Math.min(3, book.getGenre().length())).toUpperCase();
        }
        
        String authorCode = "AUT";
        if (book.getAuthors() != null && !book.getAuthors().isEmpty()) {
            String firstAuthor = book.getAuthors().get(0);
            if (firstAuthor != null && firstAuthor.length() >= 3) {
                authorCode = firstAuthor.substring(0, 3).toUpperCase();
            }
        }
        
        String yearCode = "00";
        if (book.getPublicationYear() != null) {
            String yearStr = String.valueOf(book.getPublicationYear());
            yearCode = yearStr.length() >= 2 ? yearStr.substring(yearStr.length() - 2) : yearStr;
        }
        
        long sequence = bookRepository.count() + 1;
        
        return genreCode + " " + authorCode + " " + yearCode + "." + String.format("%03d", sequence);
    }
}