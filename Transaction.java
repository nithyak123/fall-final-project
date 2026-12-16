import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * A completed order
 * Stores price paid at time of purchase and whether purchase has been returned or not
 */

public class Transaction {
	private Order order;
	private double price;
	private LocalDateTime timestamp;
	private boolean returned;

	public Transaction (Order order) {
		this.order = order;
		this.price = order.getTotal();
		this.timestamp = LocalDateTime.now();
		returned = false;
	}

	public Order getOrder() {return order;}
	public double getPrice() { return price; }
	public LocalDateTime getTimestamp() { return timestamp; }
	public boolean isReturned() {return returned; }
	public boolean markReturned() {
		if (returned) return false;
		returned  = true;
		return true;
	}

	@Override
	public String toString() {
		String full = "";
		full =  "Order #" + order.getId() +  " - $" + String.format("%.2f", price)+  " - " + timestamp.format(DateTimeFormatter.ofPattern("HH:mm"));
		if (returned){
			full  = full + " [RETURNED]";
		}
		return full;
	}
}
