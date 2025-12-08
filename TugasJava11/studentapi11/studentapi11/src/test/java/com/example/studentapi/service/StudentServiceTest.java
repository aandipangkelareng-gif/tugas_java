package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;     // ← FIX DI SINI

import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService(new InMemoryStudentRepository());
    }

    @Test
    void create_success() {
        Student s = service.create("123", "Budi", 3.0);

        assertAll(
                () -> assertEquals("123", s.getNpm()),
                () -> assertEquals("Budi", s.getName()),
                () -> assertEquals(3.0, s.getGpa())
        );
    }

    @Test
    void create_duplicateNpm_throws() {
        service.create("123", "Budi", 3.0);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.create("123", "Siti", 3.5)
        );

        assertEquals("NPM exists", ex.getMessage());
    }

    @Test
    void findByNpm_notFound_throws() {
        assertThrows(
                NoSuchElementException.class,
                () -> service.findByNpm("999")
        );
    }
}
