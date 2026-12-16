/**
 * A product sold in the store
 * Each product includes a name, price, and description
 */

public class Item implements Buyable{
	private final String name;
	private double price;
	private String description; 

	public Item(String name, double price, String description) {
    	if (name == null || name.trim().isEmpty()) {
        	throw new IllegalArgumentException("Please input a valid name");
    	}
    	if (price < 0) {
        	throw new IllegalArgumentException("Price must not be negative");
    	}
    	this.name = name;
    	this.price = price;
    	this.description = description;
	}

	public String getName(){ return name; }

	@Override
	public double getPrice() { return price; }
	public void setPrice(double price) {
    	if (price < 0) {
        	throw new IllegalArgumentException("Price must not be negative");
    	}
    	this.price = price;
	}
	public String getDescription() { return description; }
	public void setDescription(String description) {
		this.description = description;
	}


	/**
	 * calculates price of buyer buying items
	 * @param quantity the number of this item you would like to purchase
	 * @throws IllegalArgumentException if quantity < 1
	 * @return total price of items considering if user buying more than 1
	 *
	 */
	@Override
	public double buy(int quantity) {
		if (quantity < 1){
			//user can't buy zero or negative item
			throw new IllegalArgumentException("You must purchase 1+ items.");
		}
		return quantity * price;
	}

	@Override
	public String toString() {
    return name + " - $" + String.format("%.2f", price) + ": " + description;
}


}
