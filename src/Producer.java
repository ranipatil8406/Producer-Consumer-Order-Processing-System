/**
 * Producer thread that generates 5 sample orders and places them
 * into the shared OrderQueue.
 */
public class Producer extends Thread {
    private static final int TOTAL_ORDERS = 5;
    private final OrderQueue orderQueue;

    /**
     * Constructs a Producer thread with a reference to the shared queue.
     *
     * @param orderQueue the shared bounded queue
     */
    public Producer(OrderQueue orderQueue) {
        super("Producer-Thread");
        this.orderQueue = orderQueue;
    }

    @Override
    public void run() {
        String[] sampleProducts = {
            "Laptop",
            "Wireless Mouse",
            "Mechanical Keyboard",
            "27-inch Monitor",
            "USB-C Docking Station"
        };

        System.out.println("[" + getName() + "] Started producing orders.");

        for (int i = 0; i < TOTAL_ORDERS; i++) {
            if (Thread.currentThread().isInterrupted()) {
                System.err.println("[" + getName() + "] Stopping early due to interruption.");
                return;
            }

            Order order = new Order(101 + i, sampleProducts[i]);
            System.out.println("[" + getName() + "] Created " + order);

            boolean added = orderQueue.addOrder(order);
            if (!added) {
                System.err.println("[" + getName() + "] Failed to add order due to interruption.");
                return;
            }

            try {
                // Short delay so Producer is faster than Consumer and fills the bounded queue
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("[" + getName() + "] Interrupted during sleep. Exiting.");
                return;
            }
        }

        System.out.println("[" + getName() + "] Finished producing all " + TOTAL_ORDERS + " orders.");
    }
}
