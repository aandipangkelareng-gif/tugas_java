package documentsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        List<Document> docs = new ArrayList<>();
        Printer printer = new Printer();

        while (true) {
            System.out.println("\n=== SISTEM INPUT DOKUMEN ===");
            System.out.println("1. Tambah PDF Document");
            System.out.println("2. Tambah Word Document");
            System.out.println("3. Cetak Semua Dokumen");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();
            input.nextLine(); // clear buffer

            if (pilihan == 1) {
                System.out.print("Masukkan judul PDF: ");
                String title = input.nextLine();
                System.out.print("Masukkan jumlah halaman: ");
                int pages = input.nextInt();
                input.nextLine();

                docs.add(new PdfDocument(title, pages));
                System.out.println("PDF berhasil ditambahkan!");

            } else if (pilihan == 2) {
                System.out.print("Masukkan judul Word: ");
                String title = input.nextLine();
                System.out.print("Masukkan jumlah halaman: ");
                int pages = input.nextInt();
                input.nextLine();

                docs.add(new WordDocument(title, pages));
                System.out.println("Word Document berhasil ditambahkan!");

            } else if (pilihan == 3) {
                if (docs.isEmpty()) {
                    System.out.println("Belum ada dokumen yang ditambahkan!");
                } else {
                    printer.printAll(docs);
                }

            } else if (pilihan == 4) {
                System.out.println("Terima kasih, program selesai.");
                break;

            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }
}
