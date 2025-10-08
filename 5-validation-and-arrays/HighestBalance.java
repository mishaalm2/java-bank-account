import java.util.ArrayList;

public class HighestBalance {

    public static void main(String[] args) {
        System.out.println("\n--- Using Array ---- ");
        BankAccount[] accounts = new BankAccount[3];

        accounts[0] = BankAccount.createAccount(100);
        accounts[1] = BankAccount.createAccount(200);
        accounts[2] = accounts[0].copy();

        BankAccount highestBalance = BankAccount.findHighestBalanceAccount(accounts);
        System.out.println("Highest Balance: " + highestBalance.getBalance());

        System.out.println("\n--- Using ArrayList ---- ");
        ArrayList<BankAccount> accountArrayList = new ArrayList<>();

        accountArrayList.add(BankAccount.createAccount(100));
        accountArrayList.add(BankAccount.createAccount(300));
        accountArrayList.add(BankAccount.createAccount(200));

        BankAccount highestBalanceArrayList = BankAccount.findHighestBalanceAccount(accountArrayList);
        System.out.println("Highest Balance ArrayList: " + highestBalanceArrayList.getBalance());

        System.out.println("\n--- Using 2D Array ---- ");
        BankAccount[][] accounts2D = new BankAccount[2][3];
        accounts2D[0][0] = BankAccount.createAccount(100);
        accounts2D[0][1] = BankAccount.createAccount(200);
        accounts2D[0][2] = accounts2D[0][0].copy();

        accounts2D[1][0] = BankAccount.createAccount(300);
        accounts2D[1][1] = BankAccount.createAccount(400);
        accounts2D[1][2] = accounts2D[1][0].copy();

        BankAccount highest2DBalance = findHighest2DBalance(accounts2D);
        System.out.println("Highest Balance on the 2d Array is: " + highest2DBalance.getBalance());

    }

    private static BankAccount findHighest2DBalance(BankAccount[][] accounts) {
        BankAccount highestBalance = accounts[0][0];
        for (BankAccount[] bankRows : accounts) {
            for (BankAccount bankColumn : bankRows) {
                if (bankColumn.getBalance() > highestBalance.getBalance()) {
                    highestBalance = bankColumn;
                }
            }
        }
        return highestBalance;
    }

}
