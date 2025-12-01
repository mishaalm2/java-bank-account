public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(double amount, double balance) {
        super("Insufficient funds! Amount: $" + amount + ", Balance: $" + balance);
    }
}
