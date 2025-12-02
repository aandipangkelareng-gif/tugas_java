import java.io.*;
import java.util.*;

public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public void add(Student s) {
        students.add(s);
    }

    public Student findByNpm(String npm) {
        for (Student s : students) {
            if (s.getNpm().equals(npm)) {
                return s;
            }
        }
        return null;
    }

    public List<Student> findByName(String partial) {
        String p = partial.toLowerCase();
        List<Student> res = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(p)) {
                res.add(s);
            }
        }
        return res;
    }

    public boolean update(String npm, Student newData) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getNpm().equals(npm)) {
                students.set(i, newData);
                return true;
            }
        }
        return false;
    }

    public boolean remove(String npm) {
        return students.removeIf(s -> s.getNpm().equals(npm));
    }

    public List<Student> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    // ===========================
    //  EXPORT CSV
    // ===========================
    public void saveToCsv(String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write("npm,name,gpa\n"); // header
            for (Student s : students) {
                bw.write(s.getNpm() + "," + s.getName() + "," + s.getGpa() + "\n");
            }
        }
    }

    // ===========================
    //  LOAD CSV
    // ===========================
    public void loadFromCsv(String path) throws IOException {
        students.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 3) {
                    String npm = p[0];
                    String name = p[1];
                    double gpa = Double.parseDouble(p[2]);

                    students.add(new Student(npm, name, gpa));
                }
            }
        }
    }
}
