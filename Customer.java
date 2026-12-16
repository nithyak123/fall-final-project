/**
 * A shopper who can place, cancel, and return orders
 * Keeps track of pending orders, transaction history and total money spent
 */
public class Customer {
	private String name;
    private OrderQueue queue; 
	private TransactionHistory history;
	private double cashSpent;

	public Customer(String name) {
        this.name = name;
        this.queue = new OrderQueue();
        this.history = new TransactionHistory();
        this.cashSpent = 0.0;
    }

	public boolean placeOrder(Order order) {
        if (order == null) {
            return false;
        }
        queue.enqueue(order);
        return true;
    }
	public boolean cancelOrder(int orderId) { 
        return queue.cancel(orderId);
    }
	public Transaction executeOrder() {
        if (queue.isEmpty()){
            return null;
        }
        Order tba = queue.dequeue();
        Transaction transaction = new Transaction(tba);
        history.push(transaction);
        cashSpent += transaction.getPrice();
        return transaction;
    }
	public boolean returnLastItem() { 
        if (!history.returnRecent()){
            return false;
        }

        cashSpent -= history.peek().getPrice();
        return true; }
        
	public OrderQueue getOrderQueue() { 
        return queue; 
    }
	public TransactionHistory getTransactionHistory() { 
        return history; 
    }
    public String getName() {
    return name;
    }
	public double cashSpent() { 
        return cashSpent;
    }
	public String toString() { 
        return (name + " - $" + String.format("%.2f", cashSpent)); 
    }

}
