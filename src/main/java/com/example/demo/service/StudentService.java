package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.entity.Event;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.EventRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final EventRepository eventRepository;

    public StudentService(StudentRepository studentRepository,
                          EventRepository eventRepository) {
        this.studentRepository = studentRepository;
        this.eventRepository = eventRepository;
    }

    // Register student for an event
    public Student registerStudent(Student student, Long eventId) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        student.setEvent(event);

        return studentRepository.save(student);
    }

    // Get all registered students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    public List<Student> getStudentsByEvent(Long eventId) {
    return studentRepository.findAll()
            .stream()
            .filter(student -> student.getEvent().getId().equals(eventId))
            .toList();
}
}
