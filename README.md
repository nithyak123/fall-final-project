# Fall Final Project: E-Commerce Simulation

Nithya Karambakkam and Arie Liang, Period 3 Data Structures & Algorithms

## How to run
1. Install Java (JDK 8 or newer)
2. Download or clone this repo and open a terminal in the folder
3. Compile: `javac *.java`
4. Run the store: `java App`
5. Run the tests: `java ECommerceTest`

## Changes from the proposal
- `tick()` processes one pending order when the user browses, views an item, or opens history, instead of on every menu action. This gives the user a chance to cancel a pending order.
- There is one `TransactionHistory` stack instead of a separate recent transaction stack. Returned purchases stay in the history and are marked `[RETURNED]`.

## Test results
![All 60 tests passing](Pic1.png)
![All 60 tests passing](Pic2.png)
![All 60 tests passing](Pic3.png)
![All 60 tests passing](Pic4.png)

=== Item / Buyable ===
PASS  constructor stores name, price and description
PASS  Item can be used as a Buyable
PASS  buy(1) returns the unit price
PASS  buy(n) returns price times quantity
PASS  buy(0) throws IllegalArgumentException
PASS  buy(-1) throws IllegalArgumentException
PASS  setters update price and description
PASS  toString shows name, price and description
PASS  negative price throws IllegalArgumentException
PASS  blank name throws IllegalArgumentException
PASS  setPrice with negative price throws and keeps old price

=== Order ===
PASS  constructor stores item and quantity
PASS  getTotal returns unit price times quantity
PASS  IDs are unique and increase
PASS  quantity 0 throws IllegalArgumentException
PASS  negative quantity throws IllegalArgumentException
PASS  null item throws IllegalArgumentException
PASS  toString shows ID, quantity, item and total

=== OrderQueue (FIFO) ===
PASS  new queue is empty
PASS  dequeue returns orders first-in, first-out
PASS  size tracks enqueues and dequeues
PASS  peek returns the front without removing it
PASS  dequeue on empty queue returns null
PASS  peek on empty queue returns null
PASS  cancel removes a middle order and keeps the rest in order
PASS  cancel removes the front order
PASS  cancel with unknown ID returns false and changes nothing
PASS  cancel on empty queue returns false
PASS  cancelling the same order twice fails the second time
PASS  getTotalPrice sums all pending orders
PASS  getTotalPrice on empty queue is 0

=== Transaction ===
PASS  price equals the order total
PASS  price does not change if the item price changes later
PASS  new transaction is not returned
PASS  markReturned succeeds the first time
PASS  markReturned fails the second time
PASS  toString shows [RETURNED] only after a return

=== TransactionHistory (LIFO) ===
PASS  new history is empty
PASS  pop returns transactions last-in, first-out
PASS  peek returns the newest without removing it
PASS  pop on empty history returns null
PASS  peek on empty history returns null
PASS  clear empties the history
PASS  returnRecent marks only the newest transaction
PASS  returnRecent on empty history returns false
PASS  returnRecent twice fails the second time
PASS  a newer transaction can be returned after an older return

=== Customer ===
PASS  new customer starts with nothing
PASS  placeOrder queues the order without charging
PASS  placeOrder(null) returns false and queues nothing
PASS  executeOrder moves the order into history and charges
PASS  executeOrder processes orders first-in, first-out
PASS  executeOrder with no pending orders returns null
PASS  cashSpent adds up across orders
PASS  cancelled order is skipped when processing
PASS  cannot cancel an order that was already processed
PASS  returnLastItem refunds the most recent purchase
PASS  returnLastItem with no history returns false
PASS  returnLastItem twice does not refund twice
PASS  toString shows name and amount spent

60 passed, 0 failed

