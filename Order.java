public class Order{
	private Item item;
	private int quantity;
	private LocalDateTime timestamp;
	private int id;
	private static int nextId = 1; // keep incrementing with every new object creation

	public Order (Item item, int quantity) {}
public int getQuantity() { return 0; }
public Item getItem() { return null; }
public LocalDateTime getTimestamp() { return null; }
public int getId() { return 0; }
public String toString() { return null; }
}
