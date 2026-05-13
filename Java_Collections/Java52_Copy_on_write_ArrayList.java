package Java_Collections;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Java52_Copy_on_write_ArrayList {
    public static void main(String[] args) {
        List<Integer> list1= new CopyOnWriteArrayList<>();
        list1.add(45);
        list1.add(7);
        list1.add(1,18);
        list1.add(2,333);

        list1.remove(2);

        for (int i : list1) {
            System.out.println(i);

            if (i==45){
                list1.add(63);
            }
        }
        System.out.println(list1);
        //we can do right and read operation in same thread using this type of array, if there has been arraylist here
        // we would've seen an error
    }
}

/*

    1. CopyOnWriteArrayList is a thread-safe variant of ArrayList found in the java.util.concurrent package. It implements the
       List interface and is designed for use in multithreaded environments where reads vastly outnumber writes. The key feature
       is that every time the list is modified (add, set, remove, etc.), a fresh copy of the underlying array is created. This
       allows safe iteration without locking and prevents ConcurrentModificationException during concurrent reads and writes

    2. This means that whenever a mutative operation (such as adding, removing, or updating an element) is performed, the
       underlying array that stores the elements is copied entirely, and the modification is applied to the new copy. The original
       array remains unchanged, allowing any ongoing read operations or iterations to proceed without interference or the need
       for locks.

  - Properties

         1. Thread Safety: All mutative operations occur on a newly created array, so readers see a consistent snapshot, and
                           concurrent modifications do not affect iterators.

         2. No Locking for Reads: Read operations do not require locks and can proceed concurrently.

         3. Immutability during Iteration: Iterators work on snapshots; updates after creating an iterator do not affect ongoing
                                           iteration.

         4. Part of Java Collections Framework: Implements interfaces like Serializable, Cloneable, Iterable, List, and RandomAccess.

         5. Allows Nulls, Duplicates, and Heterogeneous Objects: Like most lists in Java.

  - Methods and Their Time Complexity

      Method	               Description	                     Time Complexity
      add(E e)	            Adds element at end	                 O(n) (copy array)
      add(int index, E e)	Inserts element at index             O(n)
      remove(int index)	    Removes element at index	         O(n)
      get(int index)	    Gets element at index	             O(1)
      set(int index, E e)	Replaces element at index	         O(n) (copy array)
      contains(Object o)	Checks for element presence	         O(n)
      size()	            Returns number of elements	         O(1)
      iterator()	        Returns immutable snapshot iterator	 O(1)

      Modification methods like add, set, remove are costly (O(n)), as each creates a fresh copy of the underlying array. Read-only
      methods (get, size) are fast, O(1), as they directly access the array

   - Pros Over Other Collections

           1. Thread-safe Reads: No need for external synchronization. Readers never block, making it highly efficient for read-heavy
                                 scenarios (e.g., caches, observer lists).

           2. Safe Iteration: No ConcurrentModificationException—iterators work on a snapshot, so the list can be safely modified
                              during iteration.

           3. Simple Concurrency Model: Writers copy the array, so readers always see a stable version with no contention.

   - Cons Compared to Other Collections

          1. Write Performance: Every modifying operation (add, set, remove) copies the entire list, which is expensive and not
                                suitable for write-heavy or large lists.

          2. Memory Usage: Copying the array on each write increases memory consumption, especially for large lists or frequent
                           modifications.

          3. Iterator Limitations: Iterators cannot remove/add/set elements—these methods throw UnsupportedOperationException.

          4. Not for Bulk Operations: Bulk writes are highly inefficient. Use alternatives like ConcurrentLinkedQueue or
                                      synchronizedList if your use case is write-heavy.

    - When to Use CopyOnWriteArrayList?

         - Use it when the majority of accesses are reads and modifications are rare.
          
         - Best suited for observer lists, event listeners, and caches in concurrent environments.

         - Avoid it for write-heavy or large lists due to copy-on-write overhead.                                  */