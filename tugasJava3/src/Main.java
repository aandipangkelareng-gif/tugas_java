import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Brand: ");
        String brand = sc.nextLine();

        System.out.print("Masukkan Model: ");
        String model = sc.nextLine();

        System.out.print("Masukkan Tahun: ");
        int year = sc.nextInt();

        System.out.print("Masukkan Jumlah Pintu: ");
        int doors = sc.nextInt();

        Vehicle v = new Car(brand, model, year, doors);

        System.out.println("\nOutput:");
        System.out.println(v.getInfo());
    }
}
