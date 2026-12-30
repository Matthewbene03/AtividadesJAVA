package aplicattion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

import entities.Candidato;

public class App {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Map<String, Candidato> listCandidatos = new LinkedHashMap<>();

		// Fazer um programa para ler os alunos dos cursos A, B e C que o Alex da aula
		System.out.print("Enter file full path: ");
		String path = sc.nextLine();

		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line = br.readLine();
			while (line != null) {
				String[] candidatoCsv = line.split(",");
				String key = candidatoCsv[0];
				String nomeCandidato = candidatoCsv[0];
				Integer votos = Integer.parseInt(candidatoCsv[1]);
				
				if(listCandidatos.containsKey(key)) {
					listCandidatos.get(key).somarVotos(votos);
				} else{
					Candidato candidato = new Candidato(nomeCandidato);	
					candidato.somarVotos(votos);
					listCandidatos.put(key, candidato);
				}
				
				line = br.readLine();
			}
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		for(String key: listCandidatos.keySet()) {
			System.out.println(listCandidatos.get(key));
		}

		sc.close();
	}
}

// Exercício proposto (Set)

//Em um portal de cursos online, cada usuário possui um código único, representado por
//um número inteiro.
//Cada instrutor do portal pode ter vários cursos, sendo que um mesmo aluno pode se
//matricular em quantos cursos quiser. Assim, o número total de alunos de um instrutor não
//é simplesmente a soma dos alunos de todos os cursos que ele possui, pois pode haver
//alunos repetidos em mais de um curso.
//O instrutor Alex possui três cursos A, B e C, e deseja saber seu número total de alunos.
//Seu programa deve ler os alunos dos cursos A, B e C do instrutor Alex, depois mostrar a
//quantidade total e alunos dele, conforme exemplo.

//public static void main(String[] args) {
//	Locale.setDefault(Locale.US);
//	Scanner sc = new Scanner(System.in);
//	Set<Integer> listIdStudents = new HashSet<>();
//	
//	// Fazer um programa para ler os alunos dos cursos A, B e C que o Alex da aula
//	
//	System.out.print("How many students for course A?");
//	Integer qtdStudentsCourseA = sc.nextInt();
//	addSet(qtdStudentsCourseA, listIdStudents, sc);
//	
//	System.out.print("How many students for course B?");
//	Integer qtdStudentsCourseB = sc.nextInt();
//	addSet(qtdStudentsCourseB, listIdStudents, sc);
//
//	System.out.print("How many students for course C?");
//	Integer qtdStudentsCourseC = sc.nextInt();
//	addSet(qtdStudentsCourseC, listIdStudents, sc);
//	
//	System.out.println("Total students: " + listIdStudents.size());
//	
//	sc.close();
//}
//
//public static void addSet(Integer qtdStudent, Set<Integer> set, Scanner scan) {
//	for (int i = 0; i < qtdStudent; i++) {
//		set.add(scan.nextInt());
//	}
//}

// Exercício proposto (Map)

//Na contagem de votos de uma eleição, são gerados vários registros
//de votação contendo o nome do candidato e a quantidade de votos
//(formato .csv) que ele obteve em uma urna de votação. Você deve
//fazer um programa para ler os registros de votação a partir de um
//arquivo, e daí gerar um relatório consolidado com os totais de cada
//candidato.
