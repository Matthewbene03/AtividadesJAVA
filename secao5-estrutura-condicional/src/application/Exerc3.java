package application;

import java.util.Scanner;

public class Exerc3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("3) Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem \"Sao Multiplos\" ou \"Nao sao\r\n"
				+ "Multiplos\", indicando se os valores lidos são múltiplos entre si. Atenção: os números devem poder ser digitados em\r\n"
				+ "ordem crescente ou decrescente.");
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		
		if(num1 % num2 == 0) {
			System.out.println("Sao Multiplos");
		} else if(num2 % num1 == 0) {
			System.out.println("Sao Multiplos");
		} else {
			System.out.println("Nao sao Multiplos");
		}
		
		sc.close();
	}
}
