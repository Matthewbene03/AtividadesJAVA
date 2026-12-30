package application;

import java.util.Scanner;

public class Exerc10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("3) Um Posto de combustíveis deseja determinar qual de seus produtos tem a preferência de seus clientes. Escreva\r\n"
				+ "um algoritmo para ler o tipo de combustível abastecido (codificado da seguinte forma: 1.Álcool 2.Gasolina 3.Diesel\r\n"
				+ "4.Fim). Caso o usuário informe um código inválido (fora da faixa de 1 a 4) deve ser solicitado um novo código (até\r\n"
				+ "que seja válido). O programa será encerrado quando o código informado for o número 4. Deve ser escrito a\r\n"
				+ "mensagem: \"MUITO OBRIGADO\" e a quantidade de clientes que abasteceram cada tipo de combustível, conforme exemplo.");
		
		System.out.println("--- Informe o tipo de combustivel ---");
		int tipoCombustivel = sc.nextInt();
		int qtdAlccol = 0;
		int qtdGasolina = 0;
		int qtdDiesel = 0;
		
		while(tipoCombustivel != 4) {
			if(tipoCombustivel == 1) {
				qtdAlccol++;
			} else if(tipoCombustivel == 2) {
				qtdGasolina++;
			} else if(tipoCombustivel == 3) {
				qtdDiesel++;
			}
			
			tipoCombustivel = sc.nextInt();
		}
		
		System.out.println("MUITO OBRIGADO\n"
				+ "Alcool: " + qtdAlccol
				+ "\nGasolina: " + qtdGasolina
				+ "\nDiesel: " + qtdDiesel);
		
		
		sc.close();
	}

}
