package org.example.studentapp.model;

public class ExchangeStudent implements Student {

    private final String npm;
    private final String name;
    private final double gpa;
    private final String homeUniversity;

    public ExchangeStudent(String npm, String name, double gpa, String homeUniversity) {
        this.npm = npm;
        this.name = name;
        this.gpa = gpa;
        this.homeUniversity = homeUniversity;
    }

    public String getNpm() { return npm; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }
    public String getHomeUniversity() { return homeUniversity; }
    public String getType() { return "EXCHANGE"; }
}
