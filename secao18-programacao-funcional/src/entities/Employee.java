package entities;

public class Employee {
	private String name;
	private Double price;
	
	public Employee(String name, Double price) {
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
	
	public Double salaryAnual() {
		return this.price*12;
	}

	@Override
	public String toString() {
		return this.name + ": R$ " + String.format("%.2f", this.price);
	}
}
