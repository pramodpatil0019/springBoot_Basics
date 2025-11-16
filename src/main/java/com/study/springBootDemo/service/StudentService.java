package com.study.springBootDemo.service;

import com.study.springBootDemo.dto.StudentDTO;
import java.util.List;

/**
 * StudentService Interface
 *
 * Purpose:
 * - Defines business logic contract
 * - Allows multiple implementations
 * - Facilitates testing with mock implementations
 * - Promotes loose coupling
 */
public interface StudentService {

    /**
     * Create a new student
     */
    StudentDTO createStudent(StudentDTO studentDTO);

    /**
     * Get student by ID
     */
    StudentDTO getStudentById(Long id);

    /**
     * Get all students
     */
    List<StudentDTO> getAllStudents();

    /**
     * Update existing student
     */
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);

    /**
     * Delete student by ID
     */
    void deleteStudent(Long id);

    /**
     * Get students by last name
     */
    List<StudentDTO> getStudentsByLastName(String lastName);

    /**
     * Get students by age range
     */
    List<StudentDTO> getStudentsByAgeRange(Integer minAge, Integer maxAge);

    /**
     * Check if email already exists
     */
    boolean emailExists(String email);
}