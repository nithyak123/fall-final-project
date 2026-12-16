import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * A requests to buy a quantity of an individual item
 * Each order gets a unique ID and a timestamp of creation
 */

public class Order{
	private Item item;
	private int quantity;
	private LocalDateTime timestamp;
	private int id;
	private static int nextId = 1; // keep incrementing with every new object creation

	/**
	 * constructor for Order class
	 * @param item involved in current order
	 * @param quantity of items in current order
	 * @throws IllegalArgumentException if item is null or quantity is less than 1
	 */
	public Order(Item item, int quantity) {
    if (item == null) {
        throw new IllegalArgumentException("Order needs an item");
    }
    if (quantity < 1) {
        throw new IllegalArgumentException("Quantity must be 1+");
    }
    this.item = item;
    this.quantity = quantity;
    this.timestamp = LocalDateTime.now();
    this.id = nextId++;
    }

	/**
	 * quantity param getter
	 * @return quantity of items
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * item param getter
	 * @return item involved in order
	 */
    public Item getItem() { return item; }

	/**
	 * timestamp param getter
	 * @return timestamp of creation
	 */
    public LocalDateTime getTimestamp() { return timestamp; }

	/**
	 * id param getter
	 * @return id of current order
	 */
    public int getId() { return id; }

	/**
	 * price param getter
	 * @return price of one unit of the item
	 */
	public double getPrice() { return item.getPrice(); }

	/**
	 * calculates buyer purchasing multiple items
	 * @return the total price of items considering if buyer bought multiple
	 */
	public double getTotal(){

		return item.buy(quantity);
	}

	/**
	 * formats order as a readable string
	 * @return order id, quantity, item name, total price, and time of creation
	 */
	@Override
    public String toString() { return "Order #" + id + ": " + quantity + "x " + item.getName() + " ($" + String.format("%.2f", getTotal())  + ") at " + timestamp.format(DateTimeFormatter.ofPattern("HH:mm")); }
}
