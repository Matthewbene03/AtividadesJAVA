package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc7 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("7) Fazer um programa para ler um número inteiro positivo N. O programa deve então mostrar na tela N linhas,\r\n"
				+ "começando de 1 até N. Para cada linha, mostrar o número da linha, depois o quadrado e o cubo do valor, conforme exemplo.");
		
		int n = sc.nextInt();
		
		for(int i = 1; i<=n; i++) {
			System.out.println(Math.pow(i, 1) + " \t " + Math.pow(i, 2) + " \t " + Math.pow(i, 3));
		}
				
		sc.close();
	}

}
