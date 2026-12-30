package model.service;

public class PaypalService implements OnlinePaymentService {

	@Override
	public Double paymentFee(Double amount) {
		return amount * (2 / 100.0);
	}

	@Override
	public Double interest(Double amount, Integer months) {
		return amount * (months / 100.0);
	}
}
