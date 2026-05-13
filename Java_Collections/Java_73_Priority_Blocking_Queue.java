package Java_Collections;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Java_73_Priority_Blocking_Queue {
    static class Task implements Comparable<Task> {
        int priority;
        String name;

        Task(int priority, String name) {
            this.priority = priority;
            this.name = name;
        }

        @Override
        public int compareTo(Task other) {
            return Integer.compare(this.priority, other.priority); // Min-heap (lower priority first)
        }

        @Override
        public String toString() {
            return name + "(priority=" + priority + ")";
        }
    }

    public static void main(String[] args) {
        // Create a PriorityBlockingQueue
        BlockingQueue<Task> queue = new PriorityBlockingQueue<>();

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                queue.put(new Task(3, "Low"));
                System.out.println("Produced: Low");
                queue.put(new Task(1, "High"));
                System.out.println("Produced: High");
                queue.put(new Task(2, "Medium"));
                System.out.println("Produced: Medium");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 3; i++) {
                    Task task = queue.take(); // Blocks until available
                    System.out.println("Consumed: " + task);
                    Thread.sleep(100); // Simulate processing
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

/*     1. PriorityBlockingQueue is a thread-safe implementation of the BlockingQueue interface in the java.util.concurrent package.
          It is an unbounded priority queue that orders elements based on their natural ordering (if they implement Comparable)
          or a custom Comparator provided at creation time.

       2. Unlike a regular BlockingQueue with FIFO (First-In-First-Out) behavior, PriorityBlockingQueue ensures that the element
          with the highest priority (typically the "smallest" according to the ordering) is dequeued first. It is designed for
          concurrent applications, supporting blocking operations for producer-consumer patterns.

       - Important Properties of PriorityBlockingQueue

            Thread-Safe: Fully synchronized for safe concurrent access by multiple threads without external synchronization.

            Priority-Based Ordering: Elements are ordered by their natural ordering (via Comparable) or a custom Comparator.
                                     By default, it acts as a min-heap (smallest element has highest priority), but a Comparator
                                     can create a max-heap.

            Unbounded Queue: No fixed capacity; grows dynamically as needed (up to memory limits). Producers never block due to
                             capacity, but consumers block if the queue is empty.

            Null Elements Not Allowed: Throws NullPointerException for null elements, as null cannot be compared for ordering and
                                       is used as a sentinel value (e.g., poll returns null if empty).

            Blocking Semantics: Supports blocking operations:

                             take blocks if the queue is empty until an element is available.
                             put and offer do not block for capacity (unbounded), but may block briefly for synchronization.


            Weakly Consistent Iterators: Iterators reflect the queue’s state at creation but may not capture concurrent
                                          modifications; they do not throw ConcurrentModificationException.

            Interruptible: Blocking methods like take throw InterruptedException if interrupted.

            No FIFO Guarantee: Unlike ArrayBlockingQueue or LinkedBlockingQueue, order is based on priority, not insertion order.

            Serializable: Supports serialization for persistence.

            Dynamic Resizing: Automatically expands its internal array as needed, typically doubling in size.

------------------------------------------------------------------------------------------------------------------------------

       - Internal Implementation

         PriorityBlockingQueue is implemented as a binary heap (specifically a min-heap by default) stored in a resizable array,
         with synchronization provided by a ReentrantLock. Key aspects include:

Binary Heap Structure:

A binary heap is a complete binary tree where each parent node is less than or equal to its children (min-heap). For a max-heap,
the parent is greater than or equal to its children. Stored in an Object[] queue array, where for an element at index i:

Left child: 2*i + 1.
Right child: 2*i + 2.
Parent: (i-1)/2.


Ensures the highest-priority element (root) is always at index 0.

Synchronization:

A single ReentrantLock guards all operations to ensure thread safety.
A Condition notEmpty signals consumers when elements are added (for take operations).
No notFull condition is needed, as the queue is unbounded.

Operations:

Put (put, offer): Acquires the lock, adds the element to the end of the array, performs a "sift-up" (swaps with parent if smaller)
                  to maintain the heap property, signals notEmpty, and releases the lock.

Take (take, poll): Acquires the lock, checks if empty (waits on notEmpty for take), removes the root, moves the last element to the
                   root, performs a "sift-down" (swaps with smaller child) to restore the heap property, and releases the lock.

Peek: Reads the root without removal (lock-protected).

Resizing: Starts with a default capacity (11) or user-specified size. When full, the array doubles in size (O(n) copy,
          amortized O(1) per insertion).

Comparator: Uses a provided Comparator or natural ordering (Comparable) to compare elements during heap operations.

-------------------------------------------------------------------------------------------------------------------------

Uses of PriorityBlockingQueue

PriorityBlockingQueue is ideal for concurrent applications requiring prioritized processing of elements:

Task Scheduling: Prioritizing tasks based on urgency or importance in thread pools (e.g., scheduling high-priority jobs in
                 ThreadPoolExecutor).

Event-Driven Systems: Processing events in order of priority or timestamp (e.g., a timer queue for scheduled tasks).

Graph Algorithms: Concurrent implementations of algorithms like Dijkstra’s shortest path or Prim’s minimum spanning tree, where
                  the smallest weight is processed first.

Priority-Based Work Queues: Managing work items where certain tasks (e.g., critical alerts) need precedence.

Real-Time Systems: Handling time-sensitive operations where higher-priority tasks are processed first.

Load Balancing: Distributing tasks to workers based on priority in concurrent systems.

Example Use Cases:

A server prioritizing urgent user requests over regular ones.
A timer system scheduling events based on their execution time.
A concurrent job queue where critical tasks bypass less important ones.

----------------------------------------------------------------------------------------------------------------------------

Time Complexity
The time complexity is based on the binary heap structure and synchronization overhead:

Put (put, offer): O(log n) – Adds to the end and performs sift-up to restore heap property.
Take (take, poll): O(log n) – Removes the root, moves the last element to the root, and performs sift-down.
Peek (peek): O(1) – Accesses the root element.
Size (size): O(1) – Returns the tracked size field.
Contains (contains): O(n) – Linear scan of the array (not optimized for search).
Iteration: O(n) – Traverses the array (not in priority order).
Clear (clear): O(1) – Resets the array and size.
Remove (remove(Object o)): O(n) – Linear search to find the element, followed by O(log n) sift-down.
DrainTo (drainTo): O(n log n) – Repeatedly removes elements (O(log n) each).
Resizing: Amortized O(1) – Occasional O(n) copy when doubling array size.

Space Complexity: O(n) – Linear in the number of elements, with temporary O(n) overhead during resizing.
Lock contention may add overhead in high-concurrency scenarios, but operations within the lock are efficient.

--------------------------------------------------------------------------------------------------------------------------

Limitations

Unbounded Nature: Can grow indefinitely, risking OutOfMemoryError if producers outpace consumers.
No Capacity Blocking: Producers never block due to capacity, which may lead to uncontrolled growth.
Slow Search/Remove: O(n) for contains and remove(Object o) due to linear scans.
Iterator Order: Iterators do not traverse in priority order, limiting their utility.
Lock Contention: Single lock can cause contention in high-concurrency scenarios (unlike LinkedBlockingQueue’s dual locks).
Comparable Requirement: Elements must implement Comparable or a Comparator must be provided, else ClassCastException is thrown.



Conclusion

PriorityBlockingQueue is a powerful, thread-safe queue for concurrent applications requiring prioritized processing, leveraging
 a binary heap for O(log n) operations. It’s ideal for task scheduling, event handling, or algorithms where priority matters,
  but its unbounded nature requires careful monitoring to avoid memory issues. For FIFO or bounded queues, ArrayBlockingQueue or
   LinkedBlockingQueue may be better suited. Always handle InterruptedException in robust applications.*/ /// Priority Blocking Queue