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
    public int getQuantity() {
		return quantity;
	}
    public Item getItem() { return item; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public int getId() { return id; }
	public double getPrice() { return item.getPrice(); }

	/**
	 * calculates buyer purchasing multiple items
	 * @return the total price of items considering if buyer brought multiple
	 */
	public double getTotal(){

		return item.buy(quantity);
	}

	@Override
    public String toString() { return "Order #" + id + ": " + quantity + "x " + item.getName() + " ($" + String.format("%.2f", getTotal())  + ") at " + timestamp.format(DateTimeFormatter.ofPattern("HH:mm")); }
}
