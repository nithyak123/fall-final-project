import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Holds a customer's pending orders in a queue (FIFO)
 * so the oldest order is processed first
 * Pending orders can be cancelled by ID
 */

public class OrderQueue {
	private Queue<Order> orders;

    /**
     * OrderQueue class constructor
     */
    public OrderQueue() {
        this.orders = new ArrayDeque<>();
    }

    /**
     * adds order onto orders queue
     * @param order to add
     */
	public void enqueue(Order order) {
        orders.offer(order);
    }

    /**
     * removes order off of orders queue
     * @return order removed; null if queue is empty
     */
	public Order dequeue() {
         return orders.poll(); 
    }

    /**
     * take a look at front of orders queue
     * @return first order in queue, or null if empty
     */
	public Order peek() { 
        return orders.peek(); 
    }

    /**
     * cancels order by ID
     * @param id unique to order
     * @return true if cancellation was successful, false if not
     */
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

    /**
     * checks empty status of orders queue
     * @return true if queue is empty, false if not
     */
	public boolean isEmpty() { 
        return orders.isEmpty();
    }

    /**
     * checks size of orders queue
     * @return size of orders queue
     */
	public int size() { 
        return orders.size(); 
    }

    /**
     * total price param getter
     * @return total price of all orders
     */
    public double getTotalPrice(){
        double totalPrice = 0;
        for (Order order : orders) {
            totalPrice += order.getTotal();
        }
        return totalPrice;
    }

    /**
     * prints all orders
     */
    public void printOrders() {
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    /**
     * Orders param getter
     * @return queue of orders
     */
	public Queue<Order> getOrders() { 
        return orders; 
    }
}
