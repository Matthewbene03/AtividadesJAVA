package application;

import java.util.Scanner;

public class Exerc6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("6) Ler um número inteiro N e calcular todos os seus divisores.");
		
		int n = sc.nextInt();
		
		for(int i = 1; i<=n; i++) {
			if(n%i == 0) {
				System.out.println(i);
			}
		}
				
		sc.close();
	}
}
