package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Banco;

public class Exerc1 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Banco conta1;

		System.out.print("Enter account number: ");
		int numeroConta = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter account holder: ");
		String titularConta = sc.nextLine();
		System.out.print("Is there na initial deposit (y/n)? ");
		char statusDeposit = sc.next().charAt(0);

		if (statusDeposit == 'y') {
			System.out.print("Enter initial deposit value: ");
			double deposito = sc.nextDouble();
			conta1 = new Banco(numeroConta, titularConta, deposito);
		} else {
			conta1 = new Banco(numeroConta, titularConta);
		}

		System.out.println("Account data:\n" + conta1);
		
		System.out.print("\nEnter a deposit value: ");
		double deposito = sc.nextDouble();
		conta1.addSaldo(deposito);
		System.out.println("Updated account data:\n" + conta1);
		
		System.out.print("\nEnter a withdraw value: ");
		deposito = sc.nextDouble();
		conta1.subSaldo(deposito);
		System.out.println("Updated account data:\n" + conta1);

		sc.close();
	}

}
