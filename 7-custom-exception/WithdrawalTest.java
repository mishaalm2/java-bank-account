public class WithdrawalTest {
    public static void main(String[] args) {
        Account myAccount = new Account(50.0);
        try {
            myAccount.withdraw(20.0);
            myAccount.withdraw(40.0);
        } catch (InsufficientFundsException e) {
            System.err.println("\n-— Catching Custom Exception —=");
            System.err.println(e.getMessage());
        }
        System.out.println("Transaction attempt complete.");
    }
}
