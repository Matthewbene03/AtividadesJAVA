package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc9 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("9) Fazer um programa para ler um conjunto de nomes de pessoas e suas respectivas idades. Os nomes\r\n"
				+ "devem ser armazenados em um vetor, e as idades em um outro vetor. Depois, mostrar na tela o nome\r\n"
				+ "da pessoa mais velha. ");
		
		System.out.print("Quantas pessoas voce vai digitar? ");
		int num = sc.nextInt();
		String[] vetNomePessoa = new String[num];
		int[] vetIdadePessoa = new int[num];
		
		int idadePessoaVelha = 0;
		String nomePessoaVelha = "";
		if(num == 0) {
			nomePessoaVelha = "Não foi informado nenhuma pessoa";
		}
		
		for (int i = 0; i < num; i++) {
			sc.nextLine();
			System.out.println("Dados da " + (i+1) +"a pessoa: ");
			
			System.out.print("Nome: ");
			vetNomePessoa[i] = sc.nextLine();
			
			System.out.print("Idade: ");
			vetIdadePessoa[i] = sc.nextInt();
			
			if(vetIdadePessoa[i] > idadePessoaVelha) {
				idadePessoaVelha = vetIdadePessoa[i];
				nomePessoaVelha = vetNomePessoa[i];
			}
		}
		
		System.out.println("PESSOA MAIS VELHA: " + nomePessoaVelha);
		
		sc.close();
	}

}
