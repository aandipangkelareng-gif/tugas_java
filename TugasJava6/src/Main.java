import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n===== MENU TUGAS PRAKTIKUM =====");
            System.out.println("1. Email Deduplicator");
            System.out.println("2. Product Catalog (Map)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1 -> EmailDeduplicator.run(sc);
                case 2 -> ProductCatalog.runMenu(sc);
                case 0 -> System.out.println("Keluar...");
                default -> System.out.println("Menu salah!");
            }

        } while (menu != 0);

        sc.close();
    }
}
