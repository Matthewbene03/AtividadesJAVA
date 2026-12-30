package application;

import java.util.Scanner;

public class Exerc2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("2) Leia um valor inteiro N. Este valor será a quantidade de valores inteiros X que serão lidos em seguida.\r\n"
				+ "Mostre quantos destes valores X estão dentro do intervalo [10,20] e quantos estão fora do intervalo, mostrando\r\n"
				+ "essas informações conforme exemplo (use a palavra \"in\" para dentro do intervalo, e \"out\" para fora do intervalo).");
		
		int x = sc.nextInt();
		int qtdIn = 0;
		int qtdOut = 0;
		
		for (int i = 1; i <= x; i++) {
			int num = sc.nextInt();
			
			if(num >= 10 && num <= 20) {
				qtdIn++;
			} else {
				qtdOut++;
			}
		}
		
		System.out.println(qtdIn + "in");
		System.out.println(qtdOut + "out");
		
		sc.close();
	}

}
