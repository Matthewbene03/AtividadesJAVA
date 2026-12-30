package application;

import java.util.Scanner;

public class Exerc1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1)Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses números com uma mensagem explicativa, conforme exemplos.");		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		System.out.println("SOMA = " + (num1+num2));
		
		sc.close();
	}
}
