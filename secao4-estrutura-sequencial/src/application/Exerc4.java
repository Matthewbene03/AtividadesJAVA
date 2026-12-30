package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc4 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("4) Fazer um programa que leia o número de um funcionário, seu número de\r\n"
				+ "horas trabalhadas, o valor que recebe por / hora e calcula o salário desse\r\n"
				+ "funcionário. seguir, mostre o número e o salário do funcionário, com duas\r\n"
				+ "casas decimais.");

		int numeroFuncionario = sc.nextInt();
		int horasFuncionario = sc.nextInt();
		double valorPorHora = sc.nextDouble();

		System.out.println("NUMBER = " + numeroFuncionario);
		System.out.println("SALARY = U$ " + (horasFuncionario * valorPorHora));

		sc.close();
	}
}
