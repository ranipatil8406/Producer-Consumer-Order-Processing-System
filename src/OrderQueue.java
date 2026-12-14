import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * Shared thread-safe bounded queue for storing orders between Producer and Consumer.
 * Uses BlockingQueue backed by ArrayBlockingQueue with a fixed capacity of 3.
 */
public class OrderQueue {
    private static final int CAPACITY = 3;
    private final BlockingQueue<Order> queue;

    /**
     * Initializes the shared bounded queue with a fixed capacity of 3.
     */
    public OrderQueue() {
        this.queue = new ArrayBlockingQueue<>(CAPACITY);
    }

    /**
     * Adds an order to the queue, blocking automatically if the queue is full.
     *
     * @param order the order to add
     * @return true if the order was added, false if the thread was interrupted
     */
    public boolean addOrder(Order order) {
        try {
            if (queue.remainingCapacity() == 0) {
                System.out.println("[Queue] Queue is FULL (capacity " + CAPACITY + "). Producer is waiting to add " + order);
            }
            // put() blocks safely until space becomes available in the bounded queue
            queue.put(order);
            System.out.println("[Queue] Added " + order + " | Current queue size: " + queue.size() + "/" + CAPACITY);
            return true;
        } catch (InterruptedException e) {
            // Restore the interrupted status so callers can detect interruption
            Thread.currentThread().interrupt();
            System.err.println("[Queue] Interrupted while adding " + order);
            return false;
        }
    }

    /**
     * Retrieves and removes the next order from the queue, blocking automatically if empty.
     *
     * @return the next Order, or null if the thread was interrupted while waiting
     */
    public Order takeOrder() {
        try {
            if (queue.isEmpty()) {
                System.out.println("[Queue] Queue is EMPTY. Consumer is waiting for an order...");
            }
            // take() blocks safely until an order becomes available in the queue
            Order order = queue.take();
            System.out.println("[Queue] Removed " + order + " | Current queue size: " + queue.size() + "/" + CAPACITY);
            return order;
        } catch (InterruptedException e) {
            // Restore the interrupted status so callers can detect interruption
            Thread.currentThread().interrupt();
            System.err.println("[Queue] Interrupted while waiting to take an order.");
            return null;
        }
    }
}
