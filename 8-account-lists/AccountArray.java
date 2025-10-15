import java.util.Scanner;

public class AccountArray {
    public static void main(String[] args) {
        final int NUM_ACCOUNTS = 3;
        BankAccount[] accounts = new BankAccount[NUM_ACCOUNTS];

        createAccounts(accounts);

        System.out.println("\nHere are the balances for each account:");
        for (int index = 0; index < accounts.length; index++) {
            System.out.println("Account " + (index + 1) +
                    ": $" + accounts[index].getBalance());
        }

        findHighestBalance(accounts);
    }

    private static void createAccounts(BankAccount[] array) {
        double balance;
        Scanner keyboard = new Scanner(System.in);

        for (int index = 0; index < array.length; index++) {
            System.out.print("Enter the balance for account " + (index + 1) + ": ");
            balance = keyboard.nextDouble();
            array[index] = new BankAccount(balance);
        }
    }

    private static void findHighestBalance(BankAccount[] array) {
        BankAccount highestAccount = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i].getBalance() > highestAccount.getBalance()) {
                highestAccount = array[i];
            }
        }

        System.out.println("\n--- Account with Highest Balance ---");
        System.out.printf("The highest balance found is: $%.2f", highestAccount.getBalance());
    }
}
