package org.example.studentapp.model;

public class ScholarshipStudent implements Student {

    private final String npm;
    private final String name;
    private final double gpa;
    private final double scholarshipPercentage;

    public ScholarshipStudent(String npm, String name, double gpa, double scholarshipPercentage) {
        this.npm = npm;
        this.name = name;
        this.gpa = gpa;
        this.scholarshipPercentage = scholarshipPercentage;
    }

    public String getNpm() { return npm; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }
    public double getScholarshipPercentage() { return scholarshipPercentage; }
    public String getType() { return "SCHOLARSHIP"; }
}
