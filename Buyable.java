/**
 * Represents something that can be bought in the store
 * Anything buyable requires a unit of price and cost calculating functions
 */
public interface Buyable{
	double buy(int quantity);
	double getPrice();
}
