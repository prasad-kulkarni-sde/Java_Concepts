package Java_Collections;
import java.util.*;

public class Java_59_TreeMap {
    public static void main(String[] args) {
        SortedMap<Integer,String> map= new TreeMap<>();
        map.put(77,"Prasad");
        map.put(2,"pia");
        map.put(24,"Papa");
        map.put(0,"Mom");

        System.out.println(map.reversed());
        System.out.println(map);

        System.out.println(map.headMap(24));
        System.out.println(map.tailMap(2));
        System.out.println(map.subMap(24,77));
        System.out.println(map.reversed().firstKey());
        System.out.println(map.lastKey());

        NavigableMap<Integer,String> map2= new TreeMap<>();

        map2.put(77,"Prasad");
        map2.put(2,"pia");
        map2.put(24,"Papa");
        map2.put(0,"Mom");

        System.out.println("methods in navigable map");
        System.out.println(map2);
        System.out.println(map2.ceilingEntry(5));
        System.out.println(map2.ceilingKey(5));
        System.out.println(map2.descendingMap());
        System.out.println(map2.floorKey(23));
        System.out.println(map2.floorEntry(23));
        System.out.println(map2.higherEntry(77));
        System.out.println(map2.higherKey(0));

    }
}

/*      1. A TreeMap in Java is a class that implements the NavigableMap interface (which extends SortedMap and Map) from the
           Java Collections Framework in the java.util package. It is essentially a map (key-value store) where the keys are
           stored in a sorted order, either using their natural ordering (via Comparable interface) or a custom Comparator
           provided at creation time. Unlike a HashMap, which uses hashing for O(1) average-case access, TreeMap maintains
           order and allows operations like range searches.

        2. TreeMap is backed by a self-balancing binary search tree (specifically, a Red-Black tree), ensuring that operations
           like insertion, deletion, and search are efficient with O(log n) time complexity.

       - Use Cases

            TreeMap is particularly useful in scenarios where order matters and you need to perform operations on sorted data.
            Common use cases include:

                  1. Sorted Dictionaries or Catalogs: Maintaining a collection of items sorted by key, such as a phone book
                                                      sorted by names or a product catalog sorted by price.

                  2. Range Queries: Fetching subsets of data within a key range, e.g., finding all employees with salaries
                                    between $50,000 and $100,000.

                  3. Priority-Based Processing: Simulating priority queues or heaps where elements need to be processed in
                                                order (though PriorityQueue is more specialized for this).

                  4. Caching with Eviction Policies: Implementing least-recently-used (LRU) caches where entries are ordered
                                                     by access time.

                  5. Data Analysis and Reporting: Sorting and navigating through time-series data, like stock prices over
                                                  dates, for quick min/max or submap extraction.

                  6. Algorithmic Problems: In competitive programming or algorithms requiring sorted maps, such as finding the
                                           k-th smallest element or merging intervals.

           It's not ideal for scenarios where order doesn't matter and you prioritize constant-time access (use HashMap
           instead) or when dealing with very large datasets where sorting overhead is undesirable.

      - Method of Implementation


     TreeMap is implemented internally using a Red-Black tree, a type of self-balancing binary search tree (BST). Here's
     a high-level overview of how it's implemented:

      1. Node Structure: Each entry in the TreeMap is represented as a node in the tree. A node contains:

          - The key (must be comparable or use a Comparator).
          - The value associated with the key.
          - References to left and right child nodes.
          - A color (red or black) for balancing, as per Red-Black tree rules.
          - Parent reference for navigation.


     2. Insertion:

          - Start from the root and traverse the tree based on key comparisons (left if smaller, right if larger).
          - Insert the new node as a red leaf.
          - Re-balance the tree if needed by rotating nodes (left/right rotations) and recoloring to maintain Red-Black
            properties (no two reds in a row, equal black heights on paths).


    3. Deletion:

          - Find the node to delete via search.
          - Handle cases: leaf node, one child, or two children (replace with successor).
          - Re-balance by fixing colors and rotating to preserve tree balance.


   4. Search and Navigation:

          - Binary search traversal for get/put/remove.
          - Methods like floorKey, ceilingKey, headMap, tailMap, and subMap use tree traversal to efficiently find ranges or
            nearest keys.


   5. Balancing Rules (Red-Black Properties):

         - Root is always black.
         - Red nodes have black children.
         - Every path from a node to its leaves has the same number of black nodes.
         - This ensures the tree height is at most 2*log(n+1), guaranteeing O(log n) operations.



     The implementation is not thread-safe by default; for concurrent access, wrap it with
     Collections.synchronizedSortedMap(). TreeMap does not use hashing; everything relies on comparisons.


     - Properties


Property                                      Description
---------------------------------------------------------------------------------------------------------------------------
Ordering               |     Keys are always sorted (ascending by default). Supports natural order or custom Comparator.
---------------------------------------------------------------------------------------------------------------------------                       |
Null Handling          |     Null keys are not allowed (throws NullPointerException). Null values are permitted.
---------------------------------------------------------------------------------------------------------------------------                       |
Duplicates             |     Duplicate keys are not allowed; putting a duplicate overwrites the value.
---------------------------------------------------------------------------------------------------------------------------                       |
Thread Safety          |     Not synchronized; use Collections.synchronizedSortedMap(new TreeMap<>()) for multithreaded
                       |     environments.
---------------------------------------------------------------------------------------------------------------------------                       |
Time Complexity        |     O(log n) for put, get, remove, containsKey. O(1) for size, isEmpty. Range operations
                       |     like subMap are O(log n + k) where k is the number of elements in the range.
---------------------------------------------------------------------------------------------------------------------------                      |
Space Complexity       |     O(n) for n entries, due to tree nodes.
---------------------------------------------------------------------------------------------------------------------------                       |
Iteration              |     Iterators traverse in sorted key order (in-order traversal). Fail-fast on concurrent
                       |     modifications.
---------------------------------------------------------------------------------------------------------------------------                       |
Interfaces Implemented |     Map, SortedMap, NavigableMap, Cloneable, Serializable.
---------------------------------------------------------------------------------------------------------------------------                       |
Backing Structure      |     Red-Black tree (self-balancing BST).
---------------------------------------------------------------------------------------------------------------------------                       |
Views                  |     Provides views like keySet(), values(), entrySet() which reflect changes to the map.
                       |    Navigable views like descendingMap() for reverse order.
---------------------------------------------------------------------------------------------------------------------------

   - Importance in Java

        TreeMap is important in Java because it fills a critical gap in the Collections Framework by providing an ordered map
        implementation, which is essential for applications requiring sorted data without manual sorting. Its importance
        stems from:

          1. Efficiency in Ordered Operations: In scenarios where data must be kept sorted (e.g., databases, search engines),
                                               TreeMap offers logarithmic time guarantees, making it more efficient than
                                               sorting arrays/lists repeatedly.

          2. Standardized API: As part of the core Java API since JDK 1.2, it promotes code reusability and interoperability
                               with other collections (e.g., converting to/from lists or sets).

          3. Algorithmic Flexibility: Enables advanced features like navigational methods (floor, ceiling, higher, lower),
                                      which are crucial in algorithms for closest matches, range-based processing, or binary
                                      search-like operations on maps.

          4. Real-World Applications: Widely used in frameworks like Spring (for sorted properties), Android development
                                      (for ordered preferences), and big data tools (e.g., Hadoop's sorted maps for reducers).

          5. Educational Value: Teaches concepts like balanced trees, comparators, and map interfaces, helping developers
                                understand data structures.

          6. Performance Balance: Bridges the gap between unsorted maps (HashMap) and fully ordered structures, avoiding the
                                  O(n) pitfalls of linked lists while providing order without full array sorting overhead.
*/ //TreeMap

