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


	/**
	 * Transaction class constructor
	 * @param order processed and to be completed
	 */
	public Transaction (Order order) {
		this.order = order;
		this.price = order.getTotal();
		this.timestamp = LocalDateTime.now();
		returned = false;
	}

	/**
	 * Order param getter
	 * @return completed order
	 */
	public Order getOrder() {return order;}

	/**
	 * price param getter
	 * @return price of order
	 */
	public double getPrice() { return price; }

	/**
	 * timestamp  param getter
	 * @return timestamp of transaction creation
	 */
	public LocalDateTime getTimestamp() { return timestamp; }

	/**
	 * returned param getter
	 * @return if order is returned or not
	 */
	public boolean isReturned() {return returned; }

	/**
	 * marks transaction as returned
	 * @return true if newly marked as returned; false if already returned
	 */
	public boolean markReturned() {
		if (returned) return false;
		returned  = true;
		return true;
	}

	/**
	 * turns Transaction into a readable string
	 * @return order id, price, time, and [RETURNED] if returned
	 */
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
