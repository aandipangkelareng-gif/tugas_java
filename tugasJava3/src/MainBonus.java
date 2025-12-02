import java.util.ArrayList;
import java.util.Scanner;

public class MainBonus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        System.out.print("Berapa jumlah karyawan? ");
        int count = sc.nextInt();
        sc.nextLine(); // fix newline bug

        for (int i = 0; i < count; i++) {
            System.out.println("\nData karyawan ke-" + (i+1));

            System.out.print("Masukkan nama: ");
            String name = sc.nextLine();

            System.out.print("Masukkan role (Manager/Staff): ");
            String role = sc.nextLine();

            if (role.equalsIgnoreCase("Manager")) {
                employees.add(new Manager(name));
            } else {
                employees.add(new Staff(name));
            }
        }

        double totalBonus = 0;

        System.out.println("\n===== Hasil Bonus =====");
        for (Employee emp : employees) {
            double bonus = emp.calculateBonus();
            System.out.println(emp.getName() + " (" + emp.getClass().getSimpleName() + ") - Bonus: " + bonus);
            totalBonus += bonus;
        }

        System.out.println("\nTotal Bonus: " + totalBonus);
    }
}
