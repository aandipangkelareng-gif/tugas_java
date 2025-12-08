package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

class InMemoryStudentRepository implements StudentRepository {

    private final Map<String, Student> store = new HashMap<>();

    @Override
    public boolean existsByNpm(String npm) {
        return store.containsKey(npm);
    }

    @Override
    public void save(Student s) {
        store.put(s.getNpm(), s);
    }

    @Override
    public Optional<Student> findByNpm(String npm) {
        return Optional.ofNullable(store.get(npm));
    }
}
