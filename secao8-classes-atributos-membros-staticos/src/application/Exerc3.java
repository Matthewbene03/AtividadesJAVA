package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Student;

public class Exerc3 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Student student = new Student();
		
		System.out.print("Name: ");
		student.nome = sc.nextLine();
		
		System.out.print("Nota 1: ");
		student.notaPrimeiroSemestre = sc.nextDouble();
		
		System.out.print("Nota 2: ");
		student.notaSegundaSemestre = sc.nextDouble();
		
		System.out.print("Nota 3: ");
		student.notaTerceiroSemestre = sc.nextDouble();
		
		System.out.println(student);
		
				
		sc.close();
	}

}
