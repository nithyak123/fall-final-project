/**
 * Represents something that can be bought in the store
 * Anything buyable requires a unit of price and cost calculating functions
 */
public interface Buyable{
	/**
	 * calculates total cost of buying a given quantity
	 * @param quantity num of units to buy
	 * @return total price for that quantity
	 * @throws IllegalArgumentException if quantity is less than 1
	 */
	double buy(int quantity);

	/**
	 * unit price getter
	 * @return price of a single unit
	 */
	double getPrice();
}
