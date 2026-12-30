package application;

import java.util.Scanner;

public class Exerc1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1) Fazer um programa para ler um número inteiro, e depois dizer se este número é negativo ou não.");
		
		int num = sc.nextInt();
		String statusNum = (num>0 ? "NAO NEGATIVO":"NEGATIVO");
		System.out.println(statusNum);
		
		sc.close();
	}

}
