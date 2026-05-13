package Java_Threads;

public class Java82_Deadlock_handling {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1: Holding lock1, waiting for lock2");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (lock2) {
                    System.out.println("Thread 1: Acquired lock2");
                }

            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2: Holding lock2, waiting for lock1");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (lock1) {
                    System.out.println("Thread 2: Acquired lock1");
                }
            }
        });

        t1.start();
        t2.start();

    }
}


/**   1. In multithreading, a deadlock is a situation where two or more threads are unable to proceed because each is waiting for
         the other to release a resource, leading to a permanent stall. This typically happens in systems where threads compete for
         shared resources like locks, files, or database records. Deadlocks are a classic concurrency issue and can crash
         applications or cause indefinite hangs.

      - Reasons for Occurrence of Deadlock

            Deadlocks occur only when all four of the following necessary conditions (known as Coffman conditions) are met simultaneously:

                - Mutual Exclusion: At least one resource must be held in a non-shareable mode—only one thread can use it at a time
                                    (e.g., a lock on an object).

                - Hold and Wait: A thread holding at least one resource is waiting to acquire additional resources held by other threads.

                - No Preemption: Resources cannot be forcibly taken from a thread; they must be released voluntarily.

                - Circular Wait: There exists a cycle of threads where each is waiting for a resource held by the next thread in the cycle (e.g., Thread A waits for Thread B's resource, Thread B waits for Thread C's, and Thread C waits for Thread A's).

           If any one of these conditions is broken, deadlock cannot occur. Common scenarios include improper lock ordering in nested synchronization or resource allocation in databases/OS.


      - Deadlock Handling Techniques

              1. Deadlock Prevention

                   This technique eliminates deadlocks by ensuring at least one of the four Coffman conditions is never satisfied. It's
                   a design-time strategy, often implemented by enforcing rules on resource allocation.


              Detailed Explanation:

                - Break Mutual Exclusion: Make resources shareable (e.g., use read-write locks instead of exclusive locks). However,this
                                          isn't always possible for inherently exclusive resources like printers.

                - Break Hold and Wait: Require threads to acquire all needed resources at once (e.g., via a resource allocator) or release
                                       held resources before waiting.

                - Break No Preemption: Allow the system to preempt (force-release) resources from threads, but this is complex in user-space
                                       code and more common in OS kernels.

                - Break Circular Wait: Impose a total ordering on resources (e.g., always acquire locks in ascending order of their IDs) to
                                       prevent cycles.

              Prevention is conservative and can lead to over-allocation or reduced concurrency but guarantees no deadlocks.

               -  Edges Over Other Techniques:

                    -  Guaranteed Safety: Unlike detection (which allows deadlocks) or ignorance (which risks them), prevention ensures
                                          deadlocks never occur, ideal for critical systems.

                    -  No Runtime Overhead for Detection: Avoidance and detection require algorithms/checks; prevention is built into code
                                                          design.

                    -  Simpler Debugging: Issues are caught at design time, not runtime. However, it may reduce efficiency (e.g., acquiring
                                          all resources upfront can lead to resource starvation or lower throughput compared to avoidance).


 -------------------------------------------------------------------------------------------------------------------------------------

       2. Deadlock Avoidance

           This proactive technique allows threads to request resources but uses algorithms to ensure the system never enters an unsafe
           state where deadlock could occur. It's dynamic and requires knowledge of future resource needs.


           Detailed Explanation:

            - The most common algorithm is the Banker's Algorithm (by Dijkstra), which models resources like a bank: It checks if granting
              a request leaves the system in a safe state (where all threads can eventually complete).

            - Steps: Track available resources, maximum needs per thread, current allocation. Simulate allocations to avoid unsafe states.

            - Requires advance declaration of maximum resource needs, which isn't always practical in dynamic systems.

             Avoidance balances concurrency better than prevention but adds computational overhead.


       - Edges Over Other Techniques:

           - Higher Concurrency: Unlike prevention (which is overly restrictive), avoidance allows more flexible allocations while still
                                 preventing deadlocks.

           - Resource Efficiency: Doesn't waste resources like prevention's "all-at-once" approach; better than detection (which recovers
                                  after deadlock, causing downtime).

           - Predictive: Uses foresight to avoid issues, but it's computationally expensive (O(n^2) for Banker's) compared to ignorance,
                         and requires max needs knowledge (not always feasible, unlike prevention).

 ------------------------------------------------------------------------------------------------------------------------------------

       3. Deadlock Detection and Recovery

           This reactive technique allows deadlocks to occur, periodically detects them (e.g., via wait-for graphs), and recovers by
           breaking the deadlock.

           Detailed Explanation:

             Detection: Build a resource allocation graph and check for cycles (using algorithms like DFS). In Java, use tools like
                        ThreadMXBean for detection.

             Recovery: Abort one or more threads (victim selection based on priority or progress).

             Rollback: Release resources and restart threads. Preempt resources temporarily.

             Frequency: Detection can be invoked on timeouts or periodically, but it's overhead-heavy.

            Suitable for systems where deadlocks are rare.

       - Edges Over Other Techniques:

            -  Optimistic and Efficient: Allows maximum concurrency (unlike prevention/avoidance's restrictions) since it only acts when
                                         needed; better for low-deadlock-probability systems than ignorance (which does nothing).

            -  No Advance Knowledge Needed: Unlike avoidance, doesn't require max needs; simpler than prevention's rigid rules.

            -  Handles Rare Cases: Overhead only during detection/recovery, but can be costly if deadlocks are frequent (worse than
                                   prevention) and may cause data inconsistency during recovery.

 -----------------------------------------------------------------------------------------------------------------------------------------

       4. Deadlock Ignorance (Ostrich Algorithm)

 This passive approach pretends deadlocks don't exist and relies on users/systems to restart if they occur.

 Detailed Explanation:

 No prevention, avoidance, or detection code is added. Common in Unix-like OS and many applications where deadlocks are infrequent.
 Handling: Manual intervention (e.g., kill process) or automatic restarts.
 Pros: Zero overhead; simple.
 Cons: Unreliable for critical systems.


 Code Example: Simply the original DeadlockExample above without any fixes—ignore and let it hang.

 Edges Over Other Techniques:

 Minimal Overhead: No extra code or computations (unlike all others), ideal for performance-critical apps where deadlocks are improbable.
 Simplicity: Easiest to implement; no complex algorithms like avoidance or detection.
 But Limited: Worst for reliability—edges only in non-critical scenarios; prevention/avoidance/detection provide safety nets.*/