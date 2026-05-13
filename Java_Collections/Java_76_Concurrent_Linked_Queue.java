package Java_Collections;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Java_76_Concurrent_Linked_Queue {
    public static void main(String[] args) {
        ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();

        // Producer thread
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                String item = "Item-" + i;
                queue.offer(item);
                System.out.println("Produced: " + item);
                try {
                    Thread.sleep(100); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                String item = queue.poll();
                if (item != null) {
                    System.out.println("Consumed: " + item);
                }
                try {
                    Thread.sleep(200); // Simulate processing
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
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

        System.out.println("Final queue: " + queue);
    }
}
/**

       1. ConcurrentLinkedQueue is a thread-safe, non-blocking implementation of the Queue interface in the java.util.concurrent
          package. It is designed for high-concurrency scenarios, providing a scalable, unbounded queue that allows multiple
          threads to add and remove elements without explicit synchronization.

       2. Unlike BlockingQueue implementations (e.g., ArrayBlockingQueue, LinkedBlockingQueue), it does not support blocking
          operations, making it suitable for applications where threads should not wait for queue operations to complete.

   - Important Properties of ConcurrentLinkedQueue

 Thread-Safe: Fully thread-safe, allowing concurrent additions and removals without external synchronization.

 Non-Blocking: Operations like offer and poll are non-blocking, returning immediately with a result (true/false for offer,
               element/null for poll).

 Unbounded Queue: No fixed capacity; grows dynamically as needed, limited only by memory (up to Integer.MAX_VALUE elements).

 FIFO Order: Maintains First-In-First-Out (FIFO) order for elements.

 Null Elements Not Allowed: Throws NullPointerException for null elements, as null is used as a sentinel value
                             (e.g., poll returns null if empty).

 Lock-Free: Uses lock-free algorithms based on Compare-and-Swap (CAS) operations for high concurrency, avoiding the contention of
             traditional locks.

 Weakly Consistent Iterators: Iterators are weakly consistent, reflecting the queue’s state at some point and not throwing
                              ConcurrentModificationException even if the queue is modified during iteration.

 High Scalability: Performs well under high contention due to its non-blocking, CAS-based design, making it ideal for
                   multi-threaded environments.

 Serializable: Supports serialization for persistence.

 No Blocking Guarantees: Unlike BlockingQueue implementations, it does not block producers (when full) or consumers (when empty),
                         requiring alternative handling for such cases.

 -----------------------------------------------------------------------------------------------------------------------

 Uses of ConcurrentLinkedQueue

 ConcurrentLinkedQueue is ideal for high-concurrency scenarios where non-blocking, thread-safe queue operations are needed:

 Concurrent Task Queues: Managing tasks in multi-threaded applications where threads add or remove tasks without
                         waiting (e.g., in event-driven systems).

 Message Passing: Passing messages between threads in systems where buffering is acceptable but blocking is not.

 Work Distribution: Distributing work items in parallel processing systems (e.g., fork-join pools).

 Event Loops: Handling events in concurrent frameworks where immediate processing is preferred.

 Pipeline Processing: Passing data through stages in a non-blocking pipeline.

 Example Use Cases:

 A logging system where multiple threads enqueue log messages without blocking.
 A concurrent event handler processing UI or network events.
 A work-stealing queue where threads add and steal tasks dynamically.

 Limitations

 Non-Blocking: No support for blocking operations (put, take), making it unsuitable for strict producer-consumer synchronization. Use LinkedBlockingQueue for blocking needs.
 Unbounded Nature: Can grow indefinitely, risking OutOfMemoryError if producers outpace consumers.
 Slow Size/Contains: O(n) for size and contains, which can be problematic in large queues and are not atomic.
 Memory Overhead: Node-based structure uses more memory than array-based queues like ArrayDeque.
 No Priority: FIFO only; use PriorityBlockingQueue for priority-based ordering.

 Conclusion

 ConcurrentLinkedQueue is a high-performance, non-blocking queue optimized for concurrent environments, using a lock-free,
 singly-linked list for O(1) operations. It’s ideal for high-throughput, non-blocking producer-consumer scenarios, such as event
 queues or task distribution, but lacks blocking capabilities for strict synchronization. For blocking needs, use
 LinkedBlockingQueue or ArrayBlockingQueue. Its unbounded nature requires careful management to avoid memory issues.*/