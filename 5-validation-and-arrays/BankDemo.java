import java.util.Scanner;

public class BankDemo {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        BankAccount account = new BankAccount();

        System.out.print("Enter the amount of deposit: ");
        double depositAmount = keyboard.nextDouble();
        account.deposit(depositAmount);

        System.out.println("Account Balance: " + account.getBalance());

        System.out.print("Enter the amount of withdraw: ");
        double withdrawAmount = keyboard.nextDouble();
        account.withdraw(withdrawAmount);

        System.out.println(account);
    }
}
