package entities;

public class CurrencyConverter {
	public static double iof = 0.06;
	
	public static double paidInReais(double dolarPrice, double manyDollars) {
		double valorEmDolar = manyDollars*dolarPrice + manyDollars*dolarPrice*iof;
		return valorEmDolar;
	}
}
