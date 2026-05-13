package Java_Collections;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class Java_67_Copy_On_Write_Array_Set {
    public static void main(String[] args) {
        Set<Integer> set= new CopyOnWriteArraySet<>();
        set.add(25);
        set.add(45);
        set.add(255);
        for(int i:set){
            System.out.println(i);
            set.add(555);
        }
        System.out.println(set);
    }
}

/*
       1. CopyOnWriteArraySet is a thread-safe implementation of the Set interface in the java.util.concurrent package. It is
          designed for use in multithreaded environments where reads (e.g., iteration, contains checks) are far more frequent
          than writes (e.g., add, remove). It is backed by a CopyOnWriteArrayList, ensuring thread safety by creating a new
          copy of the underlying array for each mutative operation. This makes it particularly suitable for scenarios with high
          read concurrency and infrequent modifications.

       2. Properties of CopyOnWriteArraySet

        - Thread-Safe: CopyOnWriteArraySet is fully thread-safe, allowing concurrent access without external synchronization.
                       It is optimized for read-heavy workloads.

        - No Duplicates: As a Set, it ensures that no duplicate elements are stored (based on equals()).

        - Null Elements Allowed: Unlike ConcurrentSkipListSet, it permits null elements, as it does not rely on ordering
                                 comparisons.

        - Unsorted: Elements are not maintained in any specific order (unlike ConcurrentSkipListSet or TreeSet, which are sorted).
        - Copy-on-Write Semantics: Any mutative operation (add, remove, etc.) creates a new copy of the underlying array,
                                   leaving the original unchanged. This ensures that reads and iterations are not affected by
                                   concurrent modifications.

        - Snapshot Iterators: Iterators reflect the state of the set at the time they were created and are not affected by
                              subsequent modifications (weakly consistent). Iterators do not throw ConcurrentModificationException.

        - Not Synchronized for Reads: Read operations (e.g., contains, iteration) are lock-free, providing high performance for
                                       concurrent reads.

        - Serializable: Supports serialization for persistence.

        - Fail-Safe Iterators: Iterators are immutable snapshots, allowing safe iteration even during concurrent modifications.

----------------------------------------------------------------------------------------------------------------------------------

    - Internal Implementation

            CopyOnWriteArraySet is implemented as a wrapper around a CopyOnWriteArrayList. The key aspects of its internal
            implementation are:

            Backing Array: Internally, it uses a CopyOnWriteArrayList, which stores elements in an array. The set ensures
                           uniqueness by checking for duplicates during add operations (using equals()).

            Copy-on-Write Mechanism:

                   - For mutative operations (add, remove, addAll, etc.), a new copy of the underlying array is created with
                     the changes applied.

                   - The operation is performed under a lock (ReentrantLock) to ensure thread safety during the copy process.

                   - Once the new array is created, the reference to the backing array is atomically updated, ensuring that
                     readers see either the old or new state consistently.


            Immutable Snapshot for Reads: Read operations and iterators access the current array reference without locking, as
                                          the array is immutable during their lifetime. Iterators work on a snapshot of the array
                                          at creation time.

            Memory Usage: Each modification creates a new array copy, which can be memory-intensive for large sets or frequent
                          updates.

            This design prioritizes read performance at the cost of slower writes, making it ideal for scenarios where
            modifications are rare.

------------------------------------------------------------------------------------------------------------------------------

     - Uses of CopyOnWriteArraySet

         CopyOnWriteArraySet is best suited for scenarios where:

             - Read-Heavy Workloads: The application has many concurrent reads (e.g., iteration, contains checks) and infrequent
                                     writes.

             - Small Sets: The set size is relatively small, as the copy-on-write mechanism can be costly for large datasets.

             - Event Listeners or Observers: Commonly used to maintain a set of listeners or subscribers, where additions/removals
                                             are rare, but iteration (to notify listeners) is frequent.

             - Thread-Safe Iteration: When you need to iterate over a set without worrying about concurrent modifications or
                                      locking.

             - Immutable Snapshots: When you want iterators to operate on a consistent snapshot of the set, unaffected by
                                    concurrent changes.

        - Example Use Cases:

             - Storing a set of event listeners in a multi-threaded application (e.g., UI frameworks or server applications).
             - Managing a set of active user sessions in a server, where reads (checking session validity) are frequent, and
               updates are rare.
             - Maintaining a set of configuration flags or settings that are read often but modified infrequently.

------------------------------------------------------------------------------------------------------------------------------

Time Complexity

The time complexity of CopyOnWriteArraySet operations reflects its array-based implementation and copy-on-write strategy:

Add (add): O(n) – Checks for duplicates by scanning the array (O(n)) and creates a new array copy (O(n)).
Remove (remove): O(n) – Scans the array to find the element and creates a new array without it.
Search (contains): O(n) – Linear search through the array to check for the element.
Size (size): O(1) – Returns the length of the backing array.
Iteration: O(n) – Iterates over the array snapshot, with no locking overhead.
Bulk Operations (addAll, removeAll, retainAll): O(n*m), where n is the size of the set and m is the size of the input collection, due to duplicate checks and array copying.
Clear (clear): O(1) – Creates a new empty array.

Space Complexity: O(n) – For storing n elements in the array, with temporary O(n) overhead during modifications due to copying.
The copy-on-write approach makes writes expensive but reads extremely fast, especially for iteration, as no locking is required.

-------------------------------------------------------------------------------------------------------------------------------

Why Preferred Over ConcurrentSkipListSet?

CopyOnWriteArraySet is preferred over ConcurrentSkipListSet in specific scenarios due to its unique characteristics:

       Read-Heavy Workloads:

              CopyOnWriteArraySet excels in environments where reads (iteration, contains) dominate, as these operations are
              lock-free and extremely fast (O(1) for accessing elements, O(n) for scanning). ConcurrentSkipListSet has O(log n)
              for reads due to skip list traversal.

              Example: Maintaining a set of event listeners where iteration (to notify listeners) is frequent, but
                       additions/removals are rare.

       Snapshot Iterators:

               Iterators in CopyOnWriteArraySet provide a consistent snapshot of the set at creation time, unaffected by concurrent
               modifications. This is ideal for applications needing stable iteration, such as broadcasting events to listeners.

               ConcurrentSkipListSet iterators are weakly consistent but may reflect some (not all) concurrent changes, which can
               be less predictable.


       Small Set Sizes:

               For small sets, the O(n) cost of copying in CopyOnWriteArraySet is negligible, and the simplicity of the array-based
               structure reduces overhead compared to the more complex skip list in ConcurrentSkipListSet.

               ConcurrentSkipListSet is better for larger datasets or when logarithmic performance is critical.

       No Sorting Requirement:

               If the application does not need sorted elements, CopyOnWriteArraySet avoids the overhead of maintaining a sorted
               order, unlike ConcurrentSkipListSet, which is designed for sorted data.

               Example: A set of unique configuration flags where order is irrelevant.

       Null Support:

               CopyOnWriteArraySet allows null elements, while ConcurrentSkipListSet does not, due to its reliance on comparisons
               for ordering.

       Simpler Implementation for Reads:

               The array-based structure of CopyOnWriteArraySet is simpler for read operations, as it avoids the navigation
               overhead of a skip list. This can lead to better cache locality and performance for small sets.

       When Not Preferred:

              - Write-Heavy Workloads: ConcurrentSkipListSet is more efficient for frequent modifications (O(log n) vs. O(n)), as
                                       it avoids copying the entire structure.

              - Sorted Data Needs: If sorting or navigational operations (e.g., ceiling, floor) are required, ConcurrentSkipListSet
                                   is the better choice, as CopyOnWriteArraySet is unsorted.

              - Large Sets: The copy-on-write mechanism becomes costly for large sets, whereas ConcurrentSkipListSet scales better
                            with size due to its logarithmic complexity.

              - Navigational Queries: ConcurrentSkipListSet supports efficient range queries and navigational methods, which
                                      CopyOnWriteArraySet lacks.*/