package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc7 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("7) Fazer um programa para ler um número inteiro N e depois um vetor de N números reais. Em seguida,\r\n"
				+ "mostrar na tela a média aritmética de todos elementos com três casas decimais. Depois mostrar todos\r\n"
				+ "os elementos do vetor que estejam abaixo da média, com uma casa decimal cada. ");
		
		System.out.print("Quantos elementos vai ter o vetor? ");
		int num = sc.nextInt();
		double[] vetNum = new double[num];
		double soma = 0;
		double media;
		
		for (int i = 0; i < vetNum.length; i++) {
			System.out.print("Digite um numero: ");
			vetNum[i] = sc.nextDouble();
			soma += vetNum[i];
		}
		
		media = soma/vetNum.length;
		System.out.printf("MEDIA DO VETOR = %.3f\n", media);
		System.out.println("ELEMENTOS ABAIXO DA MEDIA: ");
		
		for (int i = 0; i < vetNum.length; i++) {
			if(vetNum[i] < media) {
				System.out.printf("%.1f\n", vetNum[i]);
			}
		}
		
		sc.close();
	}

}