/*   1. A NavigableMap in Java is an interface defined in the java.util package, introduced in Java 6 (JDK 1.6). It extends
        the SortedMap interface, which itself extends Map, adding navigation methods that allow efficient traversal and
        retrieval of entries based on their relative positions in the sorted order of keys.

     2. This makes it possible to find the closest matches for a given key, such as the floor (largest key less than or equal
        to), ceiling (smallest key greater than or equal to), lower (largest key strictly less than), or higher (smallest key
        strictly greater than) a specified key.

     3. NavigableMap maintains keys in a sorted order, either using the natural ordering ofz keys (via Comparable) or a custom
        Comparator. It also provides descending views and navigable sub maps. The primary implementation of NavigableMap is
        TreeMap, though other classes like ConcurrentSkipListMap (for concurrent access) also implement it.

     4. Unlike a basic Map or even SortedMap, NavigableMap emphasizes bidirectional navigation and range operations, making
        it more versatile for ordered data manipulation.


    - Use cases

       NavigableMap is ideal for applications requiring ordered key navigation, range queries, or closest-match lookups.
       Common use cases include:

          1. Range-Based Searches: Retrieving subsets of data within key ranges, such as finding all log entries between two
                                   timestamps or products in a price range.

          2. Nearest Neighbor Queries: In scenarios like autocomplete suggestions (finding the closest word prefix) or
                                       geographic applications (finding the nearest location by coordinate keys).

          3. Priority Scheduling: Managing tasks or events sorted by priority or time, where you need to poll the next
                                  (higher/lower) item efficiently.

          4. Caching Mechanisms: Implementing ordered caches like LRU with time-based eviction, using keys as access
                                 timestamps and navigating to oldest/newest entries.

          5. Data Structures in Algorithms: In competitive programming for problems involving sorted maps with floor/ceiling
                                            operations, such as finding the median in a stream or handling interval trees.

          6. Database-Like Operations: Simulating indexed queries in memory, e.g., in embedded systems or small-scale data
                                       processing where SQL is overkill.

          7. Financial Applications: Handling sorted trade orders by price, quickly finding the next best bid/ask.

       It's not suitable for unordered, high-throughput access (use HashMap) or when synchronization is needed without
       additional wrapping (though ConcurrentNavigableMap extensions exist).*/ // NavigableMaps

