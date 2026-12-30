package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc2 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("2) Faça um programa que leia N números reais e armazene-os em um vetor. Em seguida:\r\n"
				+ " - Imprimir todos os elementos do vetor\r\n"
				+ " - Mostrar na tela a soma e a média dos elementos do vetor ");
		
		System.out.print("Quantos numeros voce vai digitar? ");
		int num = sc.nextInt();
		double[] vetnum = new double[num];
		
		for (int i = 0; i < vetnum.length; i++) {
			System.out.print("Digite um numero:");
			vetnum[i] = sc.nextInt();
		}
		
		double soma = 0;
		System.out.print("VALORES = ");
		for (int i = 0; i < vetnum.length; i++) {
			System.out.print(vetnum[i] + " ");
			soma += vetnum[i];
		}
		System.out.println("\nSOMA = " + soma);
		System.out.println("MEDIA = " + soma/vetnum.length);

		sc.close();
	}

}
