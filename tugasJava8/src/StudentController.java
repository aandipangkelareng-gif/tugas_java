import java.io.IOException;
import java.util.*;

public class StudentController {

    private final StudentService service;
    private final StudentRepository repo;
    private final Scanner scanner = new Scanner(System.in);

    public StudentController(StudentService service, StudentRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    public void start() {
        while (true) {
            showMenu();
            String c = scanner.nextLine().trim();

            try {
                switch (c) {
                    case "1" -> addStudent();
                    case "2" -> listStudents();
                    case "3" -> searchByNpm();
                    case "4" -> searchByName();
                    case "5" -> updateStudent();
                    case "6" -> deleteStudent();
                    case "7" -> pagination();
                    case "8" -> exportCsv();
                    case "9" -> loadCsv();
                    case "0" -> { System.out.println("Bye."); return; }
                    default -> System.out.println("Pilihan tidak valid");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void showMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Tambah Mahasiswa");
        System.out.println("2. Lihat Semua");
        System.out.println("3. Cari (NPM)");
        System.out.println("4. Cari (Nama)");
        System.out.println("5. Update");
        System.out.println("6. Hapus");
        System.out.println("7. Pagination");
        System.out.println("8. Export CSV");
        System.out.println("9. Load CSV");
        System.out.println("0. Exit");
        System.out.print("Pilih> ");
    }

    private void addStudent() {
        System.out.print("NPM: ");
        String npm = scanner.nextLine().trim();
        System.out.print("Nama: ");
        String name = scanner.nextLine().trim();
        System.out.print("GPA: ");
        double gpa = Double.parseDouble(scanner.nextLine());

        service.createStudent(npm, name, gpa);
        System.out.println("Berhasil ditambahkan.");
    }

    private void listStudents() {
        service.getAllSortedByNpm().forEach(System.out::println);
    }

    private void searchByNpm() {
        System.out.print("NPM: ");
        Student s = service.findByNpm(scanner.nextLine());
        System.out.println(s == null ? "Tidak ditemukan" : s);
    }

    private void searchByName() {
        System.out.print("Nama: ");
        service.searchByName(scanner.nextLine()).forEach(System.out::println);
    }

    private void updateStudent() {
        System.out.print("NPM: ");
        String npm = scanner.nextLine();
        System.out.print("Nama Baru: ");
        String name = scanner.nextLine();
        System.out.print("GPA Baru: ");
        double gpa = Double.parseDouble(scanner.nextLine());

        boolean ok = service.updateStudent(npm, name, gpa);
        System.out.println(ok ? "Updated." : "Tidak ditemukan.");
    }

    private void deleteStudent() {
        System.out.print("NPM: ");
        boolean ok = service.deleteStudent(scanner.nextLine());
        System.out.println(ok ? "Dihapus." : "Tidak ditemukan.");
    }

    private void pagination() {
        System.out.print("Page: ");
        int page = Integer.parseInt(scanner.nextLine());
        System.out.print("Size: ");
        int size = Integer.parseInt(scanner.nextLine());

        List<Student> result = service.getPage(page, size);
        if (result.isEmpty()) System.out.println("(Kosong)");
        else result.forEach(System.out::println);
    }

    private void exportCsv() throws IOException {
        System.out.print("Path file (*.csv): ");
        repo.saveToCsv(scanner.nextLine());
        System.out.println("CSV tersimpan.");
    }

    private void loadCsv() throws IOException {
        System.out.print("Path file (*.csv): ");
        repo.loadFromCsv(scanner.nextLine());
        System.out.println("Data berhasil dimuat.");
    }
}
