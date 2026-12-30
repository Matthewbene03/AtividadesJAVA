package application;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;


public class App {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		DateTimeFormatter ftm = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Enter cliente data:");
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Birth date (DD/MM/YYYY): ");
		String birthDate = sc.nextLine();
		LocalDate dateBirth = LocalDate.parse(birthDate, ftm);
		
		Client c = new Client(name, email, dateBirth);
		
		System.out.println("Enter order data:");
		System.out.print("Status: ");
		String status = sc.nextLine();
		
		System.out.print("How many items to this order?");
		Integer manyItems = sc.nextInt();
		
		Order order = new Order(Instant.now(), OrderStatus.valueOf(status), c);
		
		for(int i = 0; i<manyItems; i++) {
			System.out.println("Enter #"+(i+1)+" item data");
			System.out.print("Product name: ");
			sc.nextLine();
			String nameProduct = sc.nextLine();
			System.out.print("Product price: ");
			Double priceProduct = sc.nextDouble();
			System.out.print("Quantity: ");
			Integer quantityProduct = sc.nextInt();
			
			Product p = new Product(nameProduct, priceProduct);
			OrderItem orderItem = new OrderItem(quantityProduct, priceProduct, p);
			
			order.addItem(orderItem);
		}
		
		System.out.println("\nOrder Summary:");
		System.out.println(order);
		
		sc.close();
	}
}

//Ler os dados de um trabalhador com N contratos (N fornecido pelo usuário). Depois, solicitar
//do usuário um mês e mostrar qual foi o salário do funcionário nesse mês, conforme exemplo
//(próxima página).

//Scanner sc = new Scanner(System.in);
//Locale.setDefault(Locale.US);
//DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//System.out.print("Enter department's name: ");
//String nameDepartment = sc.nextLine();
//Department dep = new Department(nameDepartment);
//
//System.out.println("Enter worker data: ");
//System.out.print("Name: ");
//String nameWorker = sc.nextLine();
//System.out.print("Level: ");
//String levelWorker = sc.nextLine();
//System.out.print("Base Salary: ");
//Double baseSalaryWorker = sc.nextDouble();
//Worker worker = new Worker(nameWorker, WorkerLevel.valueOf(levelWorker), baseSalaryWorker, dep);
//
//System.out.print("How many contracts to this worker?");
//Integer qtdContracts = sc.nextInt();
//
//for(int i = 0; i < qtdContracts; i++) {
//	System.out.println("Enter contract #"+(i+1)+" data:");
//	System.out.print("Date (DD/MM/YYYY): ");
//	sc.nextLine();
//	String date = sc.nextLine();
//	LocalDate dateLocal = LocalDate.parse(date, fmt1);
//	System.out.print("Value per hour: ");
//	Double valuePerHour = sc.nextDouble();
//	System.out.print("Duration(hours): ");
//	Integer hours = sc.nextInt();
//	
//	HourContract contract = new HourContract(dateLocal, valuePerHour, hours);
//	worker.addContract(contract);
//}
//
//System.out.print("Enter month and year to calculate income (MM/YYYY):");
//sc.nextLine();
//String date = "01/";
//date += sc.nextLine();
//LocalDate dateLocal = LocalDate.parse(date, fmt1);
//Double income = worker.income(dateLocal.getYear(), dateLocal.getMonthValue());
//
//System.out.println("Nome: " + worker.getName());
//System.out.println("Departamento: " + worker.getDepartment().getName());
//System.out.println("Ganho para " + (dateLocal.getMonthValue()) + "/"+ dateLocal.getYear() +": " + String.format("%.2f", income));
//
//sc.close();

//Scanner sc = new Scanner(System.in);
//Locale.setDefault(Locale.US);
//
//Instant instant1 = Instant.parse("2018-06-21T16:05:44Z");
//String title1 = "Traveling to New Zealand";
//String content1 = "I'm going to visit this wonderful country!";
//Integer likes1 = 12;
//Post p1 = new Post(instant1, title1, content1, likes1);
//
//Comment comment1p1 = new Comment("Have a nice trip");
//Comment comment2p1 = new Comment("Wow that's awesome!");
//
//p1.addComment(comment1p1);
//p1.addComment(comment2p1);
//
//Instant instant2 = Instant.parse("2018-07-29T02:14:19Z");
//String title2 = "Good night guys";
//String content2 = "See you tomorrow";
//Integer likes2 = 5;
//Post p2 = new Post(instant2, title2, content2, likes2);
//
//Comment comment1p2 = new Comment("Good night");
//Comment comment2p2 = new Comment("May the Force be with you");
//
//p2.addComment(comment1p2);
//p2.addComment(comment2p2);
//
//System.out.println(p1.toString());
//System.out.println();
//System.out.println(p2.toString());
//
//sc.close();