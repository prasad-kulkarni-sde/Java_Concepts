package Java_Collections;

import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;

public class Java_66_Concurrent_Sets {
    public static void main(String[] args) throws InterruptedException {
        Set<Integer> set= new ConcurrentSkipListSet<>();
        Thread t1 = new Thread(()->{
            for(int i=0;i<1000;i++) set.add(i);
        });
        Thread t2= new Thread(()-> {
            for (int i = 1000; i < 2000; i++) set.add(i);
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(set.size());
        set.clear();
        set.add(25);
        set.add(45);
        set.add(255);
        for(int i:set) {
            System.out.println(i);
            set.add(555);
        }
        System.out.println(set);
    }
}

/*      1. ConcurrentSkipListSet is a class in the java.util.concurrent package that provides a scalable, thread-safe
           implementation of a sorted set. It is designed for concurrent access by multiple threads without the need for external
           synchronization. The set maintains elements in sorted order, either using their natural ordering (if they implement
           Comparable) or a custom Comparator provided at creation time. It ensures uniqueness of elements and is particularly
           useful in high-concurrency environments.

       2. Properties of ConcurrentSkipListSet


           1. Thread-Safe: Supports concurrent reads and writes from multiple threads without blocking the entire structure,
                           making it suitable for multithreaded applications.

           2. Sorted Order: Elements are stored in ascending order based on natural ordering or a provided Comparator.

           3. No Duplicates: Automatically prevents duplicate elements; attempts to add duplicates are ignored.

           4. Null Elements Not Allowed: Does not permit null elements, as ordering relies on comparisons, and null cannot be
                                          compared.

           5. Scalable Concurrency: Operations are designed to scale with the number of threads, using lock-free techniques in
                                    many cases for better performance under contention.

           6. Weakly Consistent Iterators: Iterators are weakly consistent, reflecting the state of the set at some point
                                           since their creation, and do not throw ConcurrentModificationException even if the set
                                           is modified during iteration.

           7. Probabilistic Balancing: Relies on a probabilistic data structure, which provides average-case efficiency without
                                       guaranteeing worst-case performance (though worst-case is rare).

           8. Cloneable and Serializable: Supports cloning and serialization for persistence or duplication.


     - Uses of ConcurrentSkipListSet

          ConcurrentSkipListSet is used in scenarios requiring a thread-safe, sorted collection of unique elements with high
          concurrency:

              - Concurrent Sorted Data: Maintaining a sorted set in multi-threaded environments, such as priority-based task
                                        queues or leaderboards.

              - Range Queries in Concurrency: Efficiently retrieving subsets or navigating elements (e.g., finding the next
                                              highest value) while allowing simultaneous modifications.

              - High-Throughput Applications: In servers or systems with many threads accessing shared data, like caching sorted
                                              keys or managing ordered events.

              - Alternative to Locked Sets: When a synchronized TreeSet would cause bottlenecks due to locking.


       - Example Use Cases:

          - A multi-threaded application tracking unique user scores in sorted order.
          - Implementing a concurrent index for sorted keys in a database or search engine.
          - Managing ordered timestamps in a logging system with parallel writers.*


       - Time Complexity

          Operations in ConcurrentSkipListSet have expected average time complexity due to the probabilistic nature of skip lists:

             Add (add): O(log n) – Inserts an element, traversing levels and updating pointers.
             Remove (remove): O(log n) – Locates and logically deletes the element.
             Search (contains): O(log n) – Searches by traversing the skip list layers.
             Size (size): O(1) – Maintains a count internally (though some sources note it may be O(n) in rare cases; docs
                                 confirm O(1) amortized).
             Iteration: O(n) – Traverses the bottom level, but iterators are weakly consistent.
             Navigational Methods (ceiling, floor, etc.): O(log n) – Similar to search.
             Subset Operations (subSet, headSet, tailSet): O(log n) – Returns views of the set.

        Worst-case complexity can be O(n) in rare unbalanced scenarios, but the probability is extremely low, making average-case
                   O(log n) reliable.

        Space Complexity: O(n) – For storing n elements across multiple levels (average height is O(log n)).


     - Why Preferred Over Synchronized Set?

A synchronized set, created via Collections.synchronizedSet(new TreeSet<>()), wraps a non-concurrent set with synchronized methods,
 locking the entire collection during operations. This leads to poor scalability in high-contention scenarios, as threads must
  wait for the lock, potentially causing bottlenecks and reduced throughput.

In contrast, ConcurrentSkipListSet is preferred because:

      - Higher Concurrency: It allows multiple threads to perform reads and writes simultaneously without full locking, using
                            fine-grained, lock-free mechanisms (e.g., CAS). This enables parallel access and better performance
                            under load.

      - Scalability: Performs better with increasing threads, as operations don't serialize access to the whole structure.

      - No Blocking for Reads: Reads can proceed concurrently without waiting, ideal for read-heavy workloads.

      - Weakly Consistent Iterators: Avoids ConcurrentModificationException and allows iteration without locking, unlike
                                     synchronized sets where iteration requires manual synchronization.

      - Use in High-Contention Environments: Suitable for applications with many concurrent accesses, where synchronized sets
                                             would suffer from low throughput.

However, for low-contention or single-threaded scenarios, a synchronized set might suffice with simpler overhead.
 */