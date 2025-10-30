import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.Random;
import java.util.Scanner;

public class BankSystem {
    private final List<BankAccount> accounts = new ArrayList<>();
    private final Random random = new Random();

    public void createAccount(double accountBalance) {
        int accountNumber;
        do {
            accountNumber = random.nextInt(999999) + 1;
        } while (accountExists(accountNumber));
        accounts.add(new BankAccount(accountNumber, accountBalance));
    }

    private boolean accountExists(int accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return true;
            }
        }
        return false;
    }

    public void deleteAccount(int index) {
        if (index >= 0 && index < accounts.size()) {
            accounts.remove(index);
        } else {
            System.out.println("Invalid account index.");
        }
    }

    public void deposit(int index, double amount) {
        if (index >= 0 && index < accounts.size()) {
            BankAccount account = accounts.get(index);
            account.setAccountBalance(account.getAccountBalance() + amount);
        } else {
            System.out.println("Invalid account index.");
        }
    }

    public void withdraw(int index, double amount) {
        if (index >= 0 && index < accounts.size()) {
            BankAccount account = accounts.get(index);
            if (account.getAccountBalance() >= amount) {
                account.setAccountBalance(account.getAccountBalance() - amount);
            } else {
                System.out.println("Insufficient funds.");
            }
        } else {
            System.out.println("Invalid account index.");
        }
    }

    public void displayAccounts() {
        for (int i = 0; i < accounts.size(); i++) {
            BankAccount account = accounts.get(i);
            System.out.println("Account " + i + ": Number = " + account.getAccountNumber() +
                               ", Balance = " + account.getAccountBalance() + "$");
        }
    }

    public void saveAccounts() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("accounts.txt"))) {
            for (BankAccount acc : accounts) {
                writer.println(acc.getAccountNumber() + "," + acc.getAccountBalance());
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    public void loadAccounts() {
        accounts.clear();
        try (Scanner scanner = new Scanner(new File("accounts.txt"))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    int num = Integer.parseInt(parts[0]);
                    double bal = Double.parseDouble(parts[1]);
                    accounts.add(new BankAccount(num, bal));
                }
            }
        } catch (FileNotFoundException ignored) {
        } catch (Exception e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }
}
