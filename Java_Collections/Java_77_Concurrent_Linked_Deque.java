package Java_Collections;

import java.util.concurrent.ConcurrentLinkedDeque;

public class  Java_77_Concurrent_Linked_Deque {
    public static void main(String[] args) {
        ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();

        // Producer thread (adds to both ends)
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                String item = "Head-" + i;
                deque.offerFirst(item);
                System.out.println("Produced at head: " + item);
                item = "Tail-" + i;
                deque.offerLast(item);
                System.out.println("Produced at tail: " + item);
                try {
                    Thread.sleep(100); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Consumer thread (removes from both ends)
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 6; i++) {
                String item = i % 2 == 0 ? deque.pollLast() : deque.pollFirst();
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

        System.out.println("Final deque: " + deque);
    }
}
/*
      1. ConcurrentLinkedDeque is a thread-safe, non-blocking implementation of the Deque interface in the java.util.concurrent
         package. Introduced in Java 7, it is a double-ended queue (deque) that supports adding and removing elements from both
         ends (head and tail) in a highly concurrent environment.

      2. It is designed for scenarios where multiple threads need to access a deque without blocking, using a lock-free algorithm
         to ensure scalability and performance. Unlike BlockingQueue implementations, it does not support blocking operations,
         making it suitable for applications prioritizing responsiveness over strict synchronization.

     - Important Properties of ConcurrentLinkedDeque


           1. Thread-Safe: Fully synchronized for concurrent access by multiple threads without external synchronization, using
                           lock-free techniques.

           2. Non-Blocking: Operations like offer, poll, add, and remove are non-blocking, returning immediately with a
                            success/failure indicator (true/false or null).

           3. Unbounded Deque: No fixed capacity; grows dynamically up to memory limits (Integer.MAX_VALUE elements theoretically).

           4. FIFO/LIFO Flexibility: As a Deque, supports both queue-like (FIFO: First-In-First-Out) and stack-like
                                     (LIFO: Last-In-First-Out) operations at either end.

           5. Null Elements Not Allowed: Throws NullPointerException for null elements, as null is used as a sentinel value
                                          (e.g., poll returns null if empty).

           6. Lock-Free Implementation: Uses Compare-and-Swap (CAS) operations for updates, avoiding traditional locks to reduce
                                        contention and improve scalability.

           7. Weakly Consistent Iterators: Iterators reflect the deque’s state at some point but do not throw
                                           ConcurrentModificationException during concurrent modifications.

           8. High Scalability: Performs well under high contention due to its lock-free design, making it ideal for
                                multi-threaded environments.

           9. Doubly-Linked Structure: Supports efficient operations at both ends, unlike ConcurrentLinkedQueue, which is
                                       singly-linked and queue-only.

           10. Serializable: Supports serialization for persistence.

------------------------------------------------------------------------------------------------------------------------------

Uses of ConcurrentLinkedDeque

ConcurrentLinkedDeque is ideal for high-concurrency, non-blocking scenarios requiring double-ended queue operations:

Concurrent Task Queues: Managing tasks in thread pools where tasks can be added or removed from either end
                        (e.g., work-stealing in fork-join pools).

Event Handling: Processing events in a concurrent system where events can be prioritized at the head or appended to the tail.
Undo/Redo Stacks: Implementing stack-like behavior (LIFO) for undo/redo operations in multi-threaded applications.
Sliding Windows: Managing a window of elements in algorithms where elements are added/removed from both ends
                  (e.g., sliding window maximum).

Message Passing: Exchanging messages between threads without blocking, with flexibility to process from either end.
Concurrent Data Structures: Building custom concurrent structures like deques for specific needs.

Example Use Cases:

A thread pool where tasks are added to the tail and high-priority tasks to the head.
A browser history system allowing concurrent forward/backward navigation.
A real-time system managing a deque of events with flexible insertion/removal.

------------------------------------------------------------------------------------------------------------------------------

Limitations

Non-Blocking: No support for blocking operations (put, take), unsuitable for strict producer-consumer synchronization.
              Use LinkedBlockingDeque for blocking needs.

Unbounded Nature: Can grow indefinitely, risking OutOfMemoryError if producers outpace consumers.

Slow Size/Contains: O(n) for size, contains, and remove, problematic for large deques and not atomic.

Memory Overhead: Doubly-linked nodes use more memory than array-based structures like ArrayDeque.

No Priority: FIFO/LIFO only; use PriorityBlockingQueue for priority-based ordering.


Conclusion

ConcurrentLinkedDeque is a high-performance, non-blocking, thread-safe deque optimized for concurrent environments,
using a lock-free, doubly-linked list for O(1) operations at both ends. It’s ideal for scenarios requiring flexible head/tail
 access without blocking, such as task queues or event handling. Its unbounded nature requires careful management to avoid memory
  issues, and it lacks blocking operations for strict synchronization. For blocking deques, use LinkedBlockingDeque.
  For non-concurrent needs, ArrayDeque is more efficient.*/