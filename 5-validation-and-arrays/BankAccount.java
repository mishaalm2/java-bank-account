public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        setBalance(balance);
    }

    public BankAccount() {
        this(0);
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Negative balance detected.");
            return;
        }

        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Negative deposit detected.");
            return;
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Negative withdraw detected.");
            return;
        }

        if (amount > balance) {
            System.out.println("Withdraw amount exceeds balance.");
            return;
        }

        balance -= amount;
    }

    @Override
    public String toString() {
        return String.format("balance: $%,.2f", balance);
    }
}
