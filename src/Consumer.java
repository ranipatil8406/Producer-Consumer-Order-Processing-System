/**
 * Consumer thread that retrieves 5 orders from the shared OrderQueue
 * and simulates processing each order.
 */
public class Consumer extends Thread {
    private static final int TOTAL_ORDERS = 5;
    private final OrderQueue orderQueue;

    /**
     * Constructs a Consumer thread with a reference to the shared queue.
     *
     * @param orderQueue the shared bounded queue
     */
    public Consumer(OrderQueue orderQueue) {
        super("Consumer-Thread");
        this.orderQueue = orderQueue;
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Started processing orders.");

        for (int i = 0; i < TOTAL_ORDERS; i++) {
            if (Thread.currentThread().isInterrupted()) {
                System.err.println("[" + getName() + "] Stopping early due to interruption.");
                return;
            }

            Order order = orderQueue.takeOrder();
            if (order == null) {
                System.err.println("[" + getName() + "] Failed to retrieve order due to interruption.");
                return;
            }

            System.out.println("[" + getName() + "] Processing " + order + "...");

            try {
                // Simulate order processing time (slower than producer to test queue capacity)
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("[" + getName() + "] Interrupted while processing " + order + ". Exiting.");
                return;
            }

            System.out.println("[" + getName() + "] Completed " + order);
        }

        System.out.println("[" + getName() + "] Finished processing all " + TOTAL_ORDERS + " orders.");
    }
}
