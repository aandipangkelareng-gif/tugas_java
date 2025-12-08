package org.example.studentapp.repository;

import org.example.studentapp.model.Student;

import java.util.HashMap;
import java.util.Map;

public class StudentRepository {

    private final Map<String, Student> store = new HashMap<>();

    public void save(Student s) {
        store.put(s.getNpm(), s);
    }

    public boolean exists(String npm) {
        return store.containsKey(npm);
    }
}
