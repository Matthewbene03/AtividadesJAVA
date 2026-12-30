package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc6 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println(
				"6) Faça um programa para ler dois vetores A e B, contendo N elementos cada. Em seguida, gere um\r\n"
						+ "terceiro vetor C onde cada elemento de C é a soma dos elementos correspondentes de A e B. Imprima\r\n"
						+ "o vetor C gerado.");

		System.out.print("Quantos valores vai ter cada vetor? ");
		int num = sc.nextInt();
		int[] vetA = new int[num];
		int[] vetB = new int[num];
		int[] vetC = new int[num];

		System.out.println("\nDigite os valores do vetor A: ");
		vetA = preencherVetor(num);

		System.out.println("\nDigite os valores do vetor B: ");
		vetB = preencherVetor(num);

		vetC = multiplicarVet(vetA, vetB, num);

		System.out.println("\nVETOR RESULTANTE: ");
		imprimirVetorResultante(vetC);

		sc.close();
	}

	public static int[] preencherVetor(int tamVet) {
		Scanner sc = new Scanner(System.in);

		int[] vet = new int[tamVet];
		for (int i = 0; i < vet.length; i++) {
			System.out.print("Digite um numero: ");
			vet[i] = sc.nextInt();
		}

		return vet;
	}

	public static int[] multiplicarVet(int[] vetA, int[] vetB, int tamVet) {
		int[] vet = new int[tamVet];
		for (int i = 0; i < vet.length; i++) {
			vet[i] = vetA[i] + vetB[i];
		}
		return vet;
	}

	public static void imprimirVetorResultante(int[] vet) {
		for (int i = 0; i < vet.length; i++) {
			System.out.println(vet[i]);
		}
	}

}
