package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc5 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("5) Fazer um programa para ler o código de uma peça 1, o número de peças 1,\r\n"
				+ "o valor unitário de cada peça 1, o / código de uma peça 2, o número de peças\r\n"
				+ "2 e o valor unitário de cada peça 2. Calcule e mostre o valor a ser pago.");

		int codigo1 = sc.nextInt();
		int numPecas1 = sc.nextInt();
		double valorPeca1 = sc.nextDouble();

		int codigo2 = sc.nextInt();
		int numPecas2 = sc.nextInt();
		double valorPeca2 = sc.nextDouble();

		double valorTotal = numPecas1 * valorPeca1 + numPecas2 * valorPeca2;

		System.out.printf("VALOR A PAGAR: R$ %.2f", valorTotal);

		sc.close();
	}
}
