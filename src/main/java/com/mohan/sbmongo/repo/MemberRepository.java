package com.mohan.sbmongo.repo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.mohan.sbmongo.model.Member;

@Repository
public interface MemberRepository extends MongoRepository<Member, String> {

	// Find by member ID (custom ID)
	Optional<Member> findByMemberId(String memberId);

	// Find by email (unique)
	Optional<Member> findByEmail(String email);

	// Find by member type
	List<Member> findByMemberType(Member.MemberType memberType);

	// Find active/inactive members
	List<Member> findByIsActive(Boolean isActive);

	// Find members with expired memberships
	@Query("{ 'membershipEnd': { $lt: ?0 } }")
	List<Member> findExpiredMemberships(LocalDate date);

	// Find members whose membership expires soon (within X days)
	@Query("{ 'membershipEnd': { $gte: ?0, $lte: ?1 } }")
	List<Member> findMembershipsExpiringBetween(LocalDate startDate, LocalDate endDate);

	// Search by name (first or last name)
	@Query("{ '$or': [ " + "{ 'firstName': { $regex: ?0, $options: 'i' } }, "
			+ "{ 'lastName': { $regex: ?0, $options: 'i' } } " + "] }")
	List<Member> findByNameContaining(String name);

	// Search by full name
	@Query("{ '$or': [ " + "{ 'firstName': { $regex: ?0, $options: 'i' } }, "
			+ "{ 'lastName': { $regex: ?0, $options: 'i' } }, " + "{ '$expr': { '$regexMatch': { "
			+ "'input': { '$concat': ['$firstName', ' ', '$lastName'] }, " + "'regex': ?0, 'options': 'i' } } } "
			+ "] }")
	List<Member> findByFullNameContaining(String fullName);

	// Find by phone number
	List<Member> findByPhoneContaining(String phone);

	// Find by city in address
	@Query("{ 'address.city': { $regex: ?0, $options: 'i' } }")
	List<Member> findByCity(String city);

	// Find members with unpaid fines (totalFines > paidFines)
	@Query("{ '$expr': { '$gt': ['$totalFines', '$paidFines'] } }")
	List<Member> findMembersWithUnpaidFines();

	// Find members with fines above amount
	@Query("{ '$expr': { '$gt': [{ '$subtract': ['$totalFines', '$paidFines'] }, ?0] } }")
	List<Member> findMembersWithFinesAbove(Double amount);

	// Find members with current loans
	@Query("{ 'currentLoanIds': { $exists: true, $not: { $size: 0 } } }")
	List<Member> findMembersWithCurrentLoans();

	// Find members with specific number of current loans
	@Query("{ 'currentLoanIds': { $size: ?0 } }")
	List<Member> findMembersWithLoanCount(int count);

	// Find members who borrowed at least X books
	@Query("{ 'currentLoanIds': { $size: { $gte: ?0 } } }")
	List<Member> findMembersWithMinLoans(int minLoans);

	// Count members
	long count();

	// Count active members
	long countByIsActive(boolean isActive);

	// Count by member type
	long countByMemberType(Member.MemberType memberType);

	// Find with pagination
	Page<Member> findAll(Pageable pageable);

	// Find active members with pagination
	Page<Member> findByIsActive(boolean isActive, Pageable pageable);

	// Find by member type with pagination
	Page<Member> findByMemberType(Member.MemberType memberType, Pageable pageable);

	// Check if email exists
	boolean existsByEmail(String email);

	// Check if member ID exists
	boolean existsByMemberId(String memberId);

	// Find members created between dates
	@Query("{ 'createdAt': { $gte: ?0, $lte: ?1 } }")
	List<Member> findMembersCreatedBetween(LocalDate startDate, LocalDate endDate);

	// Find top borrowers (members with most current loans)
	@Query(value = "{}", sort = "{ 'currentLoanIds': -1 }")
	List<Member> findTopBorrowers(Pageable pageable);
}
