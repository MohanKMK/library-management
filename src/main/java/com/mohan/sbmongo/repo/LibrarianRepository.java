package com.mohan.sbmongo.repo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.mohan.sbmongo.model.Librarian;

@Repository
public interface LibrarianRepository extends MongoRepository<Librarian, String> {
    
    // Find by employee ID
    Optional<Librarian> findByEmployeeId(String employeeId);
    
    // Find by email (unique)
    Optional<Librarian> findByEmail(String email);
    
    // Find by username (unique)
    Optional<Librarian> findByUsername(String username);
    
    // Find by role
    List<Librarian> findByRole(Librarian.Role role);
    
    // Find by department
    List<Librarian> findByDepartment(String department);
    
    // Find active/inactive librarians
    List<Librarian> findByIsActive(Boolean isActive);
    
    // Find by position
    List<Librarian> findByPosition(String position);
    
    // Find librarians hired after a date
    List<Librarian> findByHireDateAfter(LocalDate date);
    
    // Find librarians hired between dates
    List<Librarian> findByHireDateBetween(LocalDate startDate, LocalDate endDate);
    
    // Search by name (first or last name)
    @Query("{ '$or': [ " +
           "{ 'firstName': { $regex: ?0, $options: 'i' } }, " +
           "{ 'lastName': { $regex: ?0, $options: 'i' } } " +
           "] }")
    List<Librarian> findByNameContaining(String name);
    
    // Search by full name
    @Query("{ '$or': [ " +
           "{ 'firstName': { $regex: ?0, $options: 'i' } }, " +
           "{ 'lastName': { $regex: ?0, $options: 'i' } }, " +
           "{ '$expr': { '$regexMatch': { " +
           "'input': { '$concat': ['$firstName', ' ', '$lastName'] }, " +
           "'regex': ?0, 'options': 'i' } } } " +
           "] }")
    List<Librarian> findByFullNameContaining(String fullName);
    
    // Find by phone number
    List<Librarian> findByPhoneContaining(String phone);
    
    // Count total librarians
    long count();
    
    // Count active librarians
    long countByIsActive(boolean isActive);
    
    // Count by role
    long countByRole(Librarian.Role role);
    
    // Count by department
    long countByDepartment(String department);
    
    // Find with pagination
    Page<Librarian> findAll(Pageable pageable);
    
    // Find active librarians with pagination
    Page<Librarian> findByIsActive(boolean isActive, Pageable pageable);
    
    // Find by role with pagination
    Page<Librarian> findByRole(Librarian.Role role, Pageable pageable);
    
    // Find by department with pagination
    Page<Librarian> findByDepartment(String department, Pageable pageable);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Check if username exists
    boolean existsByUsername(String username);
    
    // Check if employee ID exists
    boolean existsByEmployeeId(String employeeId);
    
    // Find librarians with specific permissions
    @Query("{ 'permissions': ?0 }")
    List<Librarian> findByPermission(String permission);
    
    // Find librarians with any of the given permissions
    @Query("{ 'permissions': { $in: ?0 } }")
    List<Librarian> findByPermissionsIn(List<String> permissions);
    
    // Find recently hired librarians
    @Query(value = "{}", sort = "{ 'hireDate': -1 }")
    List<Librarian> findRecentlyHired(Pageable pageable);
    
    // Find by multiple criteria for reporting
    @Query("{ 'hireDate': { $gte: ?0, $lte: ?1 }, 'role': ?2, 'isActive': ?3 }")
    List<Librarian> findByHireDateRangeAndRoleAndStatus(
        LocalDate startDate, LocalDate endDate, 
        Librarian.Role role, Boolean isActive);
}