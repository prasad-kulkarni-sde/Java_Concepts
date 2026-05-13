package Java_Collections;

public class Java0_Collections_Intro {
}

/*

    1. The Java Collections Framework (JCF) is a unified architecture in Java (located in the java.util package) for representing and manipulating
       collections of objects. A "collection" is a group of objects stored together, such as a list of names, a set of unique IDs, or a map of
       key-value pairs. The JCF provides:

            i.   Interfaces: Standardized contracts for collections (e.g., List, Set, Map).
            ii.  Implementations: Concrete classes for these interfaces (e.g., ArrayList, HashSet, HashMap).
            iii. Algorithms: Utility methods in the Collections class for tasks like sorting, searching, and synchronization.

    2. The JCF simplifies data structure management by offering reusable, type-safe, and optimized implementations for common use cases, such
        as storing, retrieving, and manipulating data.

    3. The Java Collections Framework (JCF) was introduced in Java 1.2 to address the limitations of earlier data structure implementations
        (e.g., Vector, Hashtable) and provide a standardized, efficient, and flexible way to handle collections of objects. The key reasons for its
         need are:

        1. Standardization: Before JCF, developers used ad-hoc data structures like arrays, Vector, or custom implementations, leading to
                            inconsistent APIs and interoperability issues. JCF provides a unified architecture with standard interfaces and
                            implementations.

        2. Flexibility: It offers a variety of data structures (e.g., lists, sets, maps, queues) to suit different use cases, such as ordered lists,
                        unique elements, or key-value mappings.

        3. Reusability: JCF provides reusable, well-tested implementations, reducing the need to write custom data structures.

        4. Performance: Optimized implementations (e.g., ArrayList, HashMap) are designed for efficiency in common operations like insertion,
                        retrieval, and traversal.

        5. Interoperability: Standard interfaces allow collections to work seamlessly with each other and with Java’s APIs (e.g., streams, sorting).

        6. Extensibility: Developers can extend or implement JCF interfaces to create custom collections while maintaining compatibility.

        7. Support for Modern Features: Since Java 8, JCF integrates with features like streams and lambda expressions, enabling functional-style
                                        programming.

                                                      Iterable<T>
                                                           |
                                                      Collection<E>
                                             _____________|______________
                                            |             |             |
                                           List<E>      Set<E>      Queue<E>
                                            |             |             |
                                        ArrayList     HashSet       PriorityQueue
                                        LinkedList    TreeSet       LinkedList
                                        Vector        ...           ArrayDeque

                                              Map<K,V> (separate branch)
                                                      |
                                                   HashMap, TreeMap, ...
----------------------------------------------------------------------------------------------------------------------------

    1. Iterable Interface

       A. Package: java.lang

       B. Purpose: The Iterable<T> interface is the root of the Java Collections Framework hierarchy. It enables objects to be iterated over
                   using a for-each loop or an iterator.

       C. Key Method:
             i. Iterator<T> iterator(): Returns an iterator to traverse the elements of the implementing collection.
             ii. Since Java 8, it also includes a default method: forEach(Consumer<? super T> action) for performing an action on each element.

       D. Role: Any class implementing Iterable can be used in a for-each loop (e.g., for (Type t : collection)). It’s a super-interface for all
                collections in Java.

       E. Implementers: All collection classes (e.g., List, Set, Queue) and other classes like arrays (via array-specific handling in Java) implement
                        this interface either directly or indirectly.


   2. Collection Interface

       A. Package: java.util

       B. Purpose: The Collection<E> interface is the root interface for most collections in the Java Collections Framework (except for Map,
                   which has its own hierarchy). It defines the basic operations for a collection of objects.

       C. Extends: Iterable<E>, so all collections are iterable.

       D. Key Methods:
            i. Add/Remove: add(E e), addAll(Collection<? extends E> c), remove(Object o), removeAll(Collection<?> c), clear()
            ii. Query: size(), isEmpty(), contains(Object o), containsAll(Collection<?> c)
            iii. Iteration: Inherits iterator() from Iterable
            iv. Bulk Operations: toArray(), toArray(T[] a)
            v. Stream Support (Java 8+): stream(), parallelStream()

       E. Role: Provides a common interface for manipulating groups of objects, such as lists, sets, and queues, with shared functionality.


    3. Description of Core Subinterfaces:

       i. List:

               Ordered collection.
               Allows duplicates.
               Index-based access.
               Classes: ArrayList, LinkedList, Vector, Stack

      ii.  Set:

              Unordered collection.
              No duplicates allowed.
              Classes: HashSet, LinkedHashSet, TreeSet
              SortedSet<e></e>: Maintains elements in sorted order (e.g., TreeSet).
              NavigableSet<e></e>: Adds navigation methods (e.g., TreeSet).

      iii. Queue:

              Ordered collection designed for holding elements prior to processing.
              Typically used for FIFO operations or priority-based processing.
              Classes: PriorityQueue, Deque: Double-ended queue (e.g., ArrayDeque, LinkedList).
                       BlockingQueue: Thread-safe queue for concurrent programming (e.g. LinkedBlockingQueue)

     4. Map<K, V> (java.util)

             Not a sub-interface of Collection, but part of the Collections Framework.
             Represents key-value mappings.
             Sub-interfaces:
                              SortedMap<K, V>: Maintains keys in sorted order (e.g., TreeMap`).
                              NavigableMap<K, V>: Adds navigation methods (e.g., TreeMap`).
                              ConcurrentMap<K, V>: Thread-safe map (e.g., ConcurrentHashMap`).
            Related interfaces:
                              Map.Entry<K, V>: Represents a key-value pair in a map.



     5. **Concrete Implementations**:

            - **List**:
              - `ArrayList`: Resizable array-based list.
              - `LinkedList`: Doubly-linked list, also implements `Deque`.
              - `Vector`: Synchronized resizable array (legacy).

            - **Set**:
              - `HashSet`: Unordered, hash-based set.
              - `LinkedHashSet`: Maintains insertion order.
              - `TreeSet`: Sorted set using a red-black tree.

            - **Queue**:
              - `PriorityQueue`: Priority-based queue.
              - `ArrayDeque`: Double-ended queue.
              - `LinkedBlockingQueue`: Thread-safe queue.

            - **Map**:
              - `HashMap`: Hash-based map.
              - `LinkedHashMap`: Maintains insertion order.
              - `TreeMap`: Sorted map.
              - `ConcurrentHashMap`: Thread-safe map.

        6. Utility Class: Collections

              - The Collections class provides static methods for manipulating collections, such as:
              - sort(List<T>): Sorts a list.
              - reverse(List<T>): Reverses a list.
              - shuffle(List<T>): Randomizes order.
              - synchronizedCollection(Collection<T>): Creates a thread-safe collection.
              - unmodifiableCollection(Collection<T>): Creates an immutable view.

### **Key Points in the Hierarchy**
- **Iterable** is the top-level interface, enabling iteration for all collections.
- **Collection** provides general-purpose methods for manipulating groups of objects.
- **List**, **Set**, and **Queue** specialize the `Collection` interface for specific use cases (ordered, unique, or FIFO).
- **Map** is separate but integrates with the framework via methods like `entrySet()` (returns a `Set<Map.Entry<K, V>>`).
- **Utility Class**: The `Collections` class (java.util) provides static methods for operations like sorting (`Collections.sort`),
                      reversing (`Collections.reverse`), and wrapping collections for synchronization (`Collections.synchronizedCollection`).


*/
