/**
 * Entry point for the Producer-Consumer Order Processing System.
 * Creates the shared bounded queue, starts the Producer and Consumer threads,
 * and waits for both threads to finish before exiting.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Producer-Consumer Order Processing System ===");

        // Create the shared bounded queue with capacity 3
        OrderQueue sharedQueue = new OrderQueue();

        // Create Producer and Consumer threads sharing the same queue
        Producer producer = new Producer(sharedQueue);
        Consumer consumer = new Consumer(sharedQueue);

        // Start concurrent execution
        producer.start();
        consumer.start();

        // Wait for both threads to complete before printing the final message
        try {
            producer.join();
            consumer.join();
            System.out.println("=== All orders have been produced and processed. System shutting down. ===");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread was interrupted while waiting for worker threads.");
        }
    }
}
