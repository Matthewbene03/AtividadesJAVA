package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc5 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("5) Com base na tabela abaixo, escreva um programa que leia o código de um item e a quantidade deste item.\r\n"
				+ "A seguir, calcule e mostre o valor da conta a pagar.");
		
		int codigoItem = sc.nextInt();
		int qtdItem = sc.nextInt();
		double valorTotal;
		
		switch (codigoItem) {
		case 1: {
			valorTotal = 4.0*qtdItem;
			break;
		}
		case 2: {
			valorTotal = 4.50*qtdItem;
			break;
		}
		case 3: {
			valorTotal = 5.0*qtdItem;
			break;
		}
		case 4: {
			valorTotal = 2.0*qtdItem;
			break;
		}
		case 5: {
			valorTotal = 1.50*qtdItem;
			break;
		}
		default:
			valorTotal = 0;
		}
		
		System.out.printf("Total: R$ %.2f", valorTotal);
		
		sc.close();
	}
}
