import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Bank System!");
        BankSystem bankSystem = new BankSystem();
        bankSystem.loadAccounts();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while(running) {
            System.out.println("1. Create Account");
            System.out.println("2. Delete Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter initial balance: ");
                    double initBalance = scanner.nextDouble();
                    bankSystem.createAccount(initBalance);
                    bankSystem.saveAccounts();
                    break;
                case 2:
                    System.out.print("Enter account index to delete: ");
                    int delIndex = scanner.nextInt();
                    bankSystem.deleteAccount(delIndex);
                    bankSystem.saveAccounts();
                    break;
                case 3:
                    System.out.print("Enter account index to deposit into: ");
                    int depIndex = scanner.nextInt();
                    System.out.print("Enter amount to deposit: ");
                    double depAmount = scanner.nextDouble();
                    bankSystem.deposit(depIndex, depAmount);
                    bankSystem.saveAccounts();
                    break;
                case 4:
                    System.out.print("Enter account index to withdraw from: ");
                    int withIndex = scanner.nextInt();
                    System.out.print("Enter amount to withdraw: ");
                    double withAmount = scanner.nextDouble();
                    bankSystem.withdraw(withIndex, withAmount);
                    bankSystem.saveAccounts();
                    break;
                case 5:
                    bankSystem.displayAccounts();
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}