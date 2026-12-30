package application;

import java.util.Scanner;

public class Exerc4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("4) Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo, sabendo que o mesmo pode\r\n"
				+ "começar em um dia e terminar em outro, tendo uma duração mínima de 1 hora e máxima de 24 horas.");
		
		int horaInicial = sc.nextInt();
		int horaFinal = sc.nextInt();
		int duracao = 0;
		
		if(horaInicial > horaFinal) {
			duracao = (24 - horaInicial) + horaFinal;
		} else if(horaFinal > horaInicial) {
			duracao = horaFinal - horaInicial;
		} else {
			duracao = 24;
		}
				
		System.out.println("O JOGO DUROU " + duracao + " HORA(S)");
		
		sc.close();
	}
}
