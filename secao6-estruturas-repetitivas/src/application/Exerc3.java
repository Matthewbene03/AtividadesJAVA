package application;

import java.util.Scanner;

public class Exerc3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("3) Leia 1 valor inteiro N, que representa o número de casos de teste que vem a seguir. Cada caso de teste consiste\r\n"
				+ "de 3 valores reais, cada um deles com uma casa decimal. Apresente a média ponderada para cada um destes\r\n"
				+ "conjuntos de 3 valores, sendo que o primeiro valor tem peso 2, o segundo valor tem peso 3 e o terceiro valor tem peso 5.");
		
		int n = sc.nextInt();
		
		for(int i = 0; i<n; i++) {
			double num1 = sc.nextDouble() * 2;
			double num2 = sc.nextDouble() * 3;
			double num3 = sc.nextDouble() * 5;
			double mediaPond = (num1 + num2 + num3) / (2+3+5);
			
			System.out.printf("%.1f\n", mediaPond);
		}
		
		sc.close();
	}

}
