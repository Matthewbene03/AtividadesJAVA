package application;

import java.util.Scanner;

public class Exerc7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("7) Leia 2 valores com uma casa decimal (x e y), que devem representar as coordenadas\r\n"
				+ "de um ponto em um plano. A seguir, determine qual o quadrante ao qual pertence o\r\n"
				+ "ponto, ou se está sobre um dos eixos cartesianos ou na origem (x = y = 0).");
		
		double x = sc.nextDouble();
		double y = sc.nextDouble();
		
		if(x>0 && y>0) {
			System.out.println("Q1");
		} else if(x<0 && y>0) {
			System.out.println("Q2");
		} else if(x<0 && y<0) {
			System.out.println("Q3");
		} else if(x>0 && y<0) {
			System.out.println("Q4");
		} else if(x==0 && y!=0) {
			System.out.println("Eixo X");
		} else if(x!=0 && y==0) {
			System.out.println("Eixo Y");
		} else {
			System.out.println("Origem");
		}
		
		sc.close();
	}
}
