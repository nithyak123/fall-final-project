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
        queue.enqueue(order);
        return true;
    }
	public boolean cancelOrder(int orderId) { 
        return queue.cancel(orderId);
    }
	public Transaction executeOrder(Order order) { 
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
        if (history.isEmpty()){
            return false;
        }
        Transaction recent = history.pop();
        if ((!recent.isReturned())||recent.markReturned()){
            recent.markReturned();
            cashSpent -= recent.getPrice();
            history.push(recent);
            return true;
        }
        return false;
    }

	public String getName() { 
        return name; 
    }
	public OrderQueue getOrderQueue() { 
        return queue; 
    }
	public TransactionHistory getTransactionHistory() { 
        return history; 
    }
	public double cashSpent() { 
        return cashSpent;
    }
	public String toString() { 
        return (name + " - $" + String.format("%.2f", cashSpent)); 
    }

}
