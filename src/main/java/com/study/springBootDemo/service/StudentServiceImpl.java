package com.study.springBootDemo.service;

import com.study.springBootDemo.dto.StudentDTO;
import com.study.springBootDemo.exception.ResourceNotFoundException;
import com.study.springBootDemo.model.Student;
import com.study.springBootDemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * StudentServiceImpl - Service Layer Implementation
 *
 * @Service: Marks this as a service (business logic layer)
 * - Makes this a Spring-managed bean
 * - Indicates this class holds business logic
 * - Enables transaction management
 *
 * Service Layer responsibilities:
 * - Business logic and validation
 * - Transaction management
 * - Data transformation (Entity <-> DTO)
 * - Coordinate multiple repository calls
 */
@Service
@Transactional  // Makes all methods transactional by default
public class StudentServiceImpl implements StudentService {

    /**
     * Dependency Injection
     *
     * @Autowired on constructor (recommended):
     * - Makes dependencies mandatory (cannot create service without them)
     * - Immutable (final fields)
     * - Easier to test (can pass mock dependencies)
     * - No need for @Autowired in newer Spring versions
     */
    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        System.out.println("StudentServiceImpl bean created with StudentRepository injected");
    }

    /**
     * Create new student
     * @Transactional ensures atomicity - either all operations succeed or all fail
     */
    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        // Validate email uniqueness
        if (studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + studentDTO.getEmail());
        }

        // Convert DTO to Entity
        Student student = convertToEntity(studentDTO);

        // Save to database
        Student savedStudent = studentRepository.save(student);

        // Convert Entity back to DTO and return
        return convertToDTO(savedStudent);
    }

    /**
     * Get student by ID
     * @Transactional(readOnly = true) optimizes read-only operations
     */
    @Override
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return convertToDTO(student);
    }

    /**
     * Get all students
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Update student
     */
    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        // Check if student exists
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        // Check email uniqueness (if email is being changed)
        if (!existingStudent.getEmail().equals(studentDTO.getEmail()) &&
                studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + studentDTO.getEmail());
        }

        // Update fields
        existingStudent.setFirstName(studentDTO.getFirstName());
        existingStudent.setLastName(studentDTO.getLastName());
        existingStudent.setEmail(studentDTO.getEmail());
        existingStudent.setAge(studentDTO.getAge());

        // Save updated entity
        Student updatedStudent = studentRepository.save(existingStudent);

        return convertToDTO(updatedStudent);
    }

    /**
     * Delete student
     */
    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    /**
     * Get students by last name
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByLastName(String lastName) {
        return studentRepository.findByLastName(lastName)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get students by age range
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByAgeRange(Integer minAge, Integer maxAge) {
        return studentRepository.findByAgeBetween(minAge, maxAge)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Check if email exists
     */
    @Override
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }

    /**
     * Helper method: Convert Entity to DTO
     */
    private StudentDTO convertToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        dto.setCreatedAt(student.getCreatedAt());
        dto.setUpdatedAt(student.getUpdatedAt());
        return dto;
    }

    /**
     * Helper method: Convert DTO to Entity
     */
    private Student convertToEntity(StudentDTO dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        return student;
    }
}
