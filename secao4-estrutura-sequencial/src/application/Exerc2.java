package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc2 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("2) Faça um programa para ler o valor do raio de um círculo, "
				+ "e depois mostrar o valor da área deste círculo com quatro casas decimais conforme exemplos.");
		
		double raio = sc.nextDouble();
		System.out.printf("A=%.4f\n", (Math.PI*Math.pow(raio, 2)));
		
		sc.close();
	}

}
