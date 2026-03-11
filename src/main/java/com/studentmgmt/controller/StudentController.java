package com.studentmgmt.controller;

import com.studentmgmt.model.Student;
import com.studentmgmt.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * Test endpoint
     */
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Application is running!";
    }

    /**
     * Display home page with registration form and student list
     */
    @GetMapping("/")
    public String index(Model model) {
        try {
            List<Student> students = studentService.getAllStudents();
            model.addAttribute("students", students);
            model.addAttribute("student", new Student());
            return "index";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading students: " + e.getMessage());
            model.addAttribute("students", new java.util.ArrayList<>());
            model.addAttribute("student", new Student());
            return "index";
        }
    }

    /**
     * REST API - Get all students (JSON response)
     */
    @GetMapping("/api/students")
    @ResponseBody
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    /**
     * REST API - Get student by ID
     */
    @GetMapping("/api/students/{id}")
    @ResponseBody
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * REST API - Create a new student
     */
    @PostMapping("/api/students")
    @ResponseBody
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        try {
            // Validate required fields
            if (student.getName() == null || student.getName().trim().isEmpty() ||
                student.getEmail() == null || student.getEmail().trim().isEmpty() ||
                student.getCourse() == null || student.getCourse().trim().isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            
            Student createdStudent = studentService.createStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict - Duplicate email
        }
    }

    /**
     * Web Form - Register a new student
     */
    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student, Model model) {
        try {
            // Validate required fields
            if (student.getName() == null || student.getName().trim().isEmpty() ||
                student.getEmail() == null || student.getEmail().trim().isEmpty() ||
                student.getCourse() == null || student.getCourse().trim().isEmpty()) {
                model.addAttribute("error", "All fields are required!");
                model.addAttribute("students", studentService.getAllStudents());
                return "index";
            }
            
            studentService.createStudent(student);
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "Email already registered!");
            model.addAttribute("students", studentService.getAllStudents());
            return "index";
        }
    }

    /**
     * REST API - Get students by course
     */
    @GetMapping("/api/students/course/{course}")
    @ResponseBody
    public ResponseEntity<List<Student>> getStudentsByCourse(@PathVariable String course) {
        List<Student> students = studentService.getStudentsByCourse(course);
        return ResponseEntity.ok(students);
    }

    /**
     * REST API - Update a student
     */
    @PutMapping("/api/students/{id}")
    @ResponseBody
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        try {
            Student updatedStudent = studentService.updateStudent(id, studentDetails);
            return ResponseEntity.ok(updatedStudent);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * REST API - Delete a student
     */
    @DeleteMapping("/api/students/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
