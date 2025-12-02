import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class EmailDeduplicator {

    public static void run(Scanner sc) {
        System.out.println("\n=== EMAIL DEDUPLICATOR ===");
        System.out.println("Masukkan email satu per baris. Ketik 'done' untuk selesai.");

        // TreeSet (sorted + unique)
        Set<String> emails = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        while (true) {
            System.out.print("Email: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("done")) break;

            emails.add(input.trim());
        }

        System.out.println("\nEmail unik (sorted):");
        for (String e : emails) System.out.println(e);

        // save file
        try (FileWriter fw = new FileWriter("email_unique.txt")) {
            for (String e : emails) fw.write(e + "\n");
            System.out.println("\nFile tersimpan: email_unique.txt");
        } catch (IOException ex) {
            System.out.println("Gagal menyimpan file.");
        }
    }
}
