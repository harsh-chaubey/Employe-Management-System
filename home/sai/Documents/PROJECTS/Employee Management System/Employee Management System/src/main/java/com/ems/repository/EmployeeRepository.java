package com.ems.repository;

import com.ems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Search employees by name (case-insensitive partial match).
     */
    List<Employee> findByNameContainingIgnoreCase(String name);

    /**
     * Find employee by exact email address.
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Search employees by name or department (case-insensitive).
     */
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.department) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Employee> searchByNameOrDepartment(@Param("keyword") String keyword);

    /**
     * Check if an email already exists (excluding a specific employee ID for updates).
     */
    @Query("SELECT COUNT(e) > 0 FROM Employee e WHERE e.email = :email AND e.id <> :id")
    boolean existsByEmailAndIdNot(@Param("email") String email, @Param("id") Long id);
}
