package Java_Collections;

import java.util.HashSet;
import java.util.Set;

public class Java_62_HashSet {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);

        System.out.println(set.size());
        System.out.println(set.contains(6));
        System.out.println(set.remove(1));
        System.out.println(set);
     


    }
}

/*
     1. The Set interface in Java is part of the Java Collections Framework (in the java.util package) and extends the Collection
        interface. It represents a collection of unique elements, modeling the mathematical concept of a set. Unlike lists, sets do
        not allow duplicate elements, and most implementations do not guarantee any specific order of elements (though some do, like
        sorted or insertion-order sets).

     - Key characteristics:

           1. No duplicates: If you try to add an element that's already present, the operation is ignored (returns false for add()).

           2. Unordered by default: Elements are not indexed, so you can't access them by position (no get(int index) method).

           3. Null elements: Most implementations allow at most one null element (e.g., HashSet does, but TreeSet does not if the
                             comparator doesn't handle nulls).

           4. Not thread-safe: Basic implementations like HashSet are not synchronized; for concurrency, use Collections.synchronizedSet()
                               or concurrent alternatives like CopyOnWriteArraySet.

           5. Backed by hash tables or trees: Performance depends on the implementation (e.g., O(1) average-time complexity for
                                              add/remove/contains in HashSet).

           The Set interface is generic (Set<E>), allowing type-safe collections (e.g., Set<String>).


    - Properties (Characteristics) of Set

          A. Uniqueness: Ensures all elements are distinct based on equals() and hashCode() methods (for hash-based sets) or a
                         Comparator (for sorted sets).

          B. Immutability options: You can create unmodifiable sets using Set.of() (Java 9+) or Collections.unmodifiableSet().

          C. Size flexibility: Sets can grow dynamically, limited only by memory.

          D. Iteration: Supports iteration via Iterator, enhanced for-loops, or streams (Java 8+), but order is implementation-dependent.

          E. No positional access: Lacks methods for indexing, insertion at specific positions, or random access.

          F. Equality: Two sets are equal if they contain the same elements (ignoring order), per equals().

 */ // Set Interface

/*   1. HashSet is a concrete class in Java's Collections Framework (part of java.util package) that implements the Set interface. It
        extends AbstractSet and is backed by a hash table, specifically an instance of HashMap under the hood.

     2. The primary purpose of HashSet is to store a collection of unique elements with no duplicates allowed. Unlike ordered
        collections like lists, HashSet does not maintain any specific order of elements (insertion order or sorted order), making
        it suitable for scenarios where fast lookups and uniqueness are prioritized over ordering.

    - Key features:

         - Uniqueness: Elements are unique based on equals() and hashCode() methods. Adding a duplicate returns false and doesn't modify
                       the set.
         - Null support: Allows one null element.
         - Generics: Supports type safety, e.g., HashSet<String>.
         - Capacity and growth: Starts with an initial capacity (default 16) and load factor (default 0.75). When the number of elements
                                exceeds capacity * load factor, it resizes (doubles capacity) and rehashes elements.
         - Iteration: Order is unpredictable and may change over time due to resizing.

    HashSet is not thread-safe; for concurrent access, wrap it with Collections.synchronizedSet(new HashSet<>()) or use
    CopyOnWriteArraySet for read-heavy scenarios.


    - Properties (Characteristics) of HashSet

        - Unordered: Elements are stored based on hash codes, so iteration order is not guaranteed and can vary.
        - Duplicate rejection: Relies on the element's hashCode() for bucket placement and equals() for comparison within buckets.
        - Null allowance: Permits a single null (stored in bucket 0).
        - Dynamic sizing: Automatically resizes when load factor is exceeded, but this can be expensive (O(n) time for rehashing).
        - Immutability options: Can be made unmodifiable via Collections.unmodifiableSet().
        - Serialization: Implements Serializable and Cloneable.
        - Fail-fast iterators: Modifying the set during iteration throws ConcurrentModificationException.
        - No positional access: No indexing; elements are accessed via iterators or streams.

      For custom objects, always override equals() and hashCode() properly to avoid unexpected behavior (e.g., duplicates if
      hashCode() is inconsistent with equals()).


   - Internal Working of HashSet

        HashSet uses a HashMap<E, Object> internally, where each element is stored as a key in the map, and the value is a dummy
        object (a constant PRESENT). This leverages HashMap's hashing mechanism without needing actual values.

      - Hashing Mechanism:

          When adding an element e, compute its hash code: int hash = e.hashCode().
          To reduce collisions, Java applies a supplemental hash function: hash = (hash ^ (hash >>> 16)) (for better distribution).
          Determine the bucket index: index = hash & (capacity - 1) (capacity is a power of 2).


      - Collision Handling:

        -  Buckets are arrays of nodes (linked lists).
        -  If the bucket is empty, add the element.
        -  If not, traverse the linked list using equals() to check for duplicates.
        -  In Java 8+, if a bucket's linked list exceeds 8 nodes (TREEIFY_THRESHOLD) and total capacity >= 64, it converts to a
           red-black tree for O(log n) lookups instead of O(n).
        - Trees revert to lists if nodes drop below 6 (UNTREEIFY_THRESHOLD).

     - Operations:

         - Add: Compute hash, find bucket, check for existing (via equals()). If new, add to list/tree.
         - Remove/Contains: Similar hash computation, then search in the bucket.
         - Resize: When size > capacity * loadFactor, double capacity, rehash all elements into new table.

   - This design ensures average-case constant time operations, assuming good hash distribution. Poor hashCode() implementations can
     lead to worst-case linear time.


     - Time Complexities

        Assuming a good hash function (even distribution, few collisions):

        Average Case (amortized):

              add(E e): O(1)
              remove(Object o): O(1)
              contains(Object o): O(1)
              size(): O(1)
              addAll(Collection c): O(m) where m is size of c (O(1) per element)
              Iteration (via iterator or stream): O(n) for n elements


        Worst Case:

             If all elements hash to the same bucket (e.g., poor hashCode()), operations degrade to O(n) (linked list traversal).
             With treeification (Java 8+), worst-case becomes O(log n) per operation in collision-heavy buckets.
             Resizing: O(n) occasionally, but amortized O(1) per insertion.



      - Space complexity: O(n) for elements, plus overhead for buckets (typically 1.33x due to load factor).


   - Use Cases for HashSet

        HashSet shines in scenarios requiring fast membership checks and uniqueness without order:

          - Deduplication: Remove duplicates from a list or stream. Example: Set<String> uniqueWords = new HashSet<>(Arrays.asList(words))

          - Membership Testing: Quickly verify if an item exists, e.g., in validation (unique usernames) or algorithms
                                (visited nodes in BFS/DFS graphs).

          - Set Operations: Efficient union (addAll), intersection (retainAll), difference (removeAll). Use case: Comparing datasets,
                            like finding unique tags in user profiles.

          - Caching Keys: Store unique identifiers or flags for quick lookups, e.g., processed IDs in batch jobs.

          - Filtering in Data Processing: In streams: list.stream().filter(set::contains).collect(Collectors.toList()); for
                                          intersection-like operations.

          - Avoiding Duplicates in Real-Time: E.g., tracking unique IP addresses in a log analyzer.

       Avoid HashSet if order matters (use LinkedHashSet) or sorting is needed (use TreeSet). For very large sets with poor hashing,
       consider alternatives to mitigate collisions.*/  // HashSet



