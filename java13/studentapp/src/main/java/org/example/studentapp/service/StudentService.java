package org.example.studentapp.service;

import org.example.studentapp.factory.StudentFactory;
import org.example.studentapp.model.Student;
import org.example.studentapp.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student createStudent(String npm, String name, double gpa,
                                 StudentFactory.Type type, String extra) {

        if (npm == null || npm.isBlank()) throw new IllegalArgumentException("NPM kosong");
        if (repo.exists(npm)) throw new IllegalArgumentException("NPM sudah ada");

        if (gpa < 0 || gpa > 4) throw new IllegalArgumentException("GPA salah");

        Student s = StudentFactory.create(type, npm, name, gpa, extra);
        repo.save(s);
        return s;
    }
}
