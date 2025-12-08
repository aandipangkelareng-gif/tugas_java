package com.example.studentapi.repository;

import com.example.studentapi.model.Student;
import java.util.Optional;

public interface StudentRepository {
    boolean existsByNpm(String npm);
    void save(Student s);
    Optional<Student> findByNpm(String npm);
}
