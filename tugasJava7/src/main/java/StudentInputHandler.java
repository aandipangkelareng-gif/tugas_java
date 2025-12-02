import java.util.Scanner;

public class StudentInputHandler {

    private static final int MAX_ATTEMPTS = 3;

    public Student readStudent(Scanner scanner) throws TooManyInvalidAttemptsException {
        int attempts = 0;

        while (true) {
            try {
                System.out.print("Masukkan NPM: ");
                String npm = scanner.nextLine().trim();
                validateNpm(npm);

                System.out.print("Masukkan Nama: ");
                String name = scanner.nextLine().trim();
                validateName(name);

                System.out.print("Masukkan GPA: ");
                String gpaInput = scanner.nextLine().trim();
                double gpa = parseAndValidateGpa(gpaInput);

                return new Student(npm, name, gpa);

            } catch (InvalidInputException e) {
                attempts++;
                System.out.println("Input salah: " + e.getMessage());
                System.out.println("Percobaan: " + attempts + "/" + MAX_ATTEMPTS);

                if (attempts >= MAX_ATTEMPTS) {
                    throw new TooManyInvalidAttemptsException(
                            "Terlalu banyak percobaan input yang salah!"
                    );
                }

                System.out.println("Silahkan coba lagi.\n");
            }
        }
    }

    private void validateNpm(String npm) {
        if (npm.isEmpty())
            throw new InvalidInputException("NPM tidak boleh kosong");
        if (!npm.matches("\\d+"))
            throw new InvalidInputException("NPM harus angka");
    }

    private void validateName(String name) {
        if (name.isEmpty())
            throw new InvalidInputException("Nama tidak boleh kosong");
    }

    private double parseAndValidateGpa(String input) {
        try {
            double gpa = Double.parseDouble(input);
            if (gpa < 0.0 || gpa > 4.0)
                throw new InvalidInputException("GPA harus 0.0 - 4.0");
            return gpa;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Format GPA salah (contoh benar: 3.45)");
        }
    }
}
