package Java_Collections;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class Java_60_Concurrent_Maps {
    public static void main(String[] args) throws InterruptedException {
        Hashtable<Integer, String> hash= new Hashtable<>();
        Thread t1= new Thread(()->{
            for (int i = 0; i < 1000; i++) {
                hash.put(i,"t1");
            }
        });
        Thread t2 = new Thread(()->{
            for (int i = 1000; i <2000 ; i++) {
                hash.put(i,"t2");
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(hash.size());

        ConcurrentHashMap<Integer,String> map= new ConcurrentHashMap<Integer, String>();
        Thread t3= new Thread(()->{
            for (int i = 0; i < 1000; i++) {
                map.put(i,"t3");
            }
        });
        Thread t4= new Thread(()->{
            for (int i = 1000; i < 2000; i++) {
                map.put(i,"t4");
            }
        });
        t3.start();
        t4.start();
        t3.join();
        t4.join();
        System.out.println(map.size());

    }
}

/*    1. A Hash Table in Java is a data structure that implements an associative array, mapping keys to values using a hash
         function. It is designed for fast lookups, insertions, and deletions, typically providing O(1) average-case time
         complexity for these operations.

      2. In Java, the primary implementation of a hash table is the HashMap class in the java.util package, introduced in
         JDK 1.2. Another related implementation is Hashtable, an older, synchronized version from JDK 1.0, though HashMap
         is more commonly used due to its performance and flexibility.

      3. A hash table works by computing a hash code for each key (via the hashCode() method), which determines the index
         in an underlying array where the key-value pair is stored. Collisions (when multiple keys hash to the same index)
         are resolved using techniques like chaining (linked lists) or open addressing. In Java’s HashMap, collisions are
         handled using a combination of linked lists and, since Java 8, self-balancing trees (for buckets with many collisions)
         to ensure O(log n) worst-case performance.

      Why were HashTables replaced by HashMaps and ConcurrentMaps

      2. Synchronization Issues

        Hashtable synchronizes every method (like put(), get(), etc.) at the object level (coarse-grained lock). This makes
        it slow, even in single-threaded applications, since unnecessary synchronization is performed.

        Example: Even if only one thread is accessing it, Hashtable still locks methods.

➡️ HashMap:

Is not synchronized by default.
Much faster than Hashtable in single-threaded or read-heavy use cases.
If thread-safety is needed, you can wrap it with Collections.synchronizedMap().

➡️ ConcurrentHashMap:

Introduced in Java 1.5 (java.util.concurrent).
Uses fine-grained locking (bucket/segment-level locking in older versions, lock-free in newer ones).
Allows multiple threads to read and write simultaneously, without blocking the entire map.
Much better scalability in multi-threaded environments.

        2. Null Handling

               Hashtable: ❌ Does not allow null keys or null values.

               HashMap: ✅ Allows 1 null key and multiple null values (which is often useful in real-world cases).

               ConcurrentHashMap: ❌ Does not allow null keys/values (to avoid ambiguity in concurrent contexts).

        3. Performance

               Hashtable → Synchronized on every operation → slowest.

               HashMap → No synchronization → fastest in single-threaded cases.

               ConcurrentHashMap → Smart synchronization (fine-grained / lock-free) → best for multithreaded apps.

       4. Modern API & Features

               HashMap and ConcurrentHashMap integrate seamlessly with Streams API, Lambdas, and modern collections utilities.

               Hashtable doesn’t get updated much — it’s essentially "frozen" for backward compatibility.

   ✅ In short:

HashTable is legacy (kept only for backward compatibility).

HashMap is the go-to choice for most use cases (fast, flexible, modern).

ConcurrentHashMap is the modern thread-safe replacement with much better performance in concurrent environments.   */ //HashTable

/*  1. ConcurrentHashMap is a thread-safe implementation of the Map interface in Java, located in the java.util.concurrent
       package and introduced in JDK 1.5. It is designed for high-performance, concurrent access in multithreaded environments,
       offering better scalability than the synchronized Hashtable or a synchronized HashMap.

    2. Unlike Hashtable, which locks the entire map for every operation, ConcurrentHashMap uses lock striping (dividing the
       map into segments and locking only affected segments) to allow multiple threads to read and write concurrently with
       minimal contention.

    3. ConcurrentHashMap is built on a hash table structure, similar to HashMap, where keys are hashed to determine their
       storage location in an array of buckets. Collisions are resolved using linked lists or, since Java 8, self-balancing
       trees for buckets with many entries. It ensures thread safety without requiring external synchronization, making it
       ideal for concurrent applications.

     - Use Cases

         ConcurrentHashMap is used in scenarios requiring thread-safe key-value storage with high concurrency and
         performance. Common use cases include:


           Shared Caches: Implementing in-memory caches (e.g., in web servers or microservices) where multiple threads read
                          and update cached data, such as user sessions or query results.

           Configuration Stores: Storing shared configuration data across threads, like application settings in a
                                 multithreaded server.

           Parallel Data Processing: Managing shared state in parallel tasks, such as counting word frequencies in a
                                     multithreaded text processor or aggregating metrics in a monitoring system.

           Session Management: Storing session data in web applications (e.g., in Spring or Java EE) where multiple threads
                               handle HTTP requests.

           Thread-Safe Counters: Tracking counts or statistics across threads, such as page views or API call counts in a
                                 distributed system.

           Work Queues or Task Management: Coordinating tasks in thread pools where threads add or retrieve tasks by key.

           Distributed Systems: Acting as a local store in distributed frameworks like Apache Kafka or Hadoop, where
                                concurrent access to metadata is needed.

      It’s not ideal when you need sorted keys (use ConcurrentSkipListMap, a concurrent NavigableMap) or when order of
      insertion matters (no direct concurrent equivalent to LinkedHashMap).

   - Importance in Java

       ConcurrentHashMap is a critical component of Java’s java.util.concurrent package, addressing the need for thread-safe,
       high-performance key-value storage in multithreaded applications. Its importance includes:

           High Concurrency: Lock striping allows multiple threads to access different segments concurrently, providing better
                             scalability than Hashtable or synchronized HashMap, which lock the entire structure. This is
                             vital for modern multicore systems.

           Performance: Maintains O(1) average-case performance for most operations while ensuring thread safety, making it
                        suitable for high-throughput systems like web servers, databases, or distributed frameworks.

           Modern Java Features: Java 8+ additions (e.g., compute, merge, forEach, search) support functional programming and
                                 parallel processing, aligning with modern Java paradigms and simplifying complex concurrent
                                 operations.

           Wide Applicability: Used in frameworks like Spring (for thread-safe bean registries), Java EE
                               (for session management), and Apache projects (e.g., Spark, Kafka) for concurrent data
                                structures, reducing the need for custom synchronization.

           Reliability: Weakly consistent iterators and atomic operations (e.g., putIfAbsent) ensure robust behavior in
                        concurrent environments, preventing race conditions without sacrificing performance.

           Educational Value: Teaches advanced concepts like lock striping, concurrent data structures, and atomic operations,
                              helping developers build scalable, thread-safe applications.

      HashMap (error-prone and less efficient), leading to performance bottlenecks or complex concurrency management. Without
      ConcurrentHashMap, developers would rely on Hashtable (less scalable due to global locking) or manually synchronize


      Properties

             Here’s a summary of ConcurrentHashMap’s key properties:
---------------------------|--------------------------------------------------------------------------------------------
   Property                |               Description
---------------------------|---------------------------------------------------------------------------------------------
   Ordering                |  No guaranteed order for keys or values. Iteration order is unpredictable.
---------------------------|---------------------------------------------------------------------------------------------
   Null Handling           |  Disallows null keys and null values (throws NullPointerException).
---------------------------|---------------------------------------------------------------------------------------------
   Duplicates              |  Duplicate keys are not allowed; putting a duplicate overwrites the value.
---------------------------|---------------------------------------------------------------------------------------------
   Thread Safety           |  Fully thread-safe, supporting concurrent reads and writes via lock striping. Does not require external
                           |  synchronization.
---------------------------|---------------------------------------------------------------------------------------------
   Time Complexity         |  O(1) average-case for put, get, remove, containsKey. O(log n) worst-case (due to tree-based collision
                           |  handling since Java 8). O(n) for containsValue or size.Space ComplexityO(n) for n entries, plus overhead for
                           |  the array, linked lists/trees, and segment locks.
---------------------------|---------------------------------------------------------------------------------------------
   Iteration               |  Iterators are weakly consistent, reflecting the map’s state at some point but not throwing
                           |  ConcurrentModificationException. Designed for concurrent modifications.
---------------------------|---------------------------------------------------------------------------------------------
   Interfaces Implemented  |  ConcurrentMap, Map, Serializable.
---------------------------|---------------------------------------------------------------------------------------------
   Backing Structure       |  Array of buckets with lock striping. Collisions use linked lists or trees (Java 8+). Segments (default 16)
                           |  manage concurrency.
---------------------------|---------------------------------------------------------------------------------------------
   Capacity and Load Factor|  Initial capacity (default 16) and load factor (default 0.75) control resizing. Concurrency level (default 16)
                           |  sets the number of lockable segments.
---------------------------|---------------------------------------------------------------------------------------------
   Scalability             |  Scales well with multiple threads due to fine-grained locking, unlike Hashtable’s global lock.
---------------------------|---------------------------------------------------------------------------------------------
       */ // Concurrent HashMap

/*
      1. ConcurrentSkipListMap is a thread-safe implementation of the ConcurrentNavigableMap interface in Java, located in the
         java.util.concurrent package and introduced in Java 6 (JDK 1.6). It provides a sorted map (key-value pairs) that maintains
         keys in ascending order, either using their natural ordering (via Comparable) or a custom Comparator specified at creation.

      2. Unlike TreeMap (which is single-threaded), ConcurrentSkipListMap is designed for concurrent access, allowing multiple threads
         to read and write simultaneously with high performance and without the need for external synchronization.

      3. It combines the features of a sorted map (like NavigableMap) with concurrency support (like ConcurrentMap), making it suitable
         for multithreaded environments where ordered key navigation is required. It does not use locking for reads (lock-free reads)
         and uses fine-grained locking for writes, ensuring scalability.


    - Internal Working.

          ConcurrentSkipListMap is backed by a skip list, a probabilistic data structure invented by William Pugh in 1990, which provides
          efficient sorted operations without the balancing overhead of trees like Red-Black trees (used in TreeMap). Here's a
          high-level overview of its internal mechanics:

           1. Skip List Structure:

                A skip list is essentially a multi-layered linked list. The bottom layer (level 0) is a standard sorted linked list
                containing all elements. Higher layers (levels 1 to max) act as "express lanes," where each node has a probability
                (typically 1/2 or 1/4) of being promoted to the next layer. This skips over multiple elements in lower layers, enabling
                faster searches.

                Each node in the skip list holds a key-value pair, forward pointers to the next nodes at each level, and sometimes
                backward pointers for navigation. The head node has pointers at all levels, and the maximum level is dynamically
                adjusted (capped at around 32-64 for practicality).


          2. Search Operation:

               To find a key, start at the highest level of the head node and traverse forward as far as possible without overshooting
               the key, then drop down to the next lower level. This continues until level 0, where the exact key is checked.
               Average time: O(log n), worst-case O(n) but rare due to probability.


         3. Insertion:

               Search for the insertion point across levels. Create a new node and decide its height (number of levels) randomly
               (e.g., using a coin-flip probability p=0.5 for each additional level). Insert the node into each level up to its height,
               updating forward pointers atomically.If the new node's height exceeds the current max level, extend the head node's
               levels.

               Concurrency: Uses compare-and-swap (CAS) operations for lock-free updates where possible, with minimal locking on
                            affected nodes.


         4. Deletion:

               Search for the node to delete.
               Mark the node as deleted (logical deletion) to allow concurrent readers to skip it.
               Update pointers in all levels where the node appears, using CAS for atomicity.
               Physical removal may happen lazily to avoid disrupting concurrent operations.


         5. Concurrency Mechanisms:

               Lock-Free Reads: Get, containsKey, and navigation methods don't acquire locks, using volatile variables and careful
                                ordering for visibility.

               Fine-Grained Locking for Writes: Writes (put, remove) use per-node locks or CAS to minimize contention, unlike
                                                Hashtable global lock.

               Probabilistic Balance: The random level assignment ensures the skip list remains balanced on average, with expected
                                      O(log n) height and operation time, even under concurrent modifications.

               No resizing like hash tables; it grows dynamically by adding nodes.


     This structure makes ConcurrentSkipListMap highly scalable, with performance comparable to TreeMap in single-threaded scenarios
     but superior in multithreaded ones due to reduced locking.


     - Use Cases

          ConcurrentSkipListMap is ideal for multi-threaded applications needing a sorted, navigable map with concurrent access.
          Common use cases include:

           1. Concurrent Sorted Caches: Storing time-series data (e.g., timestamps as keys) in a shared cache for multiple threads,
                                        such as in monitoring systems or stock trading platforms.

           2. Priority Queues in Threads: Implementing thread-safe priority-based task schedulers, where keys represent priorities and
                                          values are tasks.

           3. Shared Indexes: Building in-memory indexes for concurrent queries, like sorted user IDs in a chat server or event logs
                              by timestamp in logging frameworks.

           4. Range Queries in Parallel: Performing concurrent range searches, e.g., fetching all metrics between two dates in a
                                         multi-threaded analytics tool.

           5. Leaderboard Systems: Maintaining sorted scores in real-time multiplayer games or ranking systems, where multiple threads
                                   update and query rankings.

           6. Configuration Management: Storing sorted properties in distributed systems (e.g., Apache ZooKeeper-like setups) for
                                        concurrent reads/writes.

           7. Algorithmic Applications: In parallel algorithms requiring sorted maps, such as concurrent graph processing or stream
                                        processing in frameworks like Apache Flink.


          It's not suitable for unordered, high-speed access (use ConcurrentHashMap) or single-threaded apps where TreeMap suffices.

     - Properties

           Here’s a summary of the key properties of ConcurrentSkipListMap:

---------------------------|------------------------------------------------------------------------------------------------------------
  Property                 |             Description
---------------------------|------------------------------------------------------------------------------------------------------------
  Ordering                 |        Keys are sorted in ascending order (natural or via Comparator). Supports descending views via
                           |        descendingMap().
---------------------------|------------------------------------------------------------------------------------------------------------
  Null Handling            |        Disallows null keys and null values (throws NullPointerException).
---------------------------|------------------------------------------------------------------------------------------------------------
  Duplicates               |        No duplicate keys; putting a duplicate overwrites the value.
---------------------------|------------------------------------------------------------------------------------------------------------
  Thread Safety            |        Fully thread-safe for concurrent reads (lock-free) and writes (fine-grained locking/CAS). No external
                           |        synchronization needed.
---------------------------|------------------------------------------------------------------------------------------------------------
  Time Complexity          |        Expected O(log n) for put, get, remove, navigation methods (probabilistic). Worst-case O(n) but
                           |        unlikely.
---------------------------|------------------------------------------------------------------------------------------------------------
  Space Complexity         |        O(n log n) expected, due to multiple pointers per node in the skip list.
  -------------------------|--------------------------------------------------------------------------------------------------------------
  Iteration                |        Iterators are weakly consistent, allowing concurrent modifications without
                           |        ConcurrentModificationException Traverse in sorted order.
---------------------------|------------------------------------------------------------------------------------------------------------
  Interfaces Implemented   |        ConcurrentNavigableMap, ConcurrentMap, NavigableMap, SortedMap, Map, Serializable.
---------------------------|------------------------------------------------------------------------------------------------------------
  Backing Structure        |        Skip list (multi-layered sorted linked list with probabilistic levels).
---------------------------|------------------------------------------------------------------------------------------------------------
  Scalability              |        Excellent for high concurrency; reads are non-blocking, writes minimize locks. Better than
                           |         synchronized TreeMap.
---------------------------|------------------------------------------------------------------------------------------------------------
  Serialization            |        Serializable for persistence, but concurrent state may not be preserved exactly.
---------------------------|------------------------------------------------------------------------------------------------------------


  - Importance in Java

         ConcurrentSkipListMap is essential in Java's concurrency utilities, providing a scalable, thread-safe sorted map that bridges
         the gap between ordered data structures and multithreaded programming. Its importance includes:

             1. Concurrent Ordered Data Handling: It enables efficient sorted operations in parallel environments, outperforming
                                                  synchronized wrappers around TreeMap (which lock the entire map) by using lock-free
                                                  reads and minimal write locks.

             2. Performance and Scalability: Probabilistic O(log n) operations make it suitable for large-scale systems, with better
                                             throughput in multicore setups compared to tree-based alternatives under contention.

             3. Standardization for Concurrency: As part of the java.util.concurrent package since Java 6, it standardizes concurrent
                                                 sorted maps, integrating seamlessly with other concurrent collections and reducing
                                                 boilerplate synchronization code.

             4. Real-World Applications: Used in distributed systems (e.g., Hazelcast for in-memory data grids), real-time analytics
                                         (e.g., in Apache Storm or Flink for sorted streams), and enterprise frameworks (e.g., Spring
                                         for concurrent configurations), where sorted, shared data is accessed by multiple threads.

             5. Reliability in Concurrent Scenarios: Atomic operations and weakly consistent views prevent race conditions, making it
                                                     reliable for high-availability systems without sacrificing speed.

             6. Educational Value: Illustrates advanced concepts like skip lists, probabilistic data structures, and lock-free
                                   programming, aiding developers in designing efficient concurrent applications.


      Without ConcurrentSkipListMap, developers would face performance issues with synchronized sorted maps or need custom
      implementations, increasing complexity and potential bugs in concurrent code.*/ //Concurrent SkipList Map