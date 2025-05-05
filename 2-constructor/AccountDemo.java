public class AccountDemo {
    public static void main(String[] args) {
        // Create an object of BankAccount
        BankAccount myAccount = new BankAccount(101, "Mishaal", 1000.0);

        // Perform operations
        myAccount.deposit(500.0);
        myAccount.withdraw(200.0);

        // Show final result
        myAccount.showDetails();
    }
}
