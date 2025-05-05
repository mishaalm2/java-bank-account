public class BankAccount {
    // Variables
    int accountNumber;
    String ownerName;
    double balance;

    // Constructor
    public BankAccount(int accNumber, String owner, double initialBalance) {
        accountNumber = accNumber;
        ownerName = owner;
        balance = initialBalance;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw method
    public void withdraw(double amount) {
        balance -= amount;
    }

    // Display method
    public void showDetails() {
        System.out.println("AccountDemo Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Current Balance: " + balance);
    }
}
