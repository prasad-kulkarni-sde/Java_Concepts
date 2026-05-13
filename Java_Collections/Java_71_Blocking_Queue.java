package Java_Collections;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
public class Java_71_Blocking_Queue {
    public static void main(String[] args) throws InterruptedException {
        // Create a bounded queue with capacity 3, fair mode enabled
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3, true);

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    queue.put(i); // Blocks if full
                    Thread.sleep(5000);
                    System.out.println("Produced: " + i);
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
                    Thread.sleep(100);
                    System.out.println("Consumed: " + value);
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
       1. The BlockingQueue interface in Java (from the java.util.concurrent package) extends the Queue interface to provide a
          thread-safe queue that supports blocking operations. It is designed for producer-consumer patterns in multi-threaded
          environments, where producers add elements and consumers remove them.

       2. If the queue is full, producers block (wait) until space is available; if empty, consumers block until elements are added.
          This eliminates the need for manual synchronization or polling, making it ideal for concurrent programming.

       3. BlockingQueue is an interface, so it cannot be instantiated directly. Common implementations include ArrayBlockingQueue,
          LinkedBlockingQueue, PriorityBlockingQueue, and SynchronousQueue. Here, we'll focus on ArrayBlockingQueue as requested.


     - Important Properties of BlockingQueue (and ArrayBlockingQueue)


          1. Thread-Safe: All operations are synchronized, ensuring safe concurrent access by multiple threads.

          2. Blocking Semantics: Methods like put block if the queue is full (for producers), and take blocks if empty
                                 (for consumers).

          3. Bounded Capacity: ArrayBlockingQueue has a fixed capacity (specified at creation), making it bounded; attempts to
                               add beyond capacity block or throw exceptions based on the method.

          4. FIFO Order: Elements are processed in First-In-First-Out order (unless it's a priority-based implementation like
                         PriorityBlockingQueue).

          5. Null Elements Not Allowed: BlockingQueue does not permit null elements (throws NullPointerException), as null is
                                        used as a sentinel value in some methods (e.g., poll returns null if empty).

          6. Fairness: ArrayBlockingQueue supports optional fairness (FIFO ordering for waiting threads), which can be enabled at
                       construction to reduce starvation but may impact performance.

          7. Interruptible: Blocking methods like put and take can be interrupted (throw InterruptedException), allowing threads
                            to be canceled.

          8. No Resizing: For ArrayBlockingQueue, the capacity is fixed and cannot be changed after creation.

          9. Weakly Consistent Iterators: Iterators are weakly consistent, reflecting the queue's state at some point but not
                                          throwing ConcurrentModificationException during concurrent modifications.

--------------------------------------------------------------------------------------------------------------------------------
     - Internal Implementation of ArrayBlockingQueue

         ArrayBlockingQueue is a bounded blocking queue backed by a fixed-size array, implementing BlockingQueue. It uses a
         circular buffer (array) for efficient storage and access. Key aspects of the internal implementation:

            - Circular Array: Elements are stored in an Object[] items array of fixed size (capacity). It uses two indices:
                              takeIndex (for removal) and putIndex (for insertion). When an index reaches the end, it wraps
                              around (modulo capacity), making it circular.

            - Count Tracking: An int count tracks the current number of elements.

            - Synchronization: All operations are guarded by a single ReentrantLock (for mutual exclusion). Two Condition objects
                               (notEmpty and notFull) are used for signaling:

                               Producers wait on notFull if the queue is full.
                               Consumers wait on notEmpty if the queue is empty.


            - Fairness Mode: If fairness is enabled (via constructor), the lock is a fair ReentrantLock, ensuring threads acquire
                             the lock in FIFO order.

            - Insertion/Removal:

             Put: Acquires the lock, checks if full (wait on notFull if yes), adds to putIndex, increments count, signals notEmpty,
                  and releases the lock.

             Take: Acquires the lock, checks if empty (wait on notEmpty if yes), removes from takeIndex, decrements count, signals
                   notFull, and releases the lock.


           - Edge Cases: Handles wrap-around with modulo operations. No dynamic resizing—capacity is fixed.


   ? - What is Reentrant Lock

           ReentrantLock is a synchronization primitive in java.util.concurrent.locks that works like the synchronized keyword,
            but with more features.

     Key points:

          1. Reentrancy

              If a thread already holds the lock, it can acquire it again without blocking (hence reentrant). Suppose a method A()
              is synchronized with a lock, and inside it, the method calls another method B() which also tries to acquire the same
              lock. With a non-reentrant lock, the thread would block itself (deadlock ⚠️). With a reentrant lock, the thread is
              allowed to take the lock again, because it already owns it.

              🔹 Hold Count

                    - Internally, ReentrantLock keeps a counter:

                    - First lock() → count = 1

                    - Second lock() by same thread → count = 2

                    - First unlock() → count = 1

                    - Second unlock() → count = 0 → lock is finally released for others


           2. Fairness option

                    new ReentrantLock(true) → fair lock (FIFO order for waiting threads).

                    new ReentrantLock(false) → non-fair lock (default, faster but can starve some threads).

                    Very similar to the fairness option you saw in ArrayBlockingQueue.


          3. Extra capabilities over synchronized:

                    Try to acquire lock without waiting: tryLock().

                    Try to acquire with timeout: tryLock(long timeout, TimeUnit unit).

                    Can respond to interrupts while waiting: lockInterruptibly().


     - 🔹  How ArrayBlockingQueue Uses ReentrantLock?

        Inside ArrayBlockingQueue, there are two main operations:

            Enqueue (put/add) → producers insert items.
            Dequeue (take/remove) → consumers remove items.

       To ensure thread-safety:

