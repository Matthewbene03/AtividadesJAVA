package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UsedProduct extends Product{
	private LocalDate manufactureDate;

	public UsedProduct() {
		super();
	}

	public UsedProduct(String name, Double price, LocalDate manufactureDate) {
		super(name, price);
		this.manufactureDate = manufactureDate;
	}

	@Override
	public String priceTag() {
		StringBuilder sb = new StringBuilder();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		sb.append(this.getName() + "(used)");
		sb.append(" $ " + String.format("%.2f", this.getPrice()));
		sb.append(" (Manufacture date: "+ dtf.format(manufactureDate) +")");
		
		return sb.toString();
	}
}
