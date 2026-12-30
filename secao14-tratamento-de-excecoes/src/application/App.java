package application;

import java.util.Locale;
import java.util.Scanner;

import model.entities.Account;
import model.exceptions.AccountException;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		System.out.println("Enter account data");
		System.out.print("Number: ");
		Integer number = sc.nextInt();
		System.out.print("Holder: ");
		sc.nextLine();
		String name = sc.nextLine();
		System.out.print("Initial balance: ");
		Double initialBalance = sc.nextDouble();
		System.out.print("Withdraw limit: ");
		Double withdrawLimit = sc.nextDouble();
		
		Account account = new Account(number, name, initialBalance, withdrawLimit);
		
		try {
			System.out.print("\nEnter amount for withdraw: ");
			Double amountWithdraw = sc.nextDouble();
			account.withdraw(amountWithdraw);
			System.out.print("New balance: " + account.getBalance());			
		} catch (AccountException e) {
			System.out.println("Withdraw error: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		} 
		
		sc.close();
	}
}
