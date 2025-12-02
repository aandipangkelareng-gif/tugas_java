import java.util.*;

public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // validasi NPM unik
    public void createStudent(String npm, String name, double gpa) {
        if (repo.findByNpm(npm) != null)
            throw new IllegalArgumentException("NPM already exists!");

        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name required");

        if (gpa < 0.0 || gpa > 4.0)
            throw new IllegalArgumentException("GPA out of range");

        repo.add(new Student(npm, name, gpa));
    }

    public List<Student> getAllSortedByNpm() {
        List<Student> copy = new ArrayList<>(repo.getAll());
        copy.sort(Comparator.comparing(Student::getNpm));
        return copy;
    }

    public List<Student> searchByName(String partial) {
        return repo.findByName(partial);
    }

    public Student findByNpm(String npm) {
        return repo.findByNpm(npm);
    }

    public boolean updateStudent(String npm, String name, double gpa) {
        Student updated = new Student(npm, name, gpa);
        return repo.update(npm, updated);
    }

    public boolean deleteStudent(String npm) {
        return repo.remove(npm);
    }

    // ===========================
    //  PAGINATION
    // ===========================
    public List<Student> getPage(int page, int size) {
        if (page <= 0 || size <= 0)
            throw new IllegalArgumentException("Invalid page/size");

        List<Student> all = getAllSortedByNpm();

        int start = (page - 1) * size;
        int end = Math.min(start + size, all.size());

        if (start >= all.size())
            return Collections.emptyList();

        return all.subList(start, end);
    }
}
