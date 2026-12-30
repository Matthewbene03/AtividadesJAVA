package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.entities.Installment;
import model.service.ContractService;
import model.service.PaypalService;

public class App {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Entre os dados do contrato: ");
		
		System.out.print("Numero: ");
		Integer number = sc.nextInt();
		System.out.print("Data (dd/MM/yyyy): ");
		sc.nextLine();
		LocalDate date = LocalDate.parse(sc.nextLine(), fmt);
		System.out.print("Valor do contrato: ");
		Double totalValue = sc.nextDouble();
		System.out.print("Entre com o numero de parcelas: ");
		Integer numParcelas = sc.nextInt();
		
		//Instanciar o contrato e service
		Contract contract = new Contract(number, date, totalValue);
		ContractService service = new ContractService(new PaypalService());
		service.processContract(contract, numParcelas);

		if(contract.getInstallments() != null) {
			System.out.println("Parcelas: ");
			for (Installment installment : contract.getInstallments()) {
				System.out.println(installment);
			}
		}
		
	}
}
