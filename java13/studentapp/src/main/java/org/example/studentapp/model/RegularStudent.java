package org.example.studentapp.model;

public class RegularStudent implements Student {

    private final String npm;
    private final String name;
    private final double gpa;

    public RegularStudent(String npm, String name, double gpa) {
        this.npm = npm;
        this.name = name;
        this.gpa = gpa;
    }

    public String getNpm() { return npm; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }
    public String getType() { return "REGULAR"; }
}
