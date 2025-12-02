public class Student {
    private final String npm;
    private final String name;
    private final double gpa;

    public Student(String npm, String name, double gpa) {
        this.npm = npm;
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("Student %s - %s (GPA: %.2f)", npm, name, gpa);
    }
}
