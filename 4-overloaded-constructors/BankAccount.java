public class BankAccount {
    private double balance;

    public BankAccount() {
        balance = 0.0;
    }

    public BankAccount(double startBalance) {
        balance = startBalance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void setBalance(double b) {
        balance = b;
    }

    public double getBalance() {
        return balance;
    }

    public String toString() {
        String str = String.format("balance: $%,.2f", balance);
        return str;
    }
}
