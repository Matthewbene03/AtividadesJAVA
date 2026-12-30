package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc6 {

	public static void main(String[] args) {
	Locale.setDefault(Locale.US);
	Scanner sc = new Scanner(System.in);
	
	System.out.println("6) Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B e C. Em seguida, calcule e mostre:\r\n"
			+ "a) a área do triângulo retângulo que tem A por base e C por altura.\r\n"
			+ "b) a área do círculo de raio C. (pi = 3.14159)\r\n"
			+ "c) a área do trapézio que tem A e B por bases e C por altura.\r\n"
			+ "d) a área do quadrado que tem lado B.\r\n"
			+ "e) a área do retângulo que tem lados A e B.");
	
	float a = sc.nextFloat();
	float b = sc.nextFloat();
	float c = sc.nextFloat();
	
	System.out.printf("TRIANGULO: %.3f\n", ((a*c)/2));
	System.out.printf("CIRCULO: %.3f\n", (Math.PI*Math.pow(c, 2)));
	System.out.printf("TRAPEZIO: %.3f\n", (((a+b)*c)/2));
	System.out.printf("QUADRADO: %.3f\n", (b*b));
	System.out.printf("RETANGULO: %.3f\n", (a*b));
	
	sc.close();

	}
}
