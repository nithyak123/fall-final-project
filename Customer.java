public class Customer {
	private String name;
private OrderQueue queue; 
	private TransactionHistory history;
	private double cashSpent;

	public Customer(String name) {}

	public boolean placeOrder(){}
	public boolean cancelOrder() {}
	public Order returnOrder(){}

	public Transaction executeOrder(Order order) { return null; }
	public boolean returnLastItem() { return false; }

	public String getName() { return null; }
	public OrderQueue getOrderQueue() { return null; }
	public TransactionHistory getTransactionHistory() { return null; }
	public double cashSpent() { return cashSpent;}

	public String toString() { return null; }

}
