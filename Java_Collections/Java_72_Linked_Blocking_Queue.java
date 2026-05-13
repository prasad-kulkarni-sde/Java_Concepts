package Java_Collections;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
public class Java_72_Linked_Blocking_Queue {
    public static void main(String[] args) {
        // Create an unbounded queue (or use new LinkedBlockingQueue<>(3) for bounded)
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(100);

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    queue.put(i); // Blocks if full (not applicable for unbounded)
                    System.out.println("Produced: " + i);
                    Thread.sleep(100); // Simulate work
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    int value = queue.take(); // Blocks if empty
                    System.out.println("Consumed: " + value);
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

/*
      1. LinkedBlockingQueue is a thread-safe implementation of the BlockingQueue interface in the java.util.concurrent package.
         It is designed for concurrent producer-consumer scenarios, where producers add elements and consumers remove them, with
         blocking operations to handle full or empty states.

      2. Unlike ArrayBlockingQueue, which is bounded with a fixed capacity, LinkedBlockingQueue is optionally bounded, allowing
         for both bounded and unbounded configurations. It is backed by a linked list structure, making it suitable for scenarios
         where dynamic sizing or high concurrency is needed.


      - Important Properties of LinkedBlockingQueue

          - Thread-Safe: Fully synchronized for safe concurrent access by multiple threads without external synchronization.

          - Blocking Semantics: Supports blocking operations:
                  Producers block on put if the queue is full (for bounded queues).
                  Consumers block on take if the queue is empty.

          - Optionally Bounded: Can be created with a specified capacity (bounded) or without
                                (unbounded, grows up to Integer.MAX_VALUE). Unbounded queues never block producers due to capacity.

          - FIFO Order: Elements are processed in First-In-First-Out (FIFO) order.

          - Null Elements Not Allowed: Throws NullPointerException for null elements, as null is used as a sentinel value
                                       (e.g., poll returns null if empty).

          - High Concurrency: Uses separate locks for head (consumer) and tail (producer) operations, reducing contention compared
                              to ArrayBlockingQueue’s single lock.

          - Interruptible: Blocking methods like put and take can throw InterruptedException if interrupted.

          - Weakly Consistent Iterators: Iterators reflect the queue’s state at creation but may not see concurrent modifications;
                                         they do not throw ConcurrentModificationException.

          - Dynamic Growth: For unbounded queues, grows dynamically by adding nodes, limited only by memory.

          - Serializable: Supports serialization for persistence.

----------------------------------------------------------------------------------------------------------------------

      - Internal Implementation

            LinkedBlockingQueue is implemented as a singly-linked list with separate locks for the head and tail to improve
            concurrency. Key aspects include:

                Node Structure: Each element is stored in a Node<E> containing:

                The element (E item).
                A reference to the next node (Node<E> next).
                The list is singly-linked, with no prev references (unlike LinkedList’s doubly-linked structure).


            Head and Tail Pointers: Maintains head (points to a dummy node for simplicity) and last (points to the last node).
                                    The dummy node’s item is always null, simplifying edge cases.

            Separate Locks:

                       ReentrantLock takeLock: Guards consumer operations (take, poll).
                       ReentrantLock putLock: Guards producer operations (put, offer).
                       This dual-lock design allows producers and consumers to operate concurrently with minimal contention.


            Condition Objects:

            Condition notEmpty (tied to takeLock): Signals consumers when elements are added.
            Condition notFull (tied to putLock): Signals producers when space is available (for bounded queues).


           Count Tracking: An AtomicInteger count tracks the number of elements, shared between locks for atomic updates.

           Bounded Mode: For bounded queues, put checks count against capacity and blocks on notFull if full.

           Operations:

               Put: Acquires putLock, checks capacity (waits on notFull if full), adds a new node at last, increments count,
                    signals notEmpty, releases lock.

               Take: Acquires takeLock, checks if empty (waits on notEmpty if yes), removes the first real node (after dummy),
                     decrements count, signals notFull, releases lock.

           Memory Usage: Each node requires extra memory for the next reference, making it less memory-efficient than
                         ArrayBlockingQueue for small, fixed-size queues.

-------------------------------------------------------------------------------------------------------------

        - Uses of LinkedBlockingQueue

LinkedBlockingQueue is ideal for concurrent applications where:

Producer-Consumer Patterns: Producers generate data (e.g., tasks, messages), and consumers process them, with blocking to handle
                            flow control.

Dynamic or Unbounded Queues: When the queue size is unpredictable or unbounded queues are acceptable (e.g., in task pools).

High Concurrency: Scenarios with many producers and consumers, as separate locks reduce contention compared to ArrayBlockingQueue.

Thread Pools: Used in ExecutorService implementations (e.g., ThreadPoolExecutor) to manage task queues.

Message Passing: In messaging systems or event-driven architectures where messages are queued for processing.

Example Use Cases:

Task queue in a ThreadPoolExecutor for executing asynchronous jobs.
Buffering log messages in a logging system with multiple producers.
Streaming data processing where producers add data and consumers process it concurrently.
Work-stealing algorithms where threads dynamically dequeue tasks.

-------------------------------------------------------------------------------------------------------------------

Time Complexity

The time complexity of LinkedBlockingQueue operations is generally constant due to the linked list structure and direct head/tail
 access:

Put (put): O(1) – Adds a node at the tail (amortized; blocking time depends on contention or bounded capacity).
Take (take): O(1) – Removes a node from the head (amortized; blocking time depends on contention).
Offer (offer): O(1) – Non-blocking add to tail.
Poll (poll): O(1) – Non-blocking remove from head.
Peek (peek): O(1) – Accesses the head element.
Size (size): O(1) – Returns the AtomicInteger count.
Contains (contains): O(n) – Linear traversal to find an element (rarely used in queues).
Iteration: O(n) – Traverses all nodes (weakly consistent).
Clear (clear): O(1) – Resets head/tail and count (nodes are garbage-collected).
DrainTo (drainTo): O(n) – Transfers up to n elements to a collection.
Remove (remove(Object o)): O(n) – Linear search to remove a specific element.

Space Complexity: O(n) – Linear in the number of elements (each node has an element and a next reference). Unbounded queues
                         can grow until memory is exhausted.

Contention on locks may add overhead in high-concurrency scenarios, but the dual-lock design mitigates this compared to
ArrayBlockingQueue.

------------------------------------------------------------------------------------------------------------------------

Limitations

Memory Usage: Node-based structure uses more memory than ArrayBlockingQueue due to next references.
Unbounded Risk: Unbounded queues can grow indefinitely, risking OutOfMemoryError if producers outpace consumers.
No Priority: FIFO only; use PriorityBlockingQueue for priority-based ordering.
Interrupt Sensitivity: Blocking methods require careful handling of InterruptedException.
Contains Overhead: O(n) for searching, making it inefficient for frequent contains checks.



Conclusion--------------------------------

      LinkedBlockingQueue is a versatile, thread-safe blocking queue ideal for concurrent producer-consumer scenarios, especially
      where dynamic sizing or high concurrency is needed. Its linked list structure and dual-lock design provide O(1) operations
      and better scalability than ArrayBlockingQueue under contention, though it uses more memory. It’s best for unbounded or
      large bounded queues, but care must be taken with unbounded configurations to avoid memory issues. For fixed-size,
      memory-efficient queues, ArrayBlockingQueue may be preferred.*/ // Linked Blocking Queue

