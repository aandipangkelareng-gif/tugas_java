import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, BankAccount> accounts = new HashMap<>();

    public void createAccount(String accountNumber, String ownerName, double initialBalance) {
        accounts.put(accountNumber, new BankAccount(accountNumber, ownerName, initialBalance));
    }

    public BankAccount findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean transfer(String fromAcc, String toAcc, double amount) {
        BankAccount from = findAccount(fromAcc);
        BankAccount to = findAccount(toAcc);

        if (from == null || to == null) return false;
        if (from.withdraw(amount)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }

    public void displayAll() {
        System.out.println("\n=== All Accounts ===");
        for (BankAccount acc : accounts.values()) {
            acc.display();
        }
    }
}
