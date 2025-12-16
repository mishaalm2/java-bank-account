import java.util.ArrayList;

public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        setBalance(balance);
    }

    public BankAccount() {
        this(0);
    }

    public static BankAccount createAccount(double balance) {
        return new BankAccount(balance);
    }

    public static BankAccount findHighestBalanceAccount(BankAccount[] accounts) {
        BankAccount highestBalance = accounts[0];
        for (BankAccount account : accounts) {
            if (account.getBalance() > highestBalance.getBalance()) {
                highestBalance = account;
            }
        }
        return highestBalance;
    }

    public static BankAccount findHighestBalanceAccount(ArrayList<BankAccount> accountArrayList) {
        return findHighestBalanceAccount(accountArrayList.toArray(new BankAccount[0]));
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

    public BankAccount copy() {
        return new BankAccount(balance);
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
