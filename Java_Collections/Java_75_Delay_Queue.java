package Java_Collections;

import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class Java_75_Delay_Queue {
    static class DelayedTask implements Delayed {
        private final long startTime; // Time to execute (ms)
        private final String name;

        DelayedTask(String name, long delay, TimeUnit unit) {
            this.name = name;
            this.startTime = System.currentTimeMillis() + unit.toMillis(delay);
        }

        @Override
        public long getDelay(TimeUnit unit) {
            long diff = startTime - System.currentTimeMillis();
            return unit.convert(diff, TimeUnit.MILLISECONDS);
        }

        @Override
        public int compareTo(Delayed o) {
            return Long.compare(this.getDelay(TimeUnit.MILLISECONDS), o.getDelay(TimeUnit.MILLISECONDS));
        }

        @Override
        public String toString() {
            return name + " (delay=" + getDelay(TimeUnit.MILLISECONDS) + "ms)";
        }
    }

    public static void main(String[] args) {
        DelayQueue<DelayedTask> queue = new DelayQueue<>();

        // Producer thread
        Thread producer = new Thread(() -> {
            queue.offer(new DelayedTask("Task1", 2000, TimeUnit.MILLISECONDS));
            System.out.println("Produced: Task1 (2s delay)");
            queue.offer(new DelayedTask("Task2", 1000, TimeUnit.MILLISECONDS));
            System.out.println("Produced: Task2 (1s delay)");
            queue.offer(new DelayedTask("Task3", 3000, TimeUnit.MILLISECONDS));
            System.out.println("Produced: Task3 (3s delay)");
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 3; i++) {
                    DelayedTask task = queue.take(); // Blocks until delay expires
                    System.out.println("Consumed: " + task);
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

/**

 1. DelayQueue is a thread-safe implementation of the BlockingQueue interface in the java.util.concurrent package. It
             is an unbounded priority queue designed to hold elements that implement the Delayed interface, where elements can
             only be removed (taken) after their specified delay has expired.

          2. This makes DelayQueue ideal for scheduling tasks or events that should be processed after a certain time. Elements are
             ordered based on their remaining delay, with the element having the shortest remaining delay (or whose delay
             has expired) at the head.

          Important Properties of DelayQueue

                1. Thread-Safe: Fully synchronized for safe concurrent access by multiple threads without external synchronization.

                2. Delayed Elements: Only accepts elements implementing the Delayed interface, which extends Comparable<Delayed>
                                     and requires a getDelay(TimeUnit) method to indicate the remaining delay.

                3. Priority-Based Ordering: Elements are ordered by their remaining delay (shortest first, effectively a min-heap).
                                            Ties are broken by the compareTo method of the Delayed interface.

                4. Unbounded Queue: No fixed capacity; grows dynamically as needed (up to memory limits). Producers never block
                                    due to capacity.

                5. Null Elements Not Allowed: Throws NullPointerException for null elements, as null cannot be compared or delayed.

                6. Blocking Semantics:

                Consumers block on take if no element’s delay has expired.
                Producers (put, offer) do not block for capacity (unbounded), but synchronization ensures thread safety.

                7. Interruptible: Blocking methods like take throw InterruptedException if interrupted.

                8. Weakly Consistent Iterators: Iterators reflect the queue’s state at creation but may not capture concurrent
                                                modifications; they do not throw ConcurrentModificationException.

                9. No FIFO Guarantee: Order is based on delay, not insertion order.

                10. Serializable: Supports serialization for persistence.
 --------------------------------------------------------------------------------------------------------------------------------

 Uses of DelayQueue

 DelayQueue is ideal for scheduling tasks or events with time-based delays in concurrent applications:

 Task Scheduling: Scheduling tasks to run after a delay (e.g., reminders, timeouts).
 Timeout Management: Managing timeouts in network or I/O operations (e.g., closing idle connections).
 Cache Eviction: Expiring cache entries after a set time (e.g., in-memory caches).
 Retry Mechanisms: Scheduling retries with increasing delays (e.g., exponential backoff in network requests).
 Event-Driven Systems: Processing events at specific times (e.g., delayed notifications).
 Rate Limiting: Enforcing delays between actions (e.g., limiting API calls).

 Example Use Cases:

 A system that delays sending emails until a specified time.
 A server closing idle connections after a timeout.
 A job scheduler executing tasks after their scheduled delay.

 ---------------------------------------------------------------------------------------------------------------------------

 Limitations

 Unbounded Nature: Can grow indefinitely, risking OutOfMemoryError if producers add elements faster than consumers process them.
 Delayed Interface Requirement: Elements must implement Delayed, adding complexity to custom types.
 Slow Search/Remove: O(n) for contains and remove(Object o) due to linear scans.
 Iterator Order: Iterators do not traverse in delay order, limiting their utility.
 Lock Contention: Single lock may cause contention in high-concurrency scenarios.
 No Immediate Removal: Elements cannot be removed until their delay expires (except via remove(Object o)).


 Conclusion

 DelayQueue is a specialized BlockingQueue for scheduling elements with time-based delays, leveraging a binary heap for O(log n)
 operations. It’s perfect for task scheduling, timeout management, or delayed event processing in concurrent applications.
 Its unbounded nature requires careful monitoring to avoid memory issues, and the Delayed interface adds complexity.
 For FIFO or fixed-capacity needs, ArrayBlockingQueue or LinkedBlockingQueue may be better. Always handle InterruptedException
 for robust applications.*/ // Delay Queue