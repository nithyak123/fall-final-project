import java.util.Stack;

/**
 * Holds customer completed transactions in a stack (LIFO)
 * Most recent purchase is on top and is the one that can be returned
 */

public class TransactionHistory {
	private Stack<Transaction> stack;

    /**
     * Constructor for TransactionHistory class
     */
    public TransactionHistory() {
        stack = new Stack<>();
    }

    /**
     * adds transaction onto history stack
     * @param transaction completed transaction to add
     */
	public void push(Transaction transaction) {
        stack.push(transaction);
    }

    /**
     * removes transaction from stack
     * @return transaction removed, or null if stack is empty
     */
    public Transaction pop(){
        if (stack.isEmpty()){
            return null;
        }
        return stack.pop(); 
    }

    /**
     * peeks at top of stack
     * @return most recent transaction, or null if stack is empty
     */
	public Transaction peek(){ 
        if (stack.isEmpty()){
            return null;
        }
        return stack.peek(); 
    }

    /**
     * checks if stack is empty or not
     * @return true if stack is empty; false if not
     */
	public boolean isEmpty() { 
        return stack.isEmpty(); 
    }

    /**
     * checks size of stack
     * @return size of stack
     */
	public int size() { 
        return stack.size(); 
    }

    /**
     * clears the stack
     */
    public void clear() {
        stack.clear();
    }

    /**
     * marks the most recent transaction as returned
     * @return true if newly marked as returned, false if stack is empty or it was already returned
     */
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

    /**
     * Transaction param getter
     * @return stack of all transactions
     */
	public Stack<Transaction> getTransactions() { 
        return stack; 
    }

    /**
     * Prints all transactions, most recent first
     */
    public void printTransactions() {
        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println(stack.get(i));
    }
}
}
