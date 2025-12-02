import java.util.Scanner;

public class MainBank {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n=== Mini Bank Menu ===");
            System.out.println("1. Create Account");
            System.out.println("2. Transfer");
            System.out.println("3. Show All Accounts");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Account Number: ");
                    String acc = input.nextLine();
                    System.out.print("Owner Name: ");
                    String name = input.nextLine();
                    System.out.print("Initial Balance: ");
                    double bal = input.nextDouble();
                    bank.createAccount(acc, name, bal);
                    System.out.println("Account created!");
                }
                case 2 -> {
                    System.out.print("From Account: ");
                    String from = input.nextLine();
                    System.out.print("To Account: ");
                    String to = input.nextLine();
                    System.out.print("Amount: ");
                    double amt = input.nextDouble();

                    if (bank.transfer(from, to, amt))
                        System.out.println("Transfer Success!");
                    else
                        System.out.println("Transfer Failed!");
                }
                case 3 -> bank.displayAll();
                case 4 -> {
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }
}
