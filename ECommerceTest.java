/**
 * Automated tests for the e-commerce simulation, written in plain Java so no
 * libraries (such as JUnit) are needed.
 * <p>
 * Covers every core class ({@link Item}, {@link Order}, {@link OrderQueue},
 * {@link Transaction}, {@link TransactionHistory}, {@link Customer}), with
 * extra focus on the two data structures: the FIFO order queue and the LIFO
 * transaction history stack. Run it with {@code java ECommerceTest}; it needs
 * no input and prints PASS or FAIL for every test, then a summary.
 * <p>
 * Order IDs come from a static counter shared by every test, so the tests
 * never assume a specific ID number; they read IDs with {@code getId()}.
 */
public class ECommerceTest {

    /** Tolerance used when comparing prices stored as doubles. */
    private static final double DELTA = 0.0001;

    /** Number of tests that passed. */
    private static int passed = 0;

    /** Number of tests that failed. */
    private static int failed = 0;

    /** First failed check in the current test, or null if none has failed. */
    private static String failure;

    // Fresh objects for every test, created in setUp().
    private static Item cheese;
    private static Item jellyBean;
    private static Item donutHole;
    private static OrderQueue queue;
    private static TransactionHistory history;
    private static Customer customer;

    /**
     * A single test that can be run by {@link #run(String, TestCase)}.
     */
    private interface TestCase {
        /** Runs the test's checks. */
        void execute();
    }

