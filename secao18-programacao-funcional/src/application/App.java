package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import entities.Employee;
import entities.Product;

public class App {
	public static void main(String[] args) {
//		Fazer um programa para ler os dados (nome, email e salário)
//		de funcionários a partir de um arquivo em formato .csv.
//		Em seguida mostrar, em ordem alfabética, o email dos
//		funcionários cujo salário seja superior a um dado valor
//		fornecido pelo usuário.
//		Mostrar também a soma dos salários dos funcionários cujo
//		nome começa com a letra 'M'.
//		Veja exemplo na próxima página.
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		List<Employee> employees = new ArrayList<>();
		
		System.out.print("Enter full file path: ");
		String path = sc.next();
		System.out.print("Enter salary: ");
		Double salary = sc.nextDouble();
		
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			
			String line = br.readLine();
			while(line != null) {
				String[] contEmployeeCsv = line.split(",");
				String nameEmployee = contEmployeeCsv[0];
				String emailEmployee = contEmployeeCsv[1];
				Double salaryEmployee = Double.parseDouble(contEmployeeCsv[2]);
				employees.add(new Employee(nameEmployee, emailEmployee, salaryEmployee));
				line = br.readLine();
			}
			
			List<String> emailsEmployees = employees.stream().filter(e -> e.getSalary() > salary).map(e -> e.getEmail()).sorted().collect(Collectors.toList());
			System.out.println("Email of people whose salary is more than 2000.00:");
			emailsEmployees.forEach(e -> System.out.println(e));
			
			Double sum = employees.stream().filter(e -> e.getName().charAt(0) == 'M').map(e -> e.getSalary()).reduce(0.0, (x, y) -> x + y);
			System.out.println("Sum of salary of people whose name starts with 'M': " + String.format("%.2f", sum));
			
			
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		sc.close();
	}
}

//Locale.setDefault(Locale.US);
//List<Product> products = new ArrayList<>();
//
//products.add(new Product("TV", 1000.00));
//products.add(new Product("Mouse", 100.00));
//products.add(new Product("Notebook", 2000.00));
//products.add(new Product("Playstation 5", 5000.00));
//products.add(new Product("Lanterna", 20.00));
//
//// Exercício 1 — Predicate e Consumer
//// Crie uma lista de produtos. Utilize Predicate para selecionar produtos com preço superior a R$ 100 e Consumer para imprimir seus nomes.
//
//List<Product> productsCopy1 = new ArrayList<>(products);
//System.out.println("----------   productsCopy1   ----------");
//productsCopy1.removeIf(p -> p.getPrice() < 100);
//productsCopy1.forEach(p -> System.out.println(p.getName()));
//
//// Exercício 2 — Function
//// Crie uma Function que receba um objeto Employee e retorne seu salário anual (salário mensal × 12). Depois, execute essa função.
//
//List<Employee> employees = new ArrayList<>();
//
//employees.add(new Employee("Employee1", 1000.00));
//employees.add(new Employee("Employee2", 1050.00));
//employees.add(new Employee("Employee3", 2000.00));
//employees.add(new Employee("Employee4", 5000.00));
//employees.add(new Employee("Employee5", 2100.00));
//
//List<Employee> employeesCopy1 = new ArrayList<>(employees);
//System.out.println("----------   employeesCopy1   ----------");
//List<Double> salaryAnual = employeesCopy1.stream().map(Employee::salaryAnual).collect(Collectors.toList());
//salaryAnual.forEach(s -> System.out.println("Salario: R$ " + String.format("%.2f", s)));
//
//// Exercício 3 — Stream
//// Com uma lista de funcionários, filtre aqueles que ganham mais de R$ 3.000, obtenha seus nomes, ordene alfabeticamente e imprima o resultado.
//
//List<Employee> employeesCopy2 = new ArrayList<>(employees);
//System.out.println("----------   employeesCopy2   ----------");
//List<String> namesEmployee = employeesCopy2.stream().filter(e -> e.getPrice() >= 3000).map(e -> e.getName()).sorted().collect(Collectors.toList());
//namesEmployee.forEach(n -> System.out.println(n));