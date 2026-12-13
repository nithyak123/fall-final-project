public class TransactionHistory {
	private Deque<Transaction> stack = new ArrayDeque<>();
	
	public TransactionHistory() {}
	
	public void push(Transaction transaction) {}
	public Transaction pop(){ return null; }
	public Transaction peek(){ return null; }
	public boolean isEmpty() { return false; }
	public boolean isFull() { return false; }
	public int size() { return 0; }
	public void clear() {}
	public boolean returnRecent(){ return false; }
	
	public Deque<Transaction> getTransactions() { return null; }
	public void printTransactions() {}
}
