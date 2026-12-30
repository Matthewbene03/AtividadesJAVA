package application;

import java.util.Scanner;

public class Exerc3 {
	public static void main(String[] args) {
		System.out.println("3) Faça um programa para ler o valor do raio de um círculo, "
				+ "e depois mostrar o valor da área deste círculo com quatro casas decimais conforme exemplos.");

		Scanner sc = new Scanner(System.in);

		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		System.out.println("DIFERENCA = " + (a * b - c * d));

		sc.close();
	}
}
