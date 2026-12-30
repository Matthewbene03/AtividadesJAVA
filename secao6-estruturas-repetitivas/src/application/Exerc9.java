package application;

import java.util.Scanner;

public class Exerc9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("9) Escreva um programa para ler as coordenadas (X,Y) de uma quantidade\r\n"
				+ "indeterminada de pontos no sistema\r\n"
				+ "cartesiano. Para cada ponto escrever o quadrante a que ele pertence. O\r\n"
				+ "algoritmo será encerrado quando pelo\r\n"
				+ "menos uma de duas coordenadas for NULA (nesta situação sem escrever mensagem\r\n"
				+ "alguma).");
		
		System.out.println("--- Informe as coordenadas X e Y ---");
		System.out.print("X: ");
		double x = sc.nextDouble();
		System.out.print("Y: ");
		double y = sc.nextDouble();
		
		while (x != 0 && y != 0) {
			if (x > 0 && y > 0) {
				System.out.println("primeiro");
			} else if (x < 0 && y > 0) {
				System.out.println("segundo");
			} else if (x < 0 && y < 0) {
				System.out.println("terceiro");
			} else if (x > 0 && y < 0) {
				System.out.println("quarto");
			} else {
				break;
			}
		
			System.out.print("X: ");
			x = sc.nextDouble();
			System.out.print("Y: ");
			y = sc.nextDouble();
		}
		
		sc.close();
	}

}
