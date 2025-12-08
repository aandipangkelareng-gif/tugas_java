package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;

import java.util.NoSuchElementException;

public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student create(String npm, String name, double gpa) {
        if (npm == null || npm.isBlank())
            throw new IllegalArgumentException("NPM required");

        if (repo.existsByNpm(npm))
            throw new IllegalArgumentException("NPM exists");

        Student s = new Student(npm, name, gpa);
        repo.save(s);
        return s;
    }

    public Student findByNpm(String npm) {
        return repo.findByNpm(npm)
                .orElseThrow(() -> new NoSuchElementException("Not found"));
    }
}
