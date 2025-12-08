package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.NoSuchElementException;   // ← FIX DI SINI

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StudentServiceMockitoTest {

    @Mock
    StudentRepository repo;

    StudentService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new StudentService(repo);
    }

    @Test
    void create_callsSave() {
        when(repo.existsByNpm("123")).thenReturn(false);

        Student s = service.create("123", "Budi", 3.0);

        verify(repo, times(1)).save(any(Student.class));
        assertEquals("123", s.getNpm());
    }

    @Test
    void findByNpm_notFound_throws() {
        when(repo.findByNpm("999")).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> service.findByNpm("999"));
        verify(repo).findByNpm("999");
    }
}
