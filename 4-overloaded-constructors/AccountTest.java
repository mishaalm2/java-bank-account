import java.util.Scanner;

public class AccountTest {
    public static void main(String[] args) {
    	
        BankAccount account = new BankAccount();

         Scanner keyboard = new Scanner(System.in);
         
			System.out.print("Enter the amount of deposit: ");
			
			double input = keyboard.nextDouble();
			account.deposit(input);
			System.out.println(account.getBalance());

			System.out.print("Enter the amount of withdraw: ");
			double inputt = keyboard.nextDouble();
			account.withdraw(inputt);
		
        System.out.println(account);
    }
}