    /**
     * Runs every test and prints a summary.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("=== Item / Buyable ===");
        run("constructor stores name, price and description", ECommerceTest::itemConstructorStoresFields);
        run("Item can be used as a Buyable", ECommerceTest::itemIsBuyable);
        run("buy(1) returns the unit price", ECommerceTest::itemBuySingle);
        run("buy(n) returns price times quantity", ECommerceTest::itemBuyMultiple);
        run("buy(0) throws IllegalArgumentException", ECommerceTest::itemBuyZeroThrows);
        run("buy(-1) throws IllegalArgumentException", ECommerceTest::itemBuyNegativeThrows);
        run("setters update price and description", ECommerceTest::itemSettersWork);
        run("toString shows name, price and description", ECommerceTest::itemToString);
        run("negative price throws IllegalArgumentException", ECommerceTest::itemNegativePriceThrows);
        run("blank name throws IllegalArgumentException", ECommerceTest::itemBlankNameThrows);
        run("setPrice with negative price throws and keeps old price", ECommerceTest::itemSetNegativePriceThrows);

        System.out.println("\n=== Order ===");
        run("constructor stores item and quantity", ECommerceTest::orderConstructorStoresFields);
        run("getTotal returns unit price times quantity", ECommerceTest::orderTotal);
        run("IDs are unique and increase", ECommerceTest::orderIdsIncrease);
        run("quantity 0 throws IllegalArgumentException", ECommerceTest::orderZeroQuantityThrows);
        run("negative quantity throws IllegalArgumentException", ECommerceTest::orderNegativeQuantityThrows);
        run("null item throws IllegalArgumentException", ECommerceTest::orderNullItemThrows);
        run("toString shows ID, quantity, item and total", ECommerceTest::orderToString);

        System.out.println("\n=== OrderQueue (FIFO) ===");
        run("new queue is empty", ECommerceTest::queueStartsEmpty);
        run("dequeue returns orders first-in, first-out", ECommerceTest::queueFifoOrder);
        run("size tracks enqueues and dequeues", ECommerceTest::queueSizeTracksChanges);
        run("peek returns the front without removing it", ECommerceTest::queuePeekDoesNotRemove);
        run("dequeue on empty queue returns null", ECommerceTest::queueDequeueEmpty);
        run("peek on empty queue returns null", ECommerceTest::queuePeekEmpty);
        run("cancel removes a middle order and keeps the rest in order", ECommerceTest::queueCancelMiddle);
        run("cancel removes the front order", ECommerceTest::queueCancelFront);
        run("cancel with unknown ID returns false and changes nothing", ECommerceTest::queueCancelUnknown);
        run("cancel on empty queue returns false", ECommerceTest::queueCancelOnEmpty);
        run("cancelling the same order twice fails the second time", ECommerceTest::queueCancelTwice);
        run("getTotalPrice sums all pending orders", ECommerceTest::queueTotalPrice);
        run("getTotalPrice on empty queue is 0", ECommerceTest::queueTotalPriceEmpty);

        System.out.println("\n=== Transaction ===");
        run("price equals the order total", ECommerceTest::transactionPrice);
        run("price does not change if the item price changes later", ECommerceTest::transactionPriceIsSnapshot);
        run("new transaction is not returned", ECommerceTest::transactionStartsNotReturned);
        run("markReturned succeeds the first time", ECommerceTest::transactionMarkReturnedOnce);
        run("markReturned fails the second time", ECommerceTest::transactionMarkReturnedTwice);
        run("toString shows [RETURNED] only after a return", ECommerceTest::transactionToString);

        System.out.println("\n=== TransactionHistory (LIFO) ===");
        run("new history is empty", ECommerceTest::historyStartsEmpty);
        run("pop returns transactions last-in, first-out", ECommerceTest::historyLifoOrder);
        run("peek returns the newest without removing it", ECommerceTest::historyPeekDoesNotRemove);
        run("pop on empty history returns null", ECommerceTest::historyPopEmpty);
        run("peek on empty history returns null", ECommerceTest::historyPeekEmpty);
        run("clear empties the history", ECommerceTest::historyClear);
        run("returnRecent marks only the newest transaction", ECommerceTest::historyReturnRecentMarksTop);
        run("returnRecent on empty history returns false", ECommerceTest::historyReturnRecentEmpty);
        run("returnRecent twice fails the second time", ECommerceTest::historyReturnRecentTwice);
        run("a newer transaction can be returned after an older return", ECommerceTest::historyReturnAfterNewPush);

        System.out.println("\n=== Customer ===");
        run("new customer starts with nothing", ECommerceTest::customerStartsEmpty);
        run("placeOrder queues the order without charging", ECommerceTest::customerPlaceOrder);
        run("placeOrder(null) returns false and queues nothing", ECommerceTest::customerPlaceNullOrder);
        run("executeOrder moves the order into history and charges", ECommerceTest::customerExecute);
        run("executeOrder processes orders first-in, first-out", ECommerceTest::customerExecuteIsFifo);
        run("executeOrder with no pending orders returns null", ECommerceTest::customerExecuteEmpty);
        run("cashSpent adds up across orders", ECommerceTest::customerCashAccumulates);
        run("cancelled order is skipped when processing", ECommerceTest::customerCancelledSkipped);
        run("cannot cancel an order that was already processed", ECommerceTest::customerCancelAfterProcessing);
        run("returnLastItem refunds the most recent purchase", ECommerceTest::customerReturnRefunds);
        run("returnLastItem with no history returns false", ECommerceTest::customerReturnNoHistory);
        run("returnLastItem twice does not refund twice", ECommerceTest::customerReturnTwice);
        run("toString shows name and amount spent", ECommerceTest::customerToString);

        System.out.println("\n" + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    // ------------------------------------------------------------------
    // Test runner and check helpers
    // ------------------------------------------------------------------

    /**
     * Creates fresh objects so no test can affect another.
     */
    private static void setUp() {
        cheese = new Item("Cheese", 80, "A deep blue substance filled from void");
        jellyBean = new Item("Jelly Bean", 2, "Rounded object in colors of the rainbow");
        donutHole = new Item("Donut hole", 34, "Made from sunshine and rain from dusk time");
        queue = new OrderQueue();
        history = new TransactionHistory();
        customer = new Customer("Alex");
    }

