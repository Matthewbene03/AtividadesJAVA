package application;

import java.util.Scanner;

public class Exerc2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("2) Fazer um programa para ler um número inteiro e dizer se este número é par ou ímpar.");
		
		int num = sc.nextInt();
		String statusNum = (num%2 == 0 ? "PAR":"IMPAR");
		System.out.println(statusNum);
		
		sc.close();
	}
}
