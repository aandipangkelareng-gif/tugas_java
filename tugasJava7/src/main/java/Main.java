import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentInputHandler handler = new StudentInputHandler();

        try (Scanner scanner = new Scanner(System.in)) {
            Student s = handler.readStudent(scanner);
            System.out.println("\nData mahasiswa berhasil dicatat:");
            System.out.println(s);

        } catch (TooManyInvalidAttemptsException e) {
            System.err.println("\nProgram dihentikan: " + e.getMessage());
        }
    }
}
