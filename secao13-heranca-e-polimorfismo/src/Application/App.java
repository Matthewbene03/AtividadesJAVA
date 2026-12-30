package Application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		List<TaxPayer> listTaxPayer = new ArrayList<>();
		
		System.out.print("Enter the number of tax payers: ");
		Integer qtdTaxPayer = sc.nextInt();
		
		for(int i = 0; i<qtdTaxPayer; i++) {
			System.out.println("Tax payer #"+(i+1)+" data:");
			System.out.print("Individual or company (i/c)? ");
			Character typeCompany = sc.next().charAt(0);
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Anual income: ");
			Double anualIncome = sc.nextDouble();
			
			if(typeCompany == 'i') {
				System.out.print("Health expenditures: ");
				Double healthExpenditures = sc.nextDouble();
				
				TaxPayer tp = new Individual(name, anualIncome, healthExpenditures);
				listTaxPayer.add(tp);
			} else {
				System.out.print("Number of employees: ");
				Integer numberEmployees = sc.nextInt();
				
				TaxPayer tp = new Company(name, anualIncome, numberEmployees);
				listTaxPayer.add(tp);
			} 
		}
		
		System.out.println("TAXES PAID: ");
		Double soma = 0.0;
		for (TaxPayer taxPayer : listTaxPayer) {
			System.out.println(taxPayer);
			soma += taxPayer.tax();
		}
		System.out.println("Total Taxes: $ " + String.format("%.2f",soma));
		sc.close();
	}
}

//Scanner sc = new Scanner(System.in);
//Locale.setDefault(Locale.US);
//List<Employee> listEmployee = new ArrayList<>();
//
//System.out.print("Enter the number of employees: ");
//Integer qtdEmployee = sc.nextInt();
//
//for(int i = 0; i<qtdEmployee; i++) {
//	System.out.println("Employee #"+(i+1)+" data:");
//	System.out.print("Outsourced (y/n)? ");
//	Character outsourced = sc.next().charAt(0);
//	System.out.print("Name: ");
//	sc.nextLine();
//	String nameEmployee = sc.nextLine();
//	System.out.print("Hours: ");
//	Integer hoursEmployee = sc.nextInt();
//	System.out.print("Value per hour: ");
//	Double valuePerHourEmployee = sc.nextDouble();
//	
//	if(outsourced == 'y') {
//		System.out.print("Additional charge: ");
//		Double additionalCharge = sc.nextDouble();
//		
//		Employee employee = new OutsourcedEmployee(nameEmployee, hoursEmployee, valuePerHourEmployee, additionalCharge);
//		listEmployee.add(employee);	
//	} else {
//		Employee employee = new Employee(nameEmployee, hoursEmployee, valuePerHourEmployee);
//		listEmployee.add(employee);			
//	}
//}
//
//System.out.println("PAYMENTS:");
//for (Employee employee : listEmployee) {
//	System.out.println(employee);
//}
//
//
//sc.close();

//Scanner sc = new Scanner(System.in);
//Locale.setDefault(Locale.US);
//DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//List<Product> listProduct = new ArrayList<>();
//
//System.out.print("Enter the number of Product: ");
//Integer qtdProduct = sc.nextInt();
//
//for(int i = 0; i<qtdProduct; i++) {
//	System.out.println("Product #"+(i+1)+" data:");
//	System.out.print("Common, used or imported (c/u/i)? ");
//	Character typeProduct = sc.next().charAt(0);
//	System.out.print("Name: ");
//	sc.nextLine();
//	String nameProduct = sc.nextLine();
//	System.out.print("Price: ");
//	Double priceProduct = sc.nextDouble();
//	
//	if(typeProduct == 'c') {
//		Product p = new Product(nameProduct, priceProduct);
//		listProduct.add(p);
//	} else if(typeProduct == 'u') {
//		System.out.print("Manufacture date (DD/MM/YYYY): ");
//		sc.nextLine();
//		String dateManufacture = sc.nextLine();
//		
//		Product p = new UsedProduct(nameProduct, priceProduct, LocalDate.parse(dateManufacture, dtf));
//		listProduct.add(p);
//	} else {
//		System.out.print("Customs fee: ");
//		Double customsFee = sc.nextDouble();
//		
//		Product p = new ImportedProduct(nameProduct, priceProduct, customsFee);
//		listProduct.add(p);
//	}
//}
//
//System.out.println("PRICE TAGS:");
//for (Product product : listProduct) {
//	System.out.println(product.priceTag());
//}
//
//sc.close();
