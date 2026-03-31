import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private double balance;
    private String customerName;
    private ArrayList<String> transactionHistory;

    BankAccount(String name) {
        this.customerName = name;
        this.balance = 1000;
        this.transactionHistory = new ArrayList<>();
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: $" + amount);
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            transactionHistory.add("Withdrew: $" + amount);
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    public void showMenu() {
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            System.out.println("Welcome, " + customerName);

            do {
                System.out.println("\n--- Menu ---");
                System.out.println("1. Check Balance\n2. Deposit\n3. Withdraw\n4. History\n5. Exit");
                System.out.print("Enter option: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> showBalance();
                    case 2 -> {
                        System.out.print("Amount to deposit: ");
                        deposit(sc.nextDouble());
                    }
                    case 3 -> {
                        System.out.print("Amount to withdraw: ");
                        withdraw(sc.nextDouble());
                    }
                    case 4 -> showHistory();
                    case 5 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid option.");
                }
            } while (choice != 5);
        }
    }

    void showBalance() {
        System.out.println("Customer: " + customerName);
        System.out.println("Current Balance: $" + balance);
    }

    void showHistory() {
        System.out.println("--- Last 5 Transactions ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        int start = Math.max(0, transactionHistory.size() - 5);
        for (int i = transactionHistory.size() - 1; i >= start; i--) {
            System.out.println(transactionHistory.get(i));
        }
    }

    public double getBalance() {
        return balance;
    }
}