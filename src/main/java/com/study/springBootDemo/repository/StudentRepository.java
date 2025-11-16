package com.study.springBootDemo.repository;

import com.study.springBootDemo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * StudentRepository - Data Access Layer
 *
 * @Repository: Marks this as a repository (persistence layer)
 * - Enables exception translation (SQL exceptions to Spring's DataAccessException)
 * - Makes this a Spring-managed bean
 *
 * JpaRepository<Student, Long>:
 * - Student: Entity type
 * - Long: Primary key type
 * - Provides CRUD operations without implementation:
 *   save(), findAll(), findById(), deleteById(), etc.
 *
 * Spring Data JPA creates proxy implementation at runtime
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Derived Query Methods
     * Spring Data JPA automatically implements these based on method names
     *
     * Method naming convention:
     * findBy[PropertyName][Condition]
     */

    // Find student by email
    Optional<Student> findByEmail(String email);

    // Find students by last name
    List<Student> findByLastName(String lastName);

    // Find students by age greater than given value
    List<Student> findByAgeGreaterThan(Integer age);

    // Find students by age less than given value
    List<Student> findByAgeLessThan(Integer age);

    // Find students by first name containing string (case-insensitive)
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);

    // Find students by age between two values
    List<Student> findByAgeBetween(Integer minAge, Integer maxAge);

    /**
     * Custom Query using @Query annotation
     * JPQL (Java Persistence Query Language) - Object-oriented query language
     */
    @Query("SELECT s FROM Student s WHERE s.firstName = :firstName AND s.lastName = :lastName")
    Optional<Student> findByFullName(@Param("firstName") String firstName,
                                     @Param("lastName") String lastName);

    /**
     * Native SQL Query
     * Use nativeQuery = true for database-specific SQL
     */
    @Query(value = "SELECT * FROM students WHERE age >= :minAge ORDER BY age ASC",
            nativeQuery = true)
    List<Student> findStudentsByMinAge(@Param("minAge") Integer minAge);

    /**
     * Check if student exists with given email
     */
    boolean existsByEmail(String email);

    /**
     * Count students by age
     */
    long countByAge(Integer age);

    /**
     * Delete students by last name
     */
    void deleteByLastName(String lastName);
}