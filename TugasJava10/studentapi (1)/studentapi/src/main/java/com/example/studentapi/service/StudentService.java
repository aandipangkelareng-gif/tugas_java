package com.example.studentapi.service;

import com.example.studentapi.dto.StudentRequest;
import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getByNpm(String npm) {
        return repo.findById(npm).orElse(null);
    }

    public Student create(StudentRequest req) {
        Student s = new Student(req.npm(), req.name(), req.gpa());
        return repo.save(s);
    }

    public Student update(String npm, StudentRequest req) {
        Student s = new Student(npm, req.name(), req.gpa());
        return repo.save(s);
    }

    public void delete(String npm) {
        repo.deleteById(npm);
    }

    public List<Student> search(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }
}
