import java.util.Stack;

/**
 * Holds customer completed transactions in a stack (LIFO)
 * Most recent purchase is on top and is the one that can be returned
 */

public class TransactionHistory {
	private Stack<Transaction> stack;
	
	public TransactionHistory() {
        stack = new Stack<>();
    }
	
	public void push(Transaction transaction) {
        stack.push(transaction);
    }
	public Transaction pop(){ 
        if (stack.isEmpty()){
            return null;
        }
        return stack.pop(); 
    }

	public Transaction peek(){ 
        if (stack.isEmpty()){
            return null;
        }
        return stack.peek(); 
    }
	public boolean isEmpty() { 
        return stack.isEmpty(); 
    }
	public int size() { 
        return stack.size(); 
    }
	public void clear() {
        stack.clear();
    }
	public boolean returnRecent(){ 
        if (stack.isEmpty()){
            return false;
        }
        Transaction recent = stack.peek();
        if (recent.isReturned()){
            return false;
        }
        recent.markReturned();
        return true;
    }
	
	public Stack<Transaction> getTransactions() { 
        return stack; 
    }
	public void printTransactions() {
        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println(stack.get(i));
    }
}
}
