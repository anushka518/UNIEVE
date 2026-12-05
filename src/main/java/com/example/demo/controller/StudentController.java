package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Register student
    @PostMapping("/register/{eventId}")
    public Student registerStudent(
            @PathVariable Long eventId,
            @RequestBody Student student) {

        return studentService.registerStudent(student, eventId);
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get students by event
    @GetMapping("/event/{eventId}")
    public List<Student> getStudentsByEvent(@PathVariable Long eventId) {
        return studentService.getStudentsByEvent(eventId);
    }
}