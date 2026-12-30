package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc4 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println(
				"4) Fazer um programa para ler um número N. Depois leia N pares de números e mostre a divisão do primeiro pelo \r\n"
						+ "segundo. Se o denominador for igual a zero, mostrar a mensagem \"divisao impossivel\".");

		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			double num = sc.nextDouble();
			double den = sc.nextDouble();

			if (den == 0) {
				System.out.println("divisao impossivel");
				continue;
			}

			System.out.println(num / den);
		}

		sc.close();
	}

}
