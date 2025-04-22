
public class AccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.setAccountNumber("UQU21001");
        account.setOwnerName("Mishaal Munshi");
        account.setBalance(500.0);

        System.out.println("Initial AccountDemo Information:");
        account.printAccountInfo();

        account.deposit(200.0);
        account.withdraw(150.0);

        System.out.println("\nFinal AccountDemo Information:");
        account.printAccountInfo();
    }
}


class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public void printAccountInfo() {
        System.out.println("AccountDemo Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }
}
