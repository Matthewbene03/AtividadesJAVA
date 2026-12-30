package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc8 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("8) Fazer um programa para ler um vetor de N números inteiros. Em seguida, mostrar na tela a média\r\n"
				+ "aritmética somente dos números pares lidos, com uma casa decimal. Se nenhum número par for\r\n"
				+ "digitado, mostrar a mensagem \"NENHUM NUMERO PAR\" ");
		
		System.out.print("Quantos elementos vai ter o vetor? ");
		int num = sc.nextInt();
		int[] vetNum = new int[num];
		int soma = 0;
		int qtdPar = 0;
		int media;
		
		for (int i = 0; i < vetNum.length; i++) {
			System.out.print("Digite um numero: ");
			vetNum[i] = sc.nextInt();
			if(vetNum[i]%2 == 0) {
				qtdPar++;
				soma += vetNum[i];				
			}
		}
		
		if(soma != 0) {
			media = soma/qtdPar;
			System.out.printf("MEDIA DOS PARES = %d", media);
		} else {
			System.out.println("NENHUM NUMERO PAR");
		}
		
		sc.close();
	}

}
