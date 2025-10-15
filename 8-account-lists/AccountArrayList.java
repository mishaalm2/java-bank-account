import java.util.Scanner;
import java.util.ArrayList;

public class AccountArrayList {

    public static void main(String[] args) {
        ArrayList<BankAccount> accounts = new ArrayList<>();

        createAccounts(accounts);

        System.out.println("\nHere are the balances for each account:");
        for (int index = 0; index < accounts.size(); index++) {
            System.out.println("Account " + (index + 1) +
                    ": $" + accounts.get(index).getBalance());
        }
    }

    private static void createAccounts(ArrayList<BankAccount> list) {
        final int NUM_ACCOUNTS = 3;
        double balance;
        Scanner keyboard = new Scanner(System.in);

        for (int index = 0; index < NUM_ACCOUNTS; index++) {
            System.out.print("Enter the balance for account " + (index + 1) + ": ");
            balance = keyboard.nextDouble();
            list.add(new BankAccount(balance));
        }
    }
}
