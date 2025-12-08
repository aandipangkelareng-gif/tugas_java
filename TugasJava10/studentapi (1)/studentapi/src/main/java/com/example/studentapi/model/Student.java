package com.example.studentapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    private String npm;

    private String name;
    private Double gpa;

    public Student() {}

    public Student(String npm, String name, Double gpa) {
        this.npm = npm;
        this.name = name;
        this.gpa = gpa;
    }

    public String getNpm() { return npm; }
    public void setNpm(String npm) { this.npm = npm; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getGpa() { return gpa; }
    public void setGpa(Double gpa) { this.gpa = gpa; }
}
