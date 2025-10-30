import java.util.ArrayList;
import java.util.List;

class BankAccount {
    private final List<BankAccount> accounts = new ArrayList<>();

    public void createAccount(int accountNumber, double accountBalance) {
        accounts.add(new BankAccount(accountNumber, accountBalance));
    }

    public void deleteAccount(int index) {
        if (index >= 0 && index < accounts.size()) {
            accounts.remove(index);
        } else {
            System.out.println("Invalid account index.");
        }
    }
}
