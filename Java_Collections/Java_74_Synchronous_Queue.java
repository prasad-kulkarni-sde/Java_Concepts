package Java_Collections;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.BlockingQueue;

public class Java_74_Synchronous_Queue {
    public static void main(String[] args) {
        // Create a SynchronousQueue (fair mode enabled)
        BlockingQueue<String> queue = new SynchronousQueue<>(true);

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    String item = "Item-" + i;
                    queue.put(item); // Blocks until consumer takes
                    System.out.println("Produced: " + item);
                    Thread.sleep(100); // Simulate work
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    String item = queue.take(); // Blocks until producer puts
                    System.out.println("Consumed: " + item);
                    Thread.sleep(200); // Simulate processing
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

/**       1. SynchronousQueue is a thread-safe implementation of the BlockingQueue interface in the java.util.concurrent package.
             Unlike other BlockingQueue implementations that buffer elements (e.g., ArrayBlockingQueue, LinkedBlockingQueue),
             SynchronousQueue has no storage capacity.

          2. It acts as a rendezvous point where a producer thread directly hands off an element to a consumer thread, blocking
             until the handoff is complete. This makes it ideal for direct, synchronous exchanges between threads in concurrent
             applications.

          - Important Properties of SynchronousQueue

                1. Zero Capacity: SynchronousQueue does not store elements. Each put operation must wait for a corresponding take
                                  operation (or vice versa), ensuring immediate handoff.

                2. Thread-Safe: Fully synchronized for safe concurrent access by multiple threads.

                3. Blocking Semantics:

                                Producers block on put until a consumer is available to take the element.
                                Consumers block on take until a producer provides an element.

                4. No Buffering: Unlike other queues, it does not queue elements, making it memory-efficient but requiring paired
                                 producer-consumer operations.

                5. Null Elements Not Allowed: Throws NullPointerException for null elements, as null is used as a sentinel value
                                              (e.g., poll returns null if no element is available).

                6. Fairness: Supports optional fairness (FIFO ordering for waiting threads), enabled via constructor. Fair mode
                             reduces starvation but may lower throughput.

                7. Interruptible: Blocking methods like put and take throw InterruptedException if interrupted.

                8. Weakly Consistent Iterators: Since the queue holds no elements, iterators are effectively empty, but they are
                                                weakly consistent and do not throw ConcurrentModificationException.

                9. Serializable: Supports serialization, though typically not used due to lack of stored elements.

                10. High Concurrency: Optimized for direct thread-to-thread handoff, with minimal contention compared to buffered
                                      queues.

 ------------------------------------------------------------------------------------------------------------------------------

 Uses of SynchronousQueue

 SynchronousQueue is used in concurrent applications requiring direct thread-to-thread communication without buffering:

 Direct Handoff: When producers and consumers must synchronize (e.g., a producer generates data only when a consumer is ready).

 Thread Pool Task Handoff: Used in ExecutorService (e.g., ThreadPoolExecutor) to pass tasks directly to worker threads without
                           queuing, ensuring immediate execution.

 Real-Time Systems: For scenarios where data must be processed immediately without buffering (e.g., real-time messaging).

 Work-Stealing: In fork-join pools where threads steal tasks directly from others.

 Resource Sharing: Managing resources where availability requires immediate transfer (e.g., connection pooling with strict limits).

 Example Use Cases:

 A thread pool where tasks are handed off directly to workers, avoiding queue buildup.
 A messaging system where messages are delivered only when a receiver is available.
 A producer-consumer system requiring synchronized data exchange, like a handover in a relay race.

 -------------------------------------------------------------------------------------------------------------------------------
 Limitations

 No Buffering: Requires a consumer for every producer operation, which can lead to blocking if threads are not paired.
 Potential Deadlock: If producers and consumers are not balanced, threads may block indefinitely.
 Interrupt Sensitivity: Blocking methods require careful handling of InterruptedException.
 Limited Use Cases: Not suitable for scenarios needing buffering or delayed processing; better for immediate handoff.
 Fairness Trade-Off: Fair mode ensures FIFO but may reduce throughput compared to non-fair mode.


 Conclusion

 SynchronousQueue is a unique BlockingQueue implementation optimized for direct thread-to-thread handoff with no buffering.
 Its O(1) operations and lock-free matching make it efficient for synchronized exchanges, such as in thread pools or real-time
 systems. However, it’s unsuitable for buffering or unpaired producer-consumer scenarios. For scenarios requiring storage,
 ArrayBlockingQueue or LinkedBlockingQueue are better choices. Always handle interruptions for robust applications.
 */