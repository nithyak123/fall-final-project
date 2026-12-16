/**
 * A product sold in the store
 * Each product includes a name, price, and description
 */

public class Item implements Buyable{
	private final String name;
	private double price;
	private String description;

	/**
	 * Item constructor
	 * @param name title of item
	 * @param price price of item
	 * @param description short blurb on item
	 * @throws IllegalArgumentException blank names or negative prices
	 */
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

	/**
	 * name param getter
	 * @return name of item
	 */
	public String getName(){ return name; }

	/**
	 * price param getter
	 * @return price of item
	 */
	@Override
	public double getPrice() { return price; }

	/**
	 * price param setter
	 * @param price of item
	 * @throws IllegalArgumentException negative prices
	 */
	public void setPrice(double price) {
    	if (price < 0) {
        	throw new IllegalArgumentException("Price must not be negative");
    	}
    	this.price = price;
	}

	/**
	 * description param getter
	 * @return description of item
	 */
	public String getDescription() { return description; }

	/**
	 * description param setter
	 * @param description of item
	 */
	public void setDescription(String description) {
		this.description = description;
	}


	/**
	 * calculates price of buyer buying items
	 * @param quantity the number of this item you would like to purchase
	 * @throws IllegalArgumentException if quantity is less than 1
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

	/**
	 * formats item as a readable string
	 * @return item's name, price, and description
	 */
	@Override
	public String toString() {
    return name + " - $" + String.format("%.2f", price) + ": " + description;
}


}
