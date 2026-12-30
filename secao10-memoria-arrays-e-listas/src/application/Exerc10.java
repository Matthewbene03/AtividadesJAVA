package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc10 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("10) Fazer um programa para ler um conjunto de N nomes de alunos, bem como as notas que eles tiraram\r\n"
				+ "no 1º e 2º semestres. Cada uma dessas informações deve ser armazenada em um vetor. Depois, imprimir\r\n"
				+ "os nomes dos alunos aprovados, considerando aprovados aqueles cuja média das notas seja maior ou\r\n"
				+ "igual a 6.0 (seis). ");
		
		System.out.print("Quantas pessoas voce vai digitar? ");
		int num = sc.nextInt();
		
		String[] vetNomeAluno = new String[num];
		double[] vetPrimeiraNotaAluno = new double[num];
		double[] vetSegundaNotaAluno = new double[num];
		
		for (int i = 0; i < num; i++) {
			sc.nextLine();
			System.out.println("Digite nome, primeira e segunda nota do " + (i+1) +"o aluno: ");
			
			System.out.print("Nome: ");
			vetNomeAluno[i] = sc.nextLine();
			
			System.out.print("Primeira nota: ");
			vetPrimeiraNotaAluno[i] = sc.nextDouble();
			
			System.out.print("Segunda nota: ");
			vetSegundaNotaAluno[i] = sc.nextDouble();

		}
		
		System.out.println("Alunos aprovados: ");
		for (int i = 0; i < num; i++) {
			double mediaNotas = (vetPrimeiraNotaAluno[i] + vetSegundaNotaAluno[i]) / 2;
			if(mediaNotas >= 6) {
				System.out.println(vetNomeAluno[i]);
			}
		}
		
		sc.close();
	}

}
