import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductCatalog {

    private final Map<String, Product> catalog = new HashMap<>();

    public void addProduct(String id, String name, double price) {
        if (catalog.containsKey(id)) {
            System.out.println("ID sudah ada!");
            return;
        }
        catalog.put(id, new Product(id, name, price));
        System.out.println("Produk berhasil ditambahkan.");
    }

    public void updateProduct(String id, String name, double price) {
        Product p = catalog.get(id);
        if (p == null) {
            System.out.println("Produk tidak ditemukan!");
            return;
        }
        p.setName(name);
        p.setPrice(price);
        System.out.println("Produk berhasil diupdate.");
    }

    public void removeProduct(String id) {
        if (catalog.remove(id) != null) {
            System.out.println("Produk berhasil dihapus.");
        } else {
            System.out.println("Produk tidak ditemukan.");
        }
    }

    public void getProduct(String id) {
        Product p = catalog.get(id);
        if (p == null) System.out.println("Produk tidak ditemukan.");
        else System.out.println(p);
    }

    public void listProducts() {
        if (catalog.isEmpty()) {
            System.out.println("Tidak ada produk.");
            return;
        }
        System.out.println("\n=== DAFTAR PRODUK ===");
        for (Product p : catalog.values()) System.out.println(p);
    }

    public static void runMenu(Scanner sc) {
        ProductCatalog pc = new ProductCatalog();
        int choice;

        do {
            System.out.println("\n=== MENU PRODUCT CATALOG ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Update Produk");
            System.out.println("3. Hapus Produk");
            System.out.println("4. Lihat Produk by ID");
            System.out.println("5. Tampilkan Semua");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Nama: "); String nm = sc.nextLine();
                    System.out.print("Harga: "); double pr = sc.nextDouble(); sc.nextLine();
                    pc.addProduct(id, nm, pr);
                }
                case 2 -> {
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Nama Baru: "); String nm = sc.nextLine();
                    System.out.print("Harga Baru: "); double pr = sc.nextDouble(); sc.nextLine();
                    pc.updateProduct(id, nm, pr);
                }
                case 3 -> {
                    System.out.print("ID: "); String id = sc.nextLine();
                    pc.removeProduct(id);
                }
                case 4 -> {
                    System.out.print("ID: "); String id = sc.nextLine();
                    pc.getProduct(id);
                }
                case 5 -> pc.listProducts();
                case 0 -> System.out.println("Kembali...");
                default -> System.out.println("Pilihan salah!");
            }

        } while (choice != 0);
    }
}
