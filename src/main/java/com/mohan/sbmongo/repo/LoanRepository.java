package com.mohan.sbmongo.repo;


import com.mohan.sbmongo.model.Loan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends MongoRepository<Loan, String> {
    
    // Find by loan number (custom ID)
    Optional<Loan> findByLoanNumber(String loanNumber);
    
    // Find by member ID
    List<Loan> findByMemberId(String memberId);
    
    // Find by book ID
    List<Loan> findByBookId(String bookId);
    
    // Find by status
    List<Loan> findByStatus(Loan.LoanStatus status);
    
    // Find active loans (not returned)
    @Query("{ 'status': 'ACTIVE' }")
    List<Loan> findActiveLoans();
    
    // Find overdue loans (due date passed and still active)
    @Query("{ 'dueDate': { $lt: ?0 }, 'status': 'ACTIVE' }")
    List<Loan> findOverdueLoans(LocalDate date);
    
    // Find loans due on a specific date
    List<Loan> findByDueDate(LocalDate dueDate);
    
    // Find loans due within X days
    @Query("{ 'dueDate': { $gte: ?0, $lte: ?1 }, 'status': 'ACTIVE' }")
    List<Loan> findLoansDueBetween(LocalDate startDate, LocalDate endDate);
    
    // Find loans by loan date range
    List<Loan> findByLoanDateBetween(LocalDate startDate, LocalDate endDate);
    
    // Find loans by return date range
    List<Loan> findByReturnDateBetween(LocalDate startDate, LocalDate endDate);
    
    // Find loans by actual return date range
    List<Loan> findByActualReturnDateBetween(LocalDate startDate, LocalDate endDate);
    
    // Find loans with unpaid fines
    @Query("{ 'fineAmount': { $gt: 0 }, 'finePaid': false }")
    List<Loan> findLoansWithUnpaidFines();
    
    // Find loans issued by a specific librarian
    List<Loan> findByIssuedBy(String issuedBy);
    
    // Find loans received by a specific librarian
    List<Loan> findByReceivedBy(String receivedBy);
    
    // Find active loans for a member
    @Query("{ 'memberId': ?0, 'status': 'ACTIVE' }")
    List<Loan> findActiveLoansByMember(String memberId);
    
    // Find active loans for a book
    @Query("{ 'bookId': ?0, 'status': 'ACTIVE' }")
    List<Loan> findActiveLoansByBook(String bookId);
    
    // Count total loans
    long count();
    
    // Count active loans
    @Query(value = "{ 'status': 'ACTIVE' }", count = true)
    long countActiveLoans();
    
    // Count overdue loans
    @Query(value = "{ 'dueDate': { $lt: ?0 }, 'status': 'ACTIVE' }", count = true)
    long countOverdueLoans(LocalDate date);
    
    // Count loans by status
    long countByStatus(Loan.LoanStatus status);
    
    // Count loans by member
    long countByMemberId(String memberId);
    
    // Count loans by book
    long countByBookId(String bookId);
    
    // Find with pagination
    Page<Loan> findAll(Pageable pageable);
    
    // Find by member ID with pagination
    Page<Loan> findByMemberId(String memberId, Pageable pageable);
    
    // Find by status with pagination
    Page<Loan> findByStatus(Loan.LoanStatus status, Pageable pageable);
    
    // Find active loans with pagination
    @Query("{ 'status': 'ACTIVE' }")
    Page<Loan> findActiveLoans(Pageable pageable);
    
    // Find recent loans (last 30 days)
    @Query("{ 'loanDate': { $gte: ?0 } }")
    List<Loan> findRecentLoans(LocalDate date);
    
    // Find loans for reporting (monthly/yearly)
    @Query("{ 'loanDate': { $gte: ?0, $lte: ?1 } }")
    List<Loan> findLoansForPeriod(LocalDate startDate, LocalDate endDate);
    
    // Check if member has active loan for book
    @Query("{ 'memberId': ?0, 'bookId': ?1, 'status': 'ACTIVE' }")
    Optional<Loan> findActiveLoanByMemberAndBook(String memberId, String bookId);
    
    // Find all loans with pagination and sorting
    @Query(value = "{}", sort = "{ 'loanDate': -1 }")
    Page<Loan> findAllByOrderByLoanDateDesc(Pageable pageable);
}