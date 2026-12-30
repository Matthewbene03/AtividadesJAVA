package model.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.entities.Contract;
import model.entities.Installment;

public class ContractService {
	
	private OnlinePaymentService paymentService;
	
	public ContractService(OnlinePaymentService paymentService) {
		this.paymentService = paymentService;
	}
	
	public void processContract(Contract contract, Integer months) {
		Double parcelas = contract.getTotalValue()/months;
		for(int i = 1; i <= months; i++) {
			LocalDate dueDate = contract.getDate().plusMonths(i);			
			Double interest = paymentService.interest(parcelas, i);			
			Double amount = parcelas + paymentService.paymentFee(parcelas + interest) + interest;			
			contract.getInstallments().add(new Installment(dueDate, amount));
		}
	}
}
