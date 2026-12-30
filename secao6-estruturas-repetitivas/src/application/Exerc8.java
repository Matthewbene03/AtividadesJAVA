package application;

import java.util.Scanner;

public class Exerc8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("8) Escreva um programa que repita a leitura de uma senha até que ela seja válida. Para cada leitura de senha\r\n"
				+ "incorreta informada, escrever a mensagem \"Senha Invalida\". Quando a senha for informada corretamente deve ser\r\n"
				+ "impressa a mensagem \"Acesso Permitido\" e o algoritmo encerrado. Considere que a senha correta é o valor 2002.");
		
		int senhaCorreta = 2002;
		System.out.print("informe a senha do sistema: ");
		int senha = sc.nextInt();
		
		while(senha != senhaCorreta) {
			System.out.println("Senha Invalida");
			System.out.print("informe novamente a senha do sistema: ");
			senha = sc.nextInt();
		}
		System.out.println("Acesso Permitido!");
		
		sc.close();
	}
}