            A single ReentrantLock is used to guard access to the queue’s array. Two Conditions (notEmpty and notFull) are used
             for waiting:

                    notEmpty.await() → consumer waits if queue is empty.
                    notFull.await() → producer waits if queue is full.

            signal() or signalAll() wakes them up.


     - 🔹  Internal Behavior

             Fair mode (fair = true)
             Threads trying to put() or take() enter a FIFO wait queue managed by the lock.
             First thread in line gets the chance to acquire the lock when it’s free.
             ✅ Prevents starvation.
             ❌ Slightly slower because the lock must honor strict ordering.

             Non-fair mode (fair = false)
             When lock is released, any thread may “barge in” (even if others are waiting).
             ✅ Faster, better throughput.
             ❌ Some threads might wait longer (possible starvation)


      - 🔹 What does “fairness” mean here?

            - Fair = true

                  The queue grants access to waiting producer/consumer threads in FIFO (first-in-first-out) order.
                  The thread that has been waiting the longest will get access first.
                  This avoids thread starvation (a situation where some threads might never get the lock).

            Fair = false (the default)

                 The queue does not guarantee any particular order when threads compete for access.
                 Throughput is usually higher, because the system can schedule whichever thread is ready first.
                 But some threads might wait longer than others (possible starvation).

--------------------------------------------------------------------------------------------------------------------

       - Uses of BlockingQueue (and ArrayBlockingQueue)

         BlockingQueue (via ArrayBlockingQueue) is used in concurrent applications where:

Producer-Consumer Patterns: Producers add data (e.g., tasks), consumers process them (e.g., thread pools like ExecutorService).
Bounded Buffers: When you need a fixed-size queue to prevent memory overflow (e.g., in message queues with limited capacity).
Task Queues: In thread pools or job schedulers (e.g., limiting the number of pending tasks).
Inter-Thread Communication: Safe data exchange between threads without manual locks or conditions.
Resource Pooling: Managing a pool of resources (e.g., database connections) where threads block if no resource is available.

Example Use Cases:

A web server queueing incoming requests with a fixed buffer to avoid overload.
A logging system where log producers block if the queue is full.
Implementing a bounded semaphore or pipeline in multi-threaded data processing.

ArrayBlockingQueue is preferred when the maximum size is known and fixed, providing predictable memory usage.

-----------------------------------------------------------------------------------------------------------------------------

Time Complexity

The time complexity of ArrayBlockingQueue operations is generally constant, thanks to the array-based structure and locking:

Put (put): O(1) – Adds to the array (amortized; blocking time depends on contention).
Take (take): O(1) – Removes from the array (amortized; blocking time depends on contention).
Offer (offer): O(1) – Non-blocking add.
Poll (poll): O(1) – Non-blocking remove.
Peek (peek): O(1) – Accesses the head.
Size (size): O(1) – Returns the count field.
Contains (contains): O(n) – Linear scan of the array (rarely used in queues).
Iteration: O(n) – Traverses the array (weakly consistent).
Clear (clear): O(1) – Resets indices and count (elements are garbage-collected).
DrainTo (drainTo): O(n) – Transfers elements to another collection.

Space Complexity: O(capacity) – Fixed by the array size.
Lock acquisition adds overhead under high contention, but operations inside the lock are O(1). Fairness mode may increase wait
times for fairness.

---------------------------------------------------------------------------------------------------------------------------

Methods of BlockingQueue (Implemented in ArrayBlockingQueue)

BlockingQueue defines methods in four categories: throwing exceptions, returning special values, blocking indefinitely, or
 blocking with timeouts. ArrayBlockingQueue implements all of them.

Insertion Methods:

void put(E e): Blocks until space is available and adds the element (throws InterruptedException if interrupted).
boolean offer(E e): Adds if space is available immediately; returns false if full.
boolean offer(E e, long timeout, TimeUnit unit): Blocks up to the timeout; returns false if timed out.
void add(E e): Adds if possible; throws IllegalStateException if full (inherited from Queue).


Removal Methods:

E take(): Blocks until an element is available and removes it (throws InterruptedException if interrupted).
E poll(): Removes if available immediately; returns null if empty.
E poll(long timeout, TimeUnit unit): Blocks up to the timeout; returns null if timed out.
E remove(): Removes if available; throws NoSuchElementException if empty (inherited from Queue).


Examination Methods:

E peek(): Returns the head without removal; null if empty.
E element(): Returns the head; throws NoSuchElementException if empty (inherited from Queue).


Bulk Operations:

int drainTo(Collection<? super E> c): Removes all available elements and adds them to the collection; returns the number transferred.
int drainTo(Collection<? super E> c, int maxElements): Drains up to maxElements.


Other Methods:

int size(): Returns the current number of elements.
int remainingCapacity(): Returns the remaining space (capacity - size).
boolean isEmpty(): Checks if empty.
boolean contains(Object o): Checks if an element exists.
void clear(): Removes all elements.
boolean remove(Object o): Removes a specific element if present.
Iterator<E> iterator(): Returns a weakly consistent iterator.



All methods handle null by throwing NullPointerException.

---------------------------------------------------------------------------------------------------------------------------

Limitations

Fixed Capacity: Cannot resize ArrayBlockingQueue dynamically; choose capacity carefully to avoid deadlocks or overflows.
Performance Overhead: Locking can cause contention in high-throughput scenarios; alternatives like LinkedBlockingQueue may perform better for unbounded needs.
No Priority: FIFO only; use PriorityBlockingQueue for priority-based ordering.
Interrupt Sensitivity: Blocking methods can be interrupted, which may require handling in robust code.
Memory Usage: The fixed array allocates memory upfront, even if underutilized.*//// Blocking Queue


