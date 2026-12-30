package entities;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import entities.enums.OrderStatus;

public class Order {
	private Instant moment;
	private OrderStatus status;
	
	private Client client;
	List<OrderItem> listOrderItem;
	
	public Order() {
		this.listOrderItem = new ArrayList<>();
	}

	public Order(Instant moment, OrderStatus status, Client client) {
		this.listOrderItem = new ArrayList<>();
		this.moment = moment;
		this.status = status;
		this.client = client;
	}

	public Instant getMoment() {
		return moment;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	
	public Client getClient() {
		return client;
	}

	public List<OrderItem> getListOrderItem() {
		return listOrderItem;
	}

	public void addItem(OrderItem item) {
		if(this.listOrderItem.contains(item)) {
			return;
		}
		
		this.listOrderItem.add(item);
	}

	public void removeItem(OrderItem item) {
		if(!this.listOrderItem.contains(item)) {
			return;
		}
		
		this.listOrderItem.remove(item);
	}
	
	public Double total() {
		Double soma = 0.0;
		
		for (OrderItem orderItem : listOrderItem) {
			soma += orderItem.subTotal();
		}
		
		return soma;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		DateTimeFormatter ftm1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").withZone(ZoneId.systemDefault());
		DateTimeFormatter ftm2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		
		sb.append("\nOrder moment: " + ftm1.format(moment));
		sb.append("\nOrder status: " + this.status);
		sb.append("\nClient: " + this.client.getName());
		sb.append(" ("+ ftm2.format(this.client.getBirthDate()) +") - ");
		sb.append(this.client.getEmail());
		sb.append("\nOrder items: \n");
		
		Double soma = 0.0;
		for (OrderItem orderItem : listOrderItem) {
			soma += orderItem.subTotal();
			sb.append(orderItem);
		}
		sb.append("Total price: $" + soma);
		
		return sb.toString();
	}
}
