import java.util.*;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        StudentRepository repo = new StudentRepository();
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Tambah Student");
            System.out.println("2. Tampilkan Semua");
            System.out.println("3. Search Nama");
            System.out.println("4. Paginate");
            System.out.println("5. Update Student");
            System.out.println("6. Remove Student");
            System.out.println("7. Tampilkan Log Perubahan");
            System.out.println("8. Benchmark ArrayList vs LinkedList");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear enter

            switch (choice) {

                case 1 -> tambahStudent(repo);
                case 2 -> tampilSemua(repo);
                case 3 -> searchNama(repo);
                case 4 -> paginate(repo);
                case 5 -> updateStudent(repo);
                case 6 -> removeStudent(repo);
                case 7 -> tampilLog(repo);
                case 8 -> benchmark();
                case 0 -> System.out.println("Keluar program...");
                default -> System.out.println("Menu tidak valid!");
            }

        } while (choice != 0);
    }

    private static void tambahStudent(StudentRepository repo) {
        System.out.print("NPM: ");
        String npm = sc.nextLine();
        System.out.print("Nama: ");
        String name = sc.nextLine();
        System.out.print("GPA: ");
        double gpa = sc.nextDouble();
        sc.nextLine();

        repo.addStudent(new Student(npm, name, gpa));
        System.out.println("Student ditambah!");
    }

    private static void tampilSemua(StudentRepository repo) {
        System.out.println("\n=== DATA STUDENT ===");
        repo.getAll().forEach(System.out::println);
    }

    private static void searchNama(StudentRepository repo) {
        System.out.print("Masukkan keyword nama: ");
        String key = sc.nextLine();

        List<Student> result = repo.searchByName(key);
        System.out.println("\n=== HASIL PENCARIAN ===");
        result.forEach(System.out::println);
    }

    private static void paginate(StudentRepository repo) {
        System.out.print("Page: ");
        int page = sc.nextInt();
        System.out.print("Size: ");
        int size = sc.nextInt();
        sc.nextLine();

        System.out.println("\n=== HALAMAN ===");
        repo.paginate(page, size).forEach(System.out::println);
    }

    private static void updateStudent(StudentRepository repo) {
        System.out.print("Masukkan NPM yang ingin diupdate: ");
        String npm = sc.nextLine();

        Student old = repo.findByNpm(npm);
        if (old == null) {
            System.out.println("Student tidak ditemukan!");
            return;
        }

        System.out.print("Nama baru: ");
        String name = sc.nextLine();
        System.out.print("GPA baru: ");
        double gpa = sc.nextDouble();
        sc.nextLine();

        repo.updateStudent(npm, new Student(npm, name, gpa));
        System.out.println("Student berhasil diupdate!");
    }

    private static void removeStudent(StudentRepository repo) {
        System.out.print("Masukkan NPM yang ingin dihapus: ");
        String npm = sc.nextLine();

        if (repo.removeByNpm(npm)) {
            System.out.println("Data berhasil dihapus!");
        } else {
            System.out.println("Student tidak ditemukan!");
        }
    }

    private static void tampilLog(StudentRepository repo) {
        System.out.println("\n=== LOG PERUBAHAN ===");
        repo.getLogs().forEach(System.out::println);
    }

    private static void benchmark() {
        int N = 1_000_00; // 100.000 biar cepat (boleh 1 juta)

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < N; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long start, end;

        start = System.nanoTime();
        for (int i = 0; i < N; i++) arrayList.get(i);
        end = System.nanoTime();
        System.out.println("ArrayList get(): " + (end - start) / 1_000_000 + " ms");

        start = System.nanoTime();
        for (int i = 0; i < N; i++) linkedList.get(i);
        end = System.nanoTime();
        System.out.println("LinkedList get(): " + (end - start) / 1_000_000 + " ms");
    }
}
