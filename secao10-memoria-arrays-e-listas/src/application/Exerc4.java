package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc4 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("4) Faça um programa que leia N números inteiros e armazene-os em um vetor. Em seguida, mostre na\r\n"
				+ "tela todos os números pares, e também a quantidade de números pares. ");
		
		System.out.print("Quantas pessoas serao digitadas? ");
		int num = sc.nextInt();
		int[] vetNum = new int[num];
		int qtdPar = 0;		
		
		for (int i = 0; i < vetNum.length; i++) {
			System.out.print("Digite um numero: ");
			vetNum[i] = sc.nextInt();
		}
		
		System.out.println("NUMEROS PARES:");
		for (int i = 0; i < vetNum.length; i++) {
			if(vetNum[i]%2 == 0) {
				qtdPar++;
				System.out.print(vetNum[i] + "  ");
			}
		}
		
		System.out.println("\n\nQUANTIDADE DE PARES = " + qtdPar);

		sc.close();
	}

}
