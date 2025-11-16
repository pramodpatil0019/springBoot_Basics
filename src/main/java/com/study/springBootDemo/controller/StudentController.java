package com.study.springBootDemo.controller;

import com.study.springBootDemo.dto.StudentDTO;
import com.study.springBootDemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * StudentController - REST API Controller
 *
 * @RestController: Combines @Controller + @ResponseBody
 * - All methods return data (JSON/XML), not views
 * - Spring automatically converts objects to JSON using Jackson
 *
 * @RequestMapping: Base URL for all endpoints in this controller
 *
 * Controller responsibilities:
 * - Handle HTTP requests
 * - Validate input
 * - Call appropriate service methods
 * - Return HTTP responses
 */
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")  // Enable CORS for frontend integration
public class StudentController {

    /**
     * Dependency Injection using Constructor
     * (Field injection with @Autowired on field works too, but constructor is recommended)
     */
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
        System.out.println("StudentController bean created with StudentService injected");
    }

    /**
     * CREATE - POST /api/students
     *
     * @PostMapping: Handles HTTP POST requests
     * @RequestBody: Binds request body JSON to StudentDTO object
     * @Valid: Triggers validation based on annotations in StudentDTO
     * ResponseEntity: Allows full control over HTTP response (status, headers, body)
     */
    @PostMapping
    public ResponseEntity<StudentDTO> createStudent(@Valid @RequestBody StudentDTO studentDTO) {
        StudentDTO createdStudent = studentService.createStudent(studentDTO);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);  // 201 Created
    }

    /**
     * READ - GET /api/students/{id}
     *
     * @GetMapping: Handles HTTP GET requests
     * @PathVariable: Extracts value from URI path
     * Example: GET /api/students/1 -> id = 1
     */
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        StudentDTO student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);  // 200 OK
    }

    /**
     * READ - GET /api/students
     * <p>
     * Returns all students
     */
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        List<StudentDTO> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    /**
     * UPDATE - PUT /api/students/{id}
     *
     * @PutMapping: Handles HTTP PUT requests (full update)
     * Combines @PathVariable and @RequestBody
     */
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO studentDTO) {
        StudentDTO updatedStudent = studentService.updateStudent(id, studentDTO);
        return ResponseEntity.ok(updatedStudent);
    }

    /**
     * DELETE - DELETE /api/students/{id}
     *
     * @DeleteMapping: Handles HTTP DELETE requests
     * Returns no content on successful deletion
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Student deleted successfully");
        response.put("id", id.toString());
        return ResponseEntity.ok(response);  // 200 OK with message
    }

    /**
     * SEARCH - GET /api/students/search/lastname/{lastName}
     *
     * @RequestParam: Extracts query parameters from URL
     * Example: GET /api/students/search/lastname/Smith
     */
    @GetMapping("/search/lastname/{lastName}")
    public ResponseEntity<List<StudentDTO>> getStudentsByLastName(@PathVariable String lastName) {
        List<StudentDTO> students = studentService.getStudentsByLastName(lastName);
        return ResponseEntity.ok(students);
    }

    /**
     * SEARCH - GET /api/students/search/age-range
     * <p>
     * Uses @RequestParam to extract query parameters
     * Example: GET /api/students/search/age-range?minAge=18&maxAge=25
     */
    @GetMapping("/search/age-range")
    public ResponseEntity<List<StudentDTO>> getStudentsByAgeRange(
            @RequestParam Integer minAge,
            @RequestParam Integer maxAge) {
        List<StudentDTO> students = studentService.getStudentsByAgeRange(minAge, maxAge);
        return ResponseEntity.ok(students);
    }
    /**
     * CHECK EMAIL - GET /api/students/check-email
     *
     * Utility endpoint to check if email already exists
     * Example: GET /api/students/check-email?email=john@example.com
     */
    @GetMapping("/check-email")
    public ResponseEntity<Map<String, Boolean>> checkEmail(@RequestParam String email) {
        boolean exists = studentService.emailExists(email);
        Map<String, Boolean> response = new HashMap<>();
        response.put("exists", exists);
        return ResponseEntity.ok(response);
    }

    /**
     * HEALTH CHECK - GET /api/students/health
     *
     * Simple endpoint to verify API is running
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Student Management API");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return ResponseEntity.ok(response);
    }
}