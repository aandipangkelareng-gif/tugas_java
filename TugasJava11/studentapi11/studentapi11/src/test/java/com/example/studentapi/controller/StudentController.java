package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import com.example.studentapi.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAll() {
        return List.of(new Student("123","Budi",3.0));
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student s){
        Student created = service.create(s.getNpm(), s.getName(), s.getGpa());
        return ResponseEntity
                .created(java.net.URI.create("/api/students/" + created.getNpm()))
                .body(created);
    }
}
