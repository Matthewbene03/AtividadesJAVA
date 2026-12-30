package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc8 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double salario = sc.nextDouble();
		
		if(salario >= 0 && salario <= 2000) {
			System.out.println("Isento");
		} else if(salario > 2000 && salario <= 3000) {
			double dif = (salario - 2000) * 0.08;
			System.out.printf("R$ %.2f", dif);
		} else if(salario > 3000 && salario <= 4500) {
			double dif = ((salario - 3000)*0.18) + 1000*0.08;
			System.out.printf("R$ %.2f", dif);
		} else {
			double dif = ((salario - 4500)*0.28) + 1500*0.18 + 1000*0.08;
			System.out.printf("R$ %.2f", dif);
		}
		
		sc.close();
	}
}
