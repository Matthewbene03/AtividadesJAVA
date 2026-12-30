package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Estudantes;
import entities.Quarto;

public class Exerc11 {

	public static void main(String[] args) {		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		final int qtdQuartos = 10;
		
		System.out.print("Quantos estudantes vão alugar o quarto? ");
		int qtdEstudantes = sc.nextInt();
		
		Quarto[] listaQuartos = new Quarto[qtdQuartos];
		
		for (int i = 0; i < qtdEstudantes; i++) {
			sc.nextLine();
			System.out.println("Rent #"+(i+1));
			
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			
			System.out.print("Email: ");
			String email = sc.nextLine();

			System.out.print("Room: ");
			int room = sc.nextInt();
			
			Estudantes estudante = new Estudantes(nome, email);
			Quarto quarto = new Quarto(estudante, room);
			listaQuartos[room] = quarto;
		}
		
		System.out.println("Busy rooms: ");
		for (int i = 0; i < listaQuartos.length; i++) {
			if(listaQuartos[i] != null) {
				System.out.println(listaQuartos[i]);
			} 
		}
		
		sc.close();

	}
}