    /**
     * Runs one test with fresh objects and prints whether it passed.
     * An unexpected exception counts as a failure.
     *
     * @param name a short description of what the test checks
     * @param test the test to run
     */
    private static void run(String name, TestCase test) {
        setUp();
        failure = null;
        try {
            test.execute();
        } catch (Exception e) {
            if (failure == null) {
                failure = "unexpected " + e;
            }
        }
        if (failure == null) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name + "  -> " + failure);
        }
    }

    /**
     * Records a failure if the condition is false.
     *
     * @param description what is being checked, shown if it fails
     * @param condition the result that should be true
     */
    private static void check(String description, boolean condition) {
        if (!condition && failure == null) {
            failure = description;
        }
    }

    /**
     * Records a failure if two numbers differ by more than {@link #DELTA}.
     *
     * @param description what is being checked, shown if it fails
     * @param expected the correct value
     * @param actual the value the code produced
     */
    private static void checkEquals(String description, double expected, double actual) {
        check(description + " (expected " + expected + ", got " + actual + ")",
                Math.abs(expected - actual) <= DELTA);
    }

    /**
     * Records a failure if two references are not the same object.
     *
     * @param description what is being checked, shown if it fails
     * @param expected the object that should be returned
     * @param actual the object the code returned
     */
    private static void checkSame(String description, Object expected, Object actual) {
        check(description + " (expected " + expected + ", got " + actual + ")", expected == actual);
    }

    // ------------------------------------------------------------------
    // Item and the Buyable interface
    // ------------------------------------------------------------------

    /** Getters return the values passed to the constructor. */
    private static void itemConstructorStoresFields() {
        check("name", cheese.getName().equals("Cheese"));
        checkEquals("price", 80, cheese.getPrice());
        check("description", cheese.getDescription().equals("A deep blue substance filled from void"));
    }

    /** An Item can be used through the Buyable interface. */
    private static void itemIsBuyable() {
        Buyable buyable = jellyBean;
        checkEquals("getPrice through interface", 2, buyable.getPrice());
        checkEquals("buy through interface", 10, buyable.buy(5));
    }

    /** Buying one item costs the unit price. */
    private static void itemBuySingle() {
        checkEquals("buy(1)", 80, cheese.buy(1));
    }

    /** Buying several items multiplies the unit price. */
    private static void itemBuyMultiple() {
        checkEquals("buy(3)", 102, donutHole.buy(3));
    }

    /** Edge case: buying zero items is rejected. */
    private static void itemBuyZeroThrows() {
        try {
            cheese.buy(0);
            check("buy(0) should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    /** Edge case: buying a negative quantity is rejected. */
    private static void itemBuyNegativeThrows() {
        try {
            cheese.buy(-1);
            check("buy(-1) should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    /** Setters change the price and description. */
    private static void itemSettersWork() {
        cheese.setPrice(90);
        cheese.setDescription("Now aged");
        checkEquals("new price", 90, cheese.getPrice());
        check("new description", cheese.getDescription().equals("Now aged"));
        checkEquals("buy uses new price", 180, cheese.buy(2));
    }

    /** The item profile text includes its key information. */
    private static void itemToString() {
        String text = cheese.toString();
        check("contains name", text.contains("Cheese"));
        check("contains price", text.contains("80.00"));
        check("contains description", text.contains("deep blue"));
    }

    /** Edge case: an item cannot have a negative price. */
    private static void itemNegativePriceThrows() {
        try {
            new Item("Bad", -5, "Negative price");
            check("negative price should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    /** Edge case: an item must have a name that isn't blank. */
    private static void itemBlankNameThrows() {
        try {
            new Item("   ", 5, "No name");
            check("blank name should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    /** Edge case: setPrice rejects a negative price and leaves the old price in place. */
    private static void itemSetNegativePriceThrows() {
        try {
            cheese.setPrice(-1);
            check("setPrice(-1) should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
        checkEquals("price unchanged", 80, cheese.getPrice());
    }

    // ------------------------------------------------------------------
    // Order
    // ------------------------------------------------------------------

    /** Getters return the item and quantity given to the constructor. */
    private static void orderConstructorStoresFields() {
        Order order = new Order(cheese, 2);
        checkSame("item", cheese, order.getItem());
        check("quantity", order.getQuantity() == 2);
        check("timestamp set", order.getTimestamp() != null);
    }

    /** The total is the unit price times the quantity. */
    private static void orderTotal() {
        Order order = new Order(donutHole, 4);
        checkEquals("unit price", 34, order.getPrice());
        checkEquals("total", 136, order.getTotal());
    }

    /** Every new order gets a different, increasing ID. */
    private static void orderIdsIncrease() {
        Order first = new Order(cheese, 1);
        Order second = new Order(cheese, 1);
        Order third = new Order(jellyBean, 1);
        check("second ID > first ID", second.getId() > first.getId());
        check("third ID > second ID", third.getId() > second.getId());
    }

    /** Edge case: an order for zero items cannot be created. */
    private static void orderZeroQuantityThrows() {
        try {
            new Order(cheese, 0);
            check("quantity 0 should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    /** Edge case: an order for a negative quantity cannot be created. */
    private static void orderNegativeQuantityThrows() {
        try {
            new Order(cheese, -5);
            check("quantity -5 should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    /** Edge case: an order must have an item. */
    private static void orderNullItemThrows() {
        try {
            new Order(null, 1);
            check("null item should throw", false);
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    /** The order text includes its ID, quantity, item and total. */
    private static void orderToString() {
        Order order = new Order(jellyBean, 3);
        String text = order.toString();
        check("contains ID", text.contains("#" + order.getId()));
        check("contains quantity and item", text.contains("3x Jelly Bean"));
        check("contains total", text.contains("6.00"));
    }

    // ------------------------------------------------------------------
    // OrderQueue (data structure 1: FIFO queue)
    // ------------------------------------------------------------------

    /** A new queue starts empty. */
    private static void queueStartsEmpty() {
        check("isEmpty", queue.isEmpty());
        check("size is 0", queue.size() == 0);
    }

    /** Orders come out in the same order they went in. */
    private static void queueFifoOrder() {
        Order a = new Order(cheese, 1);
        Order b = new Order(jellyBean, 2);
        Order c = new Order(donutHole, 3);
        queue.enqueue(a);
        queue.enqueue(b);
        queue.enqueue(c);
        checkSame("1st out", a, queue.dequeue());
        checkSame("2nd out", b, queue.dequeue());
        checkSame("3rd out", c, queue.dequeue());
        check("empty afterwards", queue.isEmpty());
    }

    /** Size goes up on enqueue and down on dequeue. */
    private static void queueSizeTracksChanges() {
        queue.enqueue(new Order(cheese, 1));
        queue.enqueue(new Order(jellyBean, 1));
        check("size is 2", queue.size() == 2);
        check("not empty", !queue.isEmpty());
        queue.dequeue();
        check("size is 1", queue.size() == 1);
    }

    /** Peek shows the front order without removing it. */
    private static void queuePeekDoesNotRemove() {
        Order a = new Order(cheese, 1);
        queue.enqueue(a);
        queue.enqueue(new Order(jellyBean, 1));
        checkSame("first peek", a, queue.peek());
        checkSame("second peek", a, queue.peek());
        check("size unchanged", queue.size() == 2);
    }

    /** Edge case: dequeuing an empty queue returns null instead of throwing. */
    private static void queueDequeueEmpty() {
        check("dequeue returns null", queue.dequeue() == null);
    }

    /** Edge case: peeking an empty queue returns null instead of throwing. */
    private static void queuePeekEmpty() {
        check("peek returns null", queue.peek() == null);
    }

    /** Cancelling an order in the middle removes only that order. */
    private static void queueCancelMiddle() {
        Order a = new Order(cheese, 1);
        Order b = new Order(jellyBean, 1);
        Order c = new Order(donutHole, 1);
        queue.enqueue(a);
        queue.enqueue(b);
        queue.enqueue(c);
        check("cancel returns true", queue.cancel(b.getId()));
        check("size is 2", queue.size() == 2);
        checkSame("1st out", a, queue.dequeue());
        checkSame("2nd out", c, queue.dequeue());
    }

    /** Cancelling the front order makes the next one the new front. */
    private static void queueCancelFront() {
        Order a = new Order(cheese, 1);
        Order b = new Order(jellyBean, 1);
        queue.enqueue(a);
        queue.enqueue(b);
        check("cancel returns true", queue.cancel(a.getId()));
        checkSame("new front", b, queue.peek());
    }

    /** Edge case: cancelling an ID that isn't queued changes nothing. */
    private static void queueCancelUnknown() {
        Order a = new Order(cheese, 1);
        queue.enqueue(a);
        queue.enqueue(new Order(jellyBean, 1));
        check("cancel returns false", !queue.cancel(-1));
        check("size still 2", queue.size() == 2);
        checkSame("front unchanged", a, queue.peek());
    }

    /** Edge case: cancelling on an empty queue returns false. */
    private static void queueCancelOnEmpty() {
        check("cancel returns false", !queue.cancel(1));
        check("still empty", queue.isEmpty());
    }

    /** Edge case: an order cannot be cancelled twice. */
    private static void queueCancelTwice() {
        Order a = new Order(cheese, 1);
        queue.enqueue(a);
        check("first cancel works", queue.cancel(a.getId()));
        check("second cancel fails", !queue.cancel(a.getId()));
    }

    /** The total price adds up every pending order. */
    private static void queueTotalPrice() {
        queue.enqueue(new Order(cheese, 1));    // 80
        queue.enqueue(new Order(jellyBean, 2)); // 4
        queue.enqueue(new Order(donutHole, 3)); // 102
        checkEquals("total", 186, queue.getTotalPrice());
    }

    /** Edge case: an empty queue has a total of zero. */
    private static void queueTotalPriceEmpty() {
        checkEquals("total", 0, queue.getTotalPrice());
    }

    // ------------------------------------------------------------------
    // Transaction
    // ------------------------------------------------------------------

    /** A transaction records the order's total price. */
    private static void transactionPrice() {
        Order order = new Order(donutHole, 2);
        Transaction t = new Transaction(order);
        checkSame("order", order, t.getOrder());
        checkEquals("price", 68, t.getPrice());
        check("timestamp set", t.getTimestamp() != null);
    }

    /** The price is locked in when the transaction happens. */
    private static void transactionPriceIsSnapshot() {
        Transaction t = new Transaction(new Order(cheese, 1));
        cheese.setPrice(1000);
        checkEquals("price unchanged", 80, t.getPrice());
    }

    /** A new transaction is not returned. */
    private static void transactionStartsNotReturned() {
        check("not returned", !new Transaction(new Order(cheese, 1)).isReturned());
    }

    /** Marking a transaction returned works once. */
    private static void transactionMarkReturnedOnce() {
        Transaction t = new Transaction(new Order(cheese, 1));
        check("markReturned returns true", t.markReturned());
        check("isReturned", t.isReturned());
    }

    /** Edge case: a transaction cannot be returned twice. */
    private static void transactionMarkReturnedTwice() {
        Transaction t = new Transaction(new Order(cheese, 1));
        t.markReturned();
        check("second markReturned returns false", !t.markReturned());
        check("still returned", t.isReturned());
    }

    /** The text shows [RETURNED] only after a return. */
    private static void transactionToString() {
        Transaction t = new Transaction(new Order(cheese, 1));
        check("no tag before return", !t.toString().contains("[RETURNED]"));
        t.markReturned();
        check("tag after return", t.toString().contains("[RETURNED]"));
    }

    // ------------------------------------------------------------------
    // TransactionHistory (data structure 2: LIFO stack)
    // ------------------------------------------------------------------

    /** A new history starts empty. */
    private static void historyStartsEmpty() {
        check("isEmpty", history.isEmpty());
        check("size is 0", history.size() == 0);
    }

    /** Transactions come out newest first. */
    private static void historyLifoOrder() {
        Transaction t1 = new Transaction(new Order(cheese, 1));
        Transaction t2 = new Transaction(new Order(jellyBean, 1));
        Transaction t3 = new Transaction(new Order(donutHole, 1));
        history.push(t1);
        history.push(t2);
        history.push(t3);
        checkSame("1st out", t3, history.pop());
        checkSame("2nd out", t2, history.pop());
        checkSame("3rd out", t1, history.pop());
        check("empty afterwards", history.isEmpty());
    }

    /** Peek shows the newest transaction without removing it. */
    private static void historyPeekDoesNotRemove() {
        Transaction t2 = new Transaction(new Order(jellyBean, 1));
        history.push(new Transaction(new Order(cheese, 1)));
        history.push(t2);
        checkSame("peek", t2, history.peek());
        check("size unchanged", history.size() == 2);
    }

    /** Edge case: popping an empty history returns null. */
    private static void historyPopEmpty() {
        check("pop returns null", history.pop() == null);
    }

    /** Edge case: peeking an empty history returns null. */
    private static void historyPeekEmpty() {
        check("peek returns null", history.peek() == null);
    }

    /** Clear removes every transaction. */
    private static void historyClear() {
        history.push(new Transaction(new Order(cheese, 1)));
        history.push(new Transaction(new Order(jellyBean, 1)));
        history.clear();
        check("isEmpty", history.isEmpty());
        check("peek returns null", history.peek() == null);
    }

    /** Returning marks only the newest transaction and keeps it in the history. */
    private static void historyReturnRecentMarksTop() {
        Transaction t1 = new Transaction(new Order(cheese, 1));
        Transaction t2 = new Transaction(new Order(jellyBean, 1));
        history.push(t1);
        history.push(t2);
        check("returnRecent returns true", history.returnRecent());
        check("newest is returned", t2.isReturned());
        check("older is not returned", !t1.isReturned());
        check("size unchanged", history.size() == 2);
    }

    /** Edge case: returning from an empty history fails. */
    private static void historyReturnRecentEmpty() {
        check("returnRecent returns false", !history.returnRecent());
    }

    /** Edge case: the newest transaction cannot be returned twice. */
    private static void historyReturnRecentTwice() {
        history.push(new Transaction(new Order(cheese, 1)));
        check("first return works", history.returnRecent());
        check("second return fails", !history.returnRecent());
    }

    /** After a new purchase, the new newest transaction can be returned. */
    private static void historyReturnAfterNewPush() {
        Transaction t2 = new Transaction(new Order(jellyBean, 1));
        history.push(new Transaction(new Order(cheese, 1)));
        history.returnRecent();
        history.push(t2);
        check("returnRecent returns true", history.returnRecent());
        check("new transaction is returned", t2.isReturned());
    }

    // ------------------------------------------------------------------
    // Customer (ties both data structures together)
    // ------------------------------------------------------------------

    /** A new customer has a name, no orders, no history and nothing spent. */
    private static void customerStartsEmpty() {
        check("name", customer.getName().equals("Alex"));
        check("no pending orders", customer.getOrderQueue().isEmpty());
        check("no history", customer.getTransactionHistory().isEmpty());
        checkEquals("cash spent", 0, customer.cashSpent());
    }

    /** Placing an order adds it to the pending queue without charging. */
    private static void customerPlaceOrder() {
        check("placeOrder returns true", customer.placeOrder(new Order(cheese, 1)));
        check("one pending order", customer.getOrderQueue().size() == 1);
        checkEquals("nothing charged yet", 0, customer.cashSpent());
    }

    /** Edge case: a null order is rejected without changing the queue. */
    private static void customerPlaceNullOrder() {
        check("placeOrder(null) returns false", !customer.placeOrder(null));
        check("queue still empty", customer.getOrderQueue().isEmpty());
    }

    /** Executing an order moves it from the queue to the history and charges for it. */
    private static void customerExecute() {
        Order order = new Order(donutHole, 2);
        customer.placeOrder(order);
        Transaction t = customer.executeOrder();
        check("transaction returned", t != null);
        checkSame("transaction has the order", order, t.getOrder());
        check("queue now empty", customer.getOrderQueue().isEmpty());
        checkSame("transaction on top of history", t, customer.getTransactionHistory().peek());
        checkEquals("cash spent", 68, customer.cashSpent());
    }

    /** Orders are processed in the order they were placed. */
    private static void customerExecuteIsFifo() {
        Order first = new Order(cheese, 1);
        Order second = new Order(jellyBean, 1);
        customer.placeOrder(first);
        customer.placeOrder(second);
        checkSame("first processed first", first, customer.executeOrder().getOrder());
        checkSame("second processed second", second, customer.executeOrder().getOrder());
    }

    /** Edge case: executing with nothing pending returns null and charges nothing. */
    private static void customerExecuteEmpty() {
        check("executeOrder returns null", customer.executeOrder() == null);
        checkEquals("cash spent", 0, customer.cashSpent());
    }

    /** Spending adds up across several processed orders. */
    private static void customerCashAccumulates() {
        customer.placeOrder(new Order(cheese, 1));    // 80
        customer.placeOrder(new Order(jellyBean, 5)); // 10
        customer.executeOrder();
        customer.executeOrder();
        checkEquals("cash spent", 90, customer.cashSpent());
        check("two transactions", customer.getTransactionHistory().size() == 2);
    }

    /** A cancelled order is never processed or charged. */
    private static void customerCancelledSkipped() {
        Order drop = new Order(donutHole, 1);
        Order keep = new Order(cheese, 1);
        customer.placeOrder(drop);
        customer.placeOrder(keep);
        check("cancel works", customer.cancelOrder(drop.getId()));
        checkSame("kept order processed", keep, customer.executeOrder().getOrder());
        check("nothing left", customer.executeOrder() == null);
        checkEquals("only kept order charged", 80, customer.cashSpent());
    }

    /** Edge case: cancelling an order that was already processed fails. */
    private static void customerCancelAfterProcessing() {
        Order order = new Order(cheese, 1);
        customer.placeOrder(order);
        customer.executeOrder();
        check("cancel fails", !customer.cancelOrder(order.getId()));
    }

    /** Returning the last item refunds its price. */
    private static void customerReturnRefunds() {
        customer.placeOrder(new Order(cheese, 1));    // 80
        customer.placeOrder(new Order(jellyBean, 3)); // 6
        customer.executeOrder();
        customer.executeOrder();
        check("return works", customer.returnLastItem());
        checkEquals("refunded", 80, customer.cashSpent());
        check("newest marked returned", customer.getTransactionHistory().peek().isReturned());
    }

    /** Edge case: returning with no purchases fails and refunds nothing. */
    private static void customerReturnNoHistory() {
        check("return fails", !customer.returnLastItem());
        checkEquals("cash spent", 0, customer.cashSpent());
    }

    /** Edge case: the same purchase cannot be refunded twice. */
    private static void customerReturnTwice() {
        customer.placeOrder(new Order(cheese, 1));
        customer.executeOrder();
        check("first return works", customer.returnLastItem());
        check("second return fails", !customer.returnLastItem());
        checkEquals("refunded only once", 0, customer.cashSpent());
    }

    /** The customer text shows the name and amount spent. */
    private static void customerToString() {
        customer.placeOrder(new Order(donutHole, 1));
        customer.executeOrder();
        check("toString", customer.toString().equals("Alex - $34.00"));
    }
}