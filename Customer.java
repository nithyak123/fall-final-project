/**
 * A shopper who can place, cancel, and return orders
 * Keeps track of pending orders, transaction history and total money spent
 */
public class Customer {
	private String name;
    private OrderQueue queue; 
	private TransactionHistory history;
	private double cashSpent;

    /**
     * Customer constructor
     * @param name of customer
     */
	public Customer(String name) {
        this.name = name;
        this.queue = new OrderQueue();
        this.history = new TransactionHistory();
        this.cashSpent = 0.0;
    }

    /**
     * Customer placed order is added to queue
     * @param order customer placed
     * @return true if order placed successful, false if not
     */
	public boolean placeOrder(Order order) {
        if (order == null) {
            return false;
        }
        queue.enqueue(order);
        return true;
    }

    /**
     * cancels pending order by ID
     * @param orderId order identified by unique id
     * @return true if the order was cancelled, false if not found
     */
	public boolean cancelOrder(int orderId) { 
        return queue.cancel(orderId);
    }

    /**
     * execute order customer placed and adds new transaction onto history stack
     * @return new transaction completed, or null if no orders are pending
     */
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

    /**
     * returns the customer's most recent purchase and refunds its price
     * @return true if item was returned, false if not
     */
	public boolean returnLastItem() {
        if (!history.returnRecent()){
            return false;
        }

        cashSpent -= history.peek().getPrice();
        return true; }

    /**
     * order queue param getter
     * @return queue of pending orders
     */
	public OrderQueue getOrderQueue() {
        return queue;
    }

    /**
     * transaction history param getter
     * @return history of completed transactions
     */
	public TransactionHistory getTransactionHistory() {
        return history;
    }

    /**
     * name param getter
     * @return name of customer
     */
    public String getName() {
        return name;
    }

    /**
     * cashSpent param getter
     * @return total cash spent, minus returns
     */
	public double cashSpent() {
        return cashSpent;
    }

    /**
     * formats customer as a readable string
     * @return customer name and total cash spent
     */
	public String toString() {
        return (name + " - $" + String.format("%.2f", cashSpent));
    }

}
