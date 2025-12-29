package com.mohan.sbmongo.repo;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.mohan.sbmongo.model.Fine;

@Repository
public interface FineRepository extends MongoRepository<Fine, String> {
    
    // Find by fine number
    Optional<Fine> findByFineNumber(String fineNumber);
    
    // Find by member ID
    List<Fine> findByMemberId(String memberId);
    
    // Find by status
    List<Fine> findByStatus(Fine.FineStatus status);
    
    // Find unpaid fines
    @Query("{ 'status': 'UNPAID' }")
    List<Fine> findUnpaidFines();
    
    // Find paid fines
    @Query("{ 'status': 'PAID' }")
    List<Fine> findPaidFines();
    
    // Find partially paid fines
    @Query("{ 'status': 'PARTIALLY_PAID' }")
    List<Fine> findPartiallyPaidFines();
    
    // Find waived fines
    @Query("{ 'status': 'WAIVED' }")
    List<Fine> findWaivedFines();
    
    // Find by reason
    List<Fine> findByReason(Fine.FineReason reason);
    
    // Find overdue fines
    @Query("{ 'reason': 'OVERDUE' }")
    List<Fine> findOverdueFines();
    
    // Find damage fines
    @Query("{ 'reason': 'DAMAGE' }")
    List<Fine> findDamageFines();
    
    // Find lost book fines
    @Query("{ 'reason': 'LOST_BOOK' }")
    List<Fine> findLostBookFines();
    
    // Find fines by date range
    List<Fine> findByFineDateBetween(LocalDate startDate, LocalDate endDate);
    
    // Find fines by payment date range
    List<Fine> findByPaymentDateBetween(LocalDate startDate, LocalDate endDate);
    
    // Find fines with amount range
    List<Fine> findByAmountBetween(Double minAmount, Double maxAmount);
    
    // Find fines above amount
    List<Fine> findByAmountGreaterThan(Double amount);
    
    // Find fines associated with a loan
    List<Fine> findByLoanId(String loanId);
    
    // Find unpaid fines for a member
    @Query("{ 'memberId': ?0, 'status': 'UNPAID' }")
    List<Fine> findUnpaidFinesByMember(String memberId);
    
    // Find all fines for a member (paid and unpaid)
    @Query("{ 'memberId': ?0 }")
    List<Fine> findAllFinesByMember(String memberId);
    
    // Count total fines
    long count();
    
    // Count by status
    long countByStatus(Fine.FineStatus status);
    
    // Count unpaid fines
    @Query(value = "{ 'status': 'UNPAID' }", count = true)
    long countUnpaidFines();
    
    // Count fines by member
    long countByMemberId(String memberId);
    
    // Calculate total fine amount by status
    @Query(value = "{ 'status': ?0 }", fields = "{ 'amount': 1 }")
    List<Fine> findAmountsByStatus(Fine.FineStatus status);
    
    // Calculate total collected fines (sum of paid fines)
    @Query(value = "{ 'status': 'PAID' }", fields = "{ 'amount': 1 }")
    List<Fine> findPaidFineAmounts();
    
    // Find with pagination
    Page<Fine> findAll(Pageable pageable);
    
    // Find by member ID with pagination
    Page<Fine> findByMemberId(String memberId, Pageable pageable);
    
    // Find by status with pagination
    Page<Fine> findByStatus(Fine.FineStatus status, Pageable pageable);
    
    // Find unpaid fines with pagination
    @Query("{ 'status': 'UNPAID' }")
    Page<Fine> findUnpaidFines(Pageable pageable);
    
    // Find recent fines (last 30 days)
    @Query("{ 'fineDate': { $gte: ?0 } }")
    List<Fine> findRecentFines(LocalDate date);
    
    // Find oldest unpaid fines (for reminder)
    @Query(value = "{ 'status': 'UNPAID' }", sort = "{ 'fineDate': 1 }")
    List<Fine> findOldestUnpaidFines(Pageable pageable);
    
    // Sum total fines amount for a member
    @Query(value = "{ 'memberId': ?0 }", fields = "{ 'amount': 1 }")
    List<Fine> findFineAmountsByMember(String memberId);
    
    // Check if loan has unpaid fine
    @Query("{ 'loanId': ?0, 'status': { $in: ['UNPAID', 'PARTIALLY_PAID'] } }")
    boolean existsUnpaidFineForLoan(String loanId);
    
    // Find fines for reporting
    @Query("{ 'fineDate': { $gte: ?0, $lte: ?1 } }")
    List<Fine> findFinesForPeriod(LocalDate startDate, LocalDate endDate);
}