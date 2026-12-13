public class Transaction {
	private Order order;
	private double price;
	private LocalDateTime timestamp;
	private boolean returned;

public Transaction (Order order, double price, LocalDateTime timestamp) {}

public Order getOrder() {return null;}
public double getPrice() { return 0; }
public LocalDateTime getTimestamp() { return null; }
public boolean isReturned() { return false; }
public void return(){}
public String toString() { return null; }
}
