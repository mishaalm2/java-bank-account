public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount
        		("12345", "Mishaal", 1000.0);
        account.withdraw(200.0);
        System.out.println("Updated Balance: " 
        + account.getBalance());
    }
}
