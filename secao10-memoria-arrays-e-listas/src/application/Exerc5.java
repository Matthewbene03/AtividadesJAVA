package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc5 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("5) Faça um programa que leia N números reais e armazene-os em um vetor. Em seguida, mostrar na tela\r\n"
				+ "o maior número do vetor (supor não haver empates). Mostrar também a posição do maior elemento,\r\n"
				+ "considerando a primeira posição como 0 (zero).");
		
		System.out.print("Quantas pessoas serao digitadas? ");
		int num = sc.nextInt();
		int[] vetNum = new int[num];
		int maiorValor = 0;	
		int pos = 0;
		
		for (int i = 0; i < vetNum.length; i++) {
			System.out.print("Digite um numero: ");
			vetNum[i] = sc.nextInt();
		}
		
		for (int i = 0; i < vetNum.length; i++) {
			if(vetNum[i] > maiorValor) {
				maiorValor = vetNum[i];
				pos = i;
			}
		}
		
		System.out.println("MAIOR VALOR = " + maiorValor);
		System.out.println("POSICAO DO MAIOR VALOR = " + pos);

		sc.close();
	}
}
