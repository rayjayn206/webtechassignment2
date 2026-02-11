package com.myproject.myapp.controller;

import com.myproject.myapp.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    private List<Student> students = new ArrayList<>(Arrays.asList(
        new Student(1L, "John", "Doe", "john@example.com", "Computer Science", 3.8),
        new Student(2L, "Jane", "Smith", "jane@example.com", "Computer Science", 3.9),
        new Student(3L, "Bob", "Johnson", "bob@example.com", "Mathematics", 3.6),
        new Student(4L, "Alice", "Williams", "alice@example.com", "Computer Science", 3.5),
        new Student(5L, "Charlie", "Brown", "charlie@example.com", "Physics", 3.2)
    ));

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        Optional<Student> student = students.stream().filter(s -> s.getStudentId().equals(studentId)).findFirst();
        return student.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/major/{major}")
    public ResponseEntity<List<Student>> getStudentsByMajor(@PathVariable String major) {
        List<Student> results = students.stream()
            .filter(s -> s.getMajor().equalsIgnoreCase(major))
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterByGpa(@RequestParam Double gpa) {
        List<Student> results = students.stream()
            .filter(s -> s.getGpa() >= gpa)
            .toList();
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        if (students.isEmpty()) {
            student.setStudentId(1L);
        } else {
            Long maxId = students.stream().mapToLong(Student::getStudentId).max().orElse(0L);
            student.setStudentId(maxId + 1);
        }
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, @RequestBody Student studentDetails) {
        Optional<Student> studentOpt = students.stream().filter(s -> s.getStudentId().equals(studentId)).findFirst();
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            student.setFirstName(studentDetails.getFirstName());
            student.setLastName(studentDetails.getLastName());
            student.setEmail(studentDetails.getEmail());
            student.setMajor(studentDetails.getMajor());
            student.setGpa(studentDetails.getGpa());
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.notFound().build();
    }
}