/*   The SortedMap interface in Java is part of the java.util package and extends the Map interface. It ensures that its
     keys are maintained in a sorted order, either according to their natural ordering (if they implement Comparable) or
     using a custom Comparator provided at the time of creation.

     This makes SortedMap suitable for applications where the order of keys is important, unlike HashMap, which is unordered.
      The primary implementation of SortedMap in Java is TreeMap, which uses a Red-Black tree to maintain sorted order, and
      ConcurrentSkipListMap is another implementation designed for concurrent access.

   - SortedMap is useful in scenarios where maintaining a sorted order of keys is necessary. Key use cases include:

       1. Ordered Data Storage: Storing key-value pairs where keys need to be accessed or iterated in sorted order, such as
                                a dictionary sorted by words or a leaderboard sorted by scores.

       2. Range Queries: Retrieving entries within a specific key range, e.g., fetching all transactions between two dates
                         in a financial application.

       3. Data Processing: Sorting data for reporting or analysis, such as generating a report of sales by region in
                           alphabetical order.

       4. Configuration Management: Maintaining configuration settings in a sorted order for readability or to enforce a
                                    specific processing sequence, e.g., in Spring Framework’s property files.

       5. Algorithmic Applications: Supporting algorithms that require sorted keys, such as interval scheduling or merging
                                    sorted data streams in competitive programming.

       6. Custom Indexing: Acting as an in-memory index for small datasets, where entries need to be retrieved in key order,
                           like a sorted list of user IDs.


      SortedMap is less suitable when order is irrelevant and raw performance is critical (use HashMap for O(1) average-case
      access) or when thread safety is needed without synchronization (use ConcurrentSkipListMap instead).


    - Methods

    SortedMap-Specific Methods:

         - comparator(): Returns the Comparator used for sorting keys, or null if natural ordering is used.
         - firstKey(): Returns the smallest (first) key in the sorted order.
         - lastKey(): Returns the largest (last) key in the sorted order.
         - subMap(K fromKey, K toKey): Returns a view of the portion of the map from fromKey (inclusive) to toKey (exclusive).
         - headMap(K toKey): Returns a view of the map with keys less than toKey.
         - tailMap(K fromKey): Returns a view of the map with keys greater than or equal to fromKey.*/ // SortedMap


    