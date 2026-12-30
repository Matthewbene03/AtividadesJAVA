package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import entities.Employee;
import entities.Product;

public class App {
	public static void main(String[] args) {
		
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