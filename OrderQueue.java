import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Holds a customer's pending orders in a queue (FIFO)
 * so the oldest order is processed first
 * Pending orders can be cancelled by ID
 */

public class OrderQueue {
	private Queue<Order> orders;
	
    public OrderQueue() {
        this.orders = new ArrayDeque<>();
    }

	public void enqueue(Order order) {
        orders.offer(order);
    }
	public Order dequeue() {
         return orders.poll(); 
    }
	public Order peek() { 
        return orders.peek(); 
    }
	public boolean cancel(int id) { 
        Queue<Order> tempQueue = new ArrayDeque<>();
        boolean found = false;
        while (!orders.isEmpty()) {
            Order order = orders.poll();
            if (order.getId() == id) {
                found = true;
            } else {
                tempQueue.offer(order);
            }
        }
        orders = tempQueue;
        return found;
    }
	public boolean isEmpty() { 
        return orders.isEmpty();
    }
	public int size() { 
        return orders.size(); 
    }
    public double getTotalPrice(){
        double totalPrice = 0;
        for (Order order : orders) {
            totalPrice += order.getTotal();
        }
        return totalPrice;
    }
	public void printOrders() {
        for (Order order : orders) {
            System.out.println(order);
        }
    }
	public Queue<Order> getOrders() { 
        return orders; 
    }
}
