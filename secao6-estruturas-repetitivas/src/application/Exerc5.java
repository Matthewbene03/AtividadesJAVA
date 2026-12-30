package application;

import java.util.Scanner;

public class Exerc5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("5) Ler um valor N. Calcular e escrever seu respectivo fatorial. Fatorial de N = N * (N-1) * (N-2) * (N-3) * ... * 1.\r\n"
				+ "Lembrando que, por definição, fatorial de 0 é 1.");
		
		int n = sc.nextInt();
		int fatorial = 1;
		
		for(int i = 0; i<=n; i++) {
			if(i >= 2) {
				fatorial *= i;
			}
		}
		
		System.out.println(fatorial);
		
		sc.close();
	}

}
