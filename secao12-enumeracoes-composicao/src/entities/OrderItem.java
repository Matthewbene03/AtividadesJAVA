package entities;

import java.util.Locale;

public class OrderItem {
	private Integer quantity;
	private Double price;
	
	private Product product;
	
	public OrderItem() {
	}

	public OrderItem(Integer quantity, Double price, Product product) {
		this.quantity = quantity;
		this.price = price;
		this.product = product;
	}
	
	public Double subTotal() {
		return this.quantity * this.price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public Double getPrice() {
		return price;
	}

	public Product getProduct() {
		return product;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append(this.product.getName());
		sb.append(", $" + this.product.getPrice());
		sb.append(", Quantity: " + this.getQuantity());
		sb.append(", Subtotal: $" + this.subTotal() + "\n");
		
		return sb.toString();
	}
}
