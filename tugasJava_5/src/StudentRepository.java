import java.util.*;

public class StudentRepository {

    private final List<Student> students = new ArrayList<>();
    private final List<ChangeLog> logs = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student findByNpm(String npm) {
        for (Student s : students) {
            if (s.getNpm().equals(npm)) return s;
        }
        return null;
    }

    public List<Student> searchByName(String partial) {
        List<Student> result = new ArrayList<>();
        String key = partial.toLowerCase();

        for (Student s : students) {
            if (s.getName().toLowerCase().contains(key)) {
                result.add(s);
            }
        }
        return result;
    }

    public List<Student> paginate(int page, int size) {
        if (page <= 0 || size <= 0) return Collections.emptyList();

        int from = (page - 1) * size;
        int to = Math.min(from + size, students.size());

        if (from >= students.size()) return Collections.emptyList();

        return new ArrayList<>(students.subList(from, to));
    }

    public boolean updateStudent(String npm, Student newData) {
        for (int i = 0; i < students.size(); i++) {
            Student current = students.get(i);
            if (current.getNpm().equals(npm)) {

                logs.add(new ChangeLog("UPDATE",
                        new Student(current.getNpm(), current.getName(), current.getGpa()),
                        newData
                ));

                students.set(i, newData);
                return true;
            }
        }
        return false;
    }

    public boolean removeByNpm(String npm) {
        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            Student s = it.next();
            if (s.getNpm().equals(npm)) {

                logs.add(new ChangeLog("REMOVE",
                        new Student(s.getNpm(), s.getName(), s.getGpa()),
                        null
                ));

                it.remove();
                return true;
            }
        }
        return false;
    }

    public List<Student> getAll() {
        return new ArrayList<>(students);
    }

    public List<ChangeLog> getLogs() {
        return new ArrayList<>(logs);
    }
}
