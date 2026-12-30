package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc1 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("1) Faça um programa que leia um número inteiro positivo N (máximo = 10) e depois N números inteiros\r\n"
				+ "e armazene-os em um vetor. Em seguida, mostrar na tela todos os números negativos lidos.");
		
		System.out.print("Quantos numeros voce vai digitar? ");
		int num = sc.nextInt();

		while(num > 10) {
			System.out.print("informe um numero menor ou igual a 10: ");
			num = sc.nextInt();
		}

		int[] vetnum = new int[num];

		for (int i = 0; i < vetnum.length; i++) {
			System.out.print("Digite um numero:");
			vetnum[i] = sc.nextInt();
		}

		System.out.println("NUMEROS NEGATIVOS: ");
		for (int i = 0; i < vetnum.length; i++) {
			if(vetnum[i] < 0) {
				System.out.println(vetnum[i]);				
			}
		}
				
		sc.close();
	}

}
