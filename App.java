import java.util.Scanner;

/**
 * Runs e-commerce simulation
 * Sets up shop, displays menu, takes in and reads user input, processes pending orders, handles user actions
 */

public class App {
	private Customer customer;
	private Item[] shop;
	private Scanner input;

	public App() {
		input = new Scanner(System.in);
		shop = new Item[]{
				new Item("Cheese", 80, "A deep blue substance filled from void"),
				new Item("Jelly Bean", 2, "Rounded object in colors of the rainbow"),
				new Item("Donut hole", 34, "Made from sunshine and rain from dusk time")
		};
		System.out.print("Enter your name:");
		customer = new Customer(input.nextLine().trim());
	}


	public static void main(String[] args) {
		new App().run();
	}

	public void run() {
		boolean running = true;
		while (running) {
			displayMenu();
			int choice = readInt("Select an option!... ");
			switch (choice) {
				case 1:
					tick();
					browse();
					break;
				case 2:
					tick();
					viewItem();
					break;
				case 3:
					buy();
					break;
				case 4:
					viewPending();
					break;
				case 5:
					cancel();
					break;
				case 6:
					tick();
					viewHistory();
					break;
				case 7:
					returnLast();
					break;
				case 8:
					running = false;
					break;
				default:
					System.out.println("Pick number 1-8");
			}
		}
		System.out.println("Store closing. Goodbye " + customer.getName()
        + "! Total spent: $" + String.format("%.2f", customer.cashSpent()));
	}

	private void displayMenu() {
		System.out.println("\n1. Browse \n2. View Item \n3. Buy \n4. Pending Orders");
		System.out.println("5. Cancel order \n6. History \n7. Return last \n8. Quit");
	}

	private int readInt(String p) {
		while (true) {
			System.out.print(p);
			try {
				return Integer.parseInt(input.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Needs to be a whole number");
			}
		}
	}


	private void tick() {
		Transaction done = customer.executeOrder();
		if (done != null) {
			System.out.println("Processed: " + done);
		}
	}


	private Item chooseItem(){
		browse();
		int num = readInt("Item number: ");
		while(num < 1 || num > shop.length) {
			System.out.println("Item does not exist");
			num = readInt("Item number: ");
		}
		return shop[num - 1];
	}

	private void buy(){
		Item item = chooseItem();
		int quantity = readInt("Quantity: ");
		while (quantity < 1){
			System.out.println("Quantity must be at least 1");
			quantity = readInt("Quantity: ");
		}

		Order order = new Order(item, quantity);
		customer.placeOrder(order);
		System.out.println("Placed " + order);

	}

	private void browse(){
		System.out.println();
		for (int i = 0; i<shop.length; i++){
			System.out.println((i+1) + ". " + shop[i].getName());
		}
	}

	private void viewItem(){
		System.out.println(chooseItem());
	}
	private void viewPending() {
		if (customer.getOrderQueue().isEmpty()){
			System.out.println("No pending orders.");
		}else{
			customer.getOrderQueue().printOrders();
		}
	}
	private void cancel() {
		int id = readInt("Order Id to cancel: ");
		if (customer.cancelOrder(id)){
			System.out.println("Order #" + id + " cancelled");
		}else {
			System.out.println("No pending order with that ID");
		}
	}
	private void viewHistory() {
		if (customer.getTransactionHistory().isEmpty()){
			System.out.println("No history available.");
		}else{
			customer.getTransactionHistory().printTransactions();
		}
	}
	private void returnLast() {
		if (customer.returnLastItem()){
			System.out.println("Last item returned!");

		}else {
			System.out.println("No recent item can be returned");
		}
	}

}
