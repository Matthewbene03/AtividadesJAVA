package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Pessoa;

public class Exerc3 {

	public static void main(String[] args) {
		 Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("3) Fazer um programa para ler nome, idade e altura de N pessoas, conforme exemplo. Depois, mostrar na\r\n"
				+ "tela a altura média das pessoas, e mostrar também a porcentagem de pessoas com menos de 16 anos,\r\n"
				+ "bem como os nomes dessas pessoas caso houver.");
		
		System.out.print("Quantas pessoas serao digitadas? ");
		int num = sc.nextInt();
		Pessoa[] vetPessoas = new Pessoa[num];
		double somaAltura = 0.0;
		int qtd16Anos = 0;
		
		
		for (int i = 0; i < vetPessoas.length; i++) {
			System.out.println("Dados da " + (i+1) +"° pessoa:");
			
			sc.nextLine();
			System.out.print("Nome: ");
			String nomePessoa = sc.nextLine();
			System.out.print("Idade: ");
			int idadePessoa = sc.nextInt();
			System.out.print("Altura: ");
			double alturaPessoa = sc.nextDouble();
			
			vetPessoas[i] = new Pessoa(nomePessoa, idadePessoa, alturaPessoa);
		}
		
		for (int i = 0; i < vetPessoas.length; i++) {
			somaAltura += vetPessoas[i].getAltura();			
			if(vetPessoas[i].getIdade() < 16) {
				qtd16Anos++;
			}
		}

		System.out.printf("\n\n\nAltura média: %.2f\n", somaAltura/vetPessoas.length);
		System.out.println("Pessoas com menos de 16 anos: " + (((double) qtd16Anos/vetPessoas.length) * 100) + "%");
		
		for (int i = 0; i < vetPessoas.length; i++) {
			if(vetPessoas[i].getIdade() < 16) {
				System.out.println(vetPessoas[i].getNome());
			}
		}

		sc.close();
	}

}
