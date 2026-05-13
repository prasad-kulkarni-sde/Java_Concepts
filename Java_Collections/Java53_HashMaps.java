package Java_Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Java53_HashMaps {
    public static void main(String[] args) {
        HashMap<Integer,String> roll_list= new HashMap<>(20,0.6f);
        roll_list.put(1,"Prasad");
        roll_list.put(45,"Hitman");
        roll_list.put(7,"Thala");
        //if we used put and key is new, so new record will be added to hashmap, if key already exists, then value will be updated

        System.out.println(roll_list.get(45));

        System.out.println(roll_list);

        System.out.println(roll_list.containsKey(5));
        System.out.println(roll_list.containsValue("Thala"));

        for (Integer i: roll_list.keySet()) {
            System.out.println(i*100);
        }
        Set <Map.Entry<Integer, String>> roll= roll_list.entrySet();
        for (Map.Entry<Integer, String> i: roll){
            i.setValue(i.getValue().toLowerCase());
        }
        System.out.println(roll_list);



        System.out.println(roll_list.remove(1)); //remove also returns the value of key if the exists
        System.out.println(roll_list.remove(4)); // this will return null as key 4 doesn't exist
        System.out.println(roll_list.remove(45,"Rohit")); //this will not do anything as with key 45, there's no value "Rohit", but will return false

        System.out.println(roll_list.putIfAbsent(18,"Virat")); // here 18 key did not exist, hence, it returned null and added 18, otherwise it would've returned
                                                               // existing value associated with 18
        System.out.println(roll_list);

        //now instead of writing all syntax like - Map.Entry<Integer, String> i: roll- we used in above for each loop, we can simply write var
        for(var i : roll_list.entrySet()){
            System.out.printf("Key is %d and the value is %s \n",i.getKey(),i.getValue());
        }
    }
}

/*
      1. In Java, a Map is an interface from the Java Collections Framework (located in the java.util package) that represents a
         collection of key-value pairs, where each key is associated with exactly one value. Unlike other collections like Lists
         or Sets, Maps do not extend the Collection interface; instead, they provide a way to store and retrieve data based on
         unique keys rather than indices or positions. This makes Maps ideal for scenarios where you need to model associations,
         such as dictionaries, caches, or lookup tables.

      2. The primary Map interface is java.util.Map<K, V>, where K is the type of keys and V is the type of values. Common
         implementations include:

          1. HashMap: Uses a hash table for storage; unordered.
          2. LinkedHashMap: Extends HashMap to maintain insertion order.
          3. TreeMap: Uses a red-black tree; sorted by keys.
          4. Hashtable: An older, synchronized version (thread-safe but less efficient; largely replaced by ConcurrentHashMap
                        in modern code).
          5. ConcurrentHashMap: Thread-safe version of HashMap for concurrent access.

      3. Uses of Maps in Java

        Maps are versatile and commonly used in various programming scenarios:

          1. Lookup and Caching: Quickly retrieve values by keys, e.g., storing user IDs as keys and user objects as values in a
                                 web application cache.

          2. Data Association: Represent relationships, such as word frequencies in text processing (word as key, count as value)
                               or configuration settings (property name as key, value as string).

          3. Grouping and Aggregation: In data processing, group items by a category, e.g., mapping departments to lists of
                                       employees.

          4. Databases and APIs: Simulate database records or handle JSON-like data structures where keys are field names.

          5. Algorithms: In graph representations (adjacency lists via Map<Node, List<Edge>>) or dynamic programming memoization.

          6. Configuration and Properties: Java's Properties class extends Hashtable for handling key-value pairs in configuration
                                           files.

       Maps are generic, allowing type safety (e.g., Map<String, Integer> for a map of strings to integers).

    4. Pros:

            A. Fast Key-Based Access: O(1) average-time lookups in HashMap, faster than linear search in Lists (O(n)) or Sets
                                      (which don't have values).

            B. Unique Keys: Ensures no duplicates for keys, useful for uniqueness without needing a separate Set.

            C. Flexible Associations: Allows mapping any object to another, unlike Lists (index-based) or Sets (elements only,
                                      no values).

            D. Dynamic Size: Like other collections, Maps resize automatically.

            E. Views for Iteration: Provides efficient views like keySet(), values(), and entrySet() for iteration without copying
                                    data.

            F. Sorting and Ordering Options: TreeMap offers natural or custom sorting; LinkedHashMap preserves insertion or
                                             access order—features not inherent in basic Lists or Sets.

   5. Cons:

            A. No Positional Access: Cannot access elements by index like Lists; requires knowing the key.

            B. Memory Overhead: Stores both keys and values, plus internal structures (e.g., hash tables), consuming more memory
                                than a simple List or Set.

            C. Key Uniqueness Requirement: Keys must be unique; attempting to add duplicates overwrites existing values
                                           (unlike Lists, which allow duplicates).

            D. Null Handling Variability: HashMap allows one null key and multiple null values; TreeMap does not allow null keys.
                                          This can lead to NullPointerExceptions if not handled.

            E. Iteration Order: Unpredictable in HashMap (unlike ordered Lists or sorted Sets), which can complicate debugging.

            F. Slower for Ordered Operations: TreeMap's O(log n) operations are slower than HashMap's O(1) but faster than
                                              unsorted Lists for searches.

            G. Not Thread-Safe by Default: Most implementations (e.g., HashMap) are not synchronized, requiring extra effort for
                                           multi-threaded use (unlike synchronized collections like Vector).

    6. Methods

Method	                  Description	                  HashMap Avg.	    TreeMap	    LinkedHashMap

put(K,V)	          Insert/replace value by key	         O(1)	        O(logn)    	O(1)
get(K)	              Retrieve value by key	                 O(1)	        O(logn)    	O(1)
remove(K)             Remove entry by key	                 O(1)	        O(logn)    	O(1)
containsKey(Object)	  Contains this key?	                 O(1)	        O(logn)    	O(1)
containsValue(Object) Contains this value?	                 O(n)	        O(n)    	O(n)
keySet()	          Return set of all keys	             O(n)	        O(n)    	O(n)
values()	          Return collection of all values	     O(n)	        O(n)    	O(n)
entrySet()	          Return set of all key-value pairs    	 O(n)	        O(n)    	O(n)


   7. Major Implementations and Their Use Cases

Map Type	       Ordering	      Thread Safety	 Use Case Examples

HashMap	           Unordered	       No	      Fast lookups, caches, generic usage
TreeMap	           Sorted by key	   No	      Sorted associations, range queries
LinkedHashMap	   Insertion order	   No	      Implement LRU caches, ordered maps
ConcurrentHashMap  Unordered	       Yes	      High concurrency, thread-safe maps
Hashtable	       Unordered	       Yes	      Legacy thread-safe maps  */ // MAP

/*
     1. In Java, HashMap is a concrete implementation of the java.util.Map<K, V> interface, part of the Java Collections Framework.
        It stores data in key-value pairs using a hash table (an array of buckets or slots, where each bucket can hold a linked list
        or tree of entries in case of collisions). Each key is hashed to determine its bucket index, allowing for efficient storage
        and retrieval. HashMap is unordered, meaning the iteration order of entries is not guaranteed and can change over time
        (e.g., during resizing).

     2. HashMap was introduced in Java 1.2 and has been enhanced in later versions (e.g., Java 8 improved collision handling by
        converting linked lists to balanced trees when buckets exceed a threshold, reducing worst-case time from O(n) to O(log n)).
        It's generic, e.g., HashMap<String, Integer>, ensuring type safety. Unlike synchronized collections like Hashtable, HashMap
        is not thread-safe by default.

     3. Uses of HashMaps in Java

      HashMaps are widely used for scenarios requiring fast lookups, insertions, and deletions based on unique keys:

        1. Caching and Memoization: Store computed results with inputs as keys to avoid recomputation, e.g., in dynamic programming
                                    or web caches (key: URL, value: page content).

        2. Data Lookup Tables: Quick access to associated data, e.g., mapping employee IDs (keys) to Employee objects (values)
                               in a HR system.

        3. Frequency Counting: Count occurrences, e.g., word frequencies in text analysis (key: word, value: count).

        4. Configuration Storage: Hold properties or settings, similar to dictionaries in other languages.

        5. Graph Representations: Adjacency lists for undirected graphs (key: node, value: list of neighbors).

        6. API Responses and JSON Handling: Parse and store key-value data from APIs, as JSON objects map naturally to HashMaps.

        7. Session Management: In web apps, store user session data with session ID as key.


     4. Pros and Cons of HashMaps Over Other Java Collections

          HashMap shines in key-value scenarios but has trade-offs compared to Lists (e.g., ArrayList), Sets (e.g., HashSet),
          other Maps (e.g., TreeMap), or Queues.

         A. Pros:

           1. Constant-Time Operations: Average O(1) for put, get, remove, and containsKey—faster than O(log n) in TreeMap or O(n)
                                        linear scans in Lists.
           2. Efficient for Large Datasets: Handles millions of entries efficiently if hash codes are well-distributed,
                                            outperforming sorted structures like TreeMap for unsorted access.

           3. Flexible Key-Value Mapping: Unlike Sets (which store only unique elements) or Lists (index-based), it associates
                                          values with unique keys.

           4. Null Support: Allows one null key and multiple null values, more flexible than TreeMap or Hashtable.

           5. Dynamic Resizing: Automatically grows (doubles capacity) when load factor is exceeded, maintaining performance.

           6. Memory Efficiency for Sparse Data: Better than arrays for sparse key spaces (e.g., string keys vs. integer indices in
                                                 arrays).

        B. Cons:

           1. Unordered Iteration: No guaranteed order (unlike LinkedHashMap or TreeMap), which can make debugging harder and
                                   unsuitable for order-dependent tasks (use Lists for ordered access).

           2. Potential Performance Degradation: Poor hashCode implementations lead to collisions, worsening to O(n) in bad cases
                                                 (though Java 8 mitigates with trees). Lists or arrays have predictable O(1) access
                                                  if indexed properly.

           3. Higher Memory Usage: Overhead from hash table (buckets, entries) compared to compact structures like ArrayList or
                                   HashSet (which doesn't store values).

           4. Not Thread-Safe: Concurrent modifications can corrupt the map; use ConcurrentHashMap instead, but it's more complex
                               than synchronized Lists like Vector.

           5. Key Requirements: Keys must implement hashCode() and equals() correctly; mutable keys (e.g., lists as keys) can cause
                                issues if modified after insertion.

           6. No Built-in Sorting: For sorted keys, TreeMap is better (O(log n) but ordered); HashMap requires external sorting.

           7. Iteration Overhead: Iterating over large maps can be slower than Lists due to bucket traversal.


   5. Method Table

Method                                  Description,                         TC                     Notes

V put(K key, V value)              Inserts or updates the key-value       O(1),           May trigger resize (O(n) amortized rarely).
                                   pair; returns previous value or null

V get(Object key)                  Retrieves value for key; null if       O(1)            Core fast-lookup method.
                                   absent.

V remove(Object key)              Removes entry for key; returns         O(1),            Also remove(key, value) (Java 8+) for
                                  removed value or null.,                                 conditional."

boolean containsKey(Object key),  Checks if key exists.,                 O(1)             Faster than manual iteration.

boolean containsValue             Checks if value exists                 O(n)             Avoid for large maps; use if necessary.
(Object value),                   (scans all entries).

int size()                       Returns number of entries               O(1)             Constant time.

boolean isEmpty()                True if no entries                      O(1)             Quick check.

void clear()                     Removes all entries                     O(n)             Resets but keeps capacity.

Set<K> keySet()                  View of keys (backed by map)            O(1) view;       Modifications affect map
                                                                         O(n) iteration
-------------------------------------------------------------------------------------------------------------------------------------
Collection<V> values()          View of values                           O(1) view;       Allows duplicates.
                                                                         O(n) iteration
-------------------------------------------------------------------------------------------------------------------------------------
Set<Map.Entry                  View of entries                           O(1) view;       Best for looping; Entry has getKey(), getValue(), setValue()
<K, V>> entrySet()                                                       O(n) iteration

---------------------------------------------------------------------------------------------------------------------------------------
V putIfAbsent                 Inserts if key absent; returns existing    O(1)             Thread-safe in single-threaded use.
(K key, V value)              or null.
-----------------------------------------------------------------------------------------------------------------------------------------
V computeIfAbsent             Computes/inserts value if absent           O(1)             Useful for lazy loading.
(K key, Function<? super K,                                              + func time
? extends V> func)
--------------------------------------------------------------------------------------------------------------------------------------------
void forEach                 Applies action to each entry                O(n)             Functional iteration.
(BiConsumer<? super K,
 ? super V> action)
-------------------------------------------------------------------------------------------------------------------------------------------
V merge(K key, V value,     Merges value with existing using function.,  O(1)             E.g., for counting: merge(key, 1, Integer::sum)
 BiFunction<? super V,                                                  + remap time
 ? super V,
 ? extends V> remap)


     6. Main Properties to Remember in Java Projects and Data Structures

        When using HashMap, keep these properties in mind to avoid pitfalls and optimize:

          1. Hashing and Equality: Keys must override hashCode() and equals() consistently (hashCode equal if equals true). Violating this (e.g., using mutable keys like
                                   ArrayList) can lead to lost entries or incorrect lookups. Use immutable keys like String or Integer.

          2. Null Handling: Permits one null key and any number of null values. get(null) works, but be cautious with NullPointerExceptions in custom keys.

          3. Capacity and Load Factor: Default initial capacity 16, load factor 0.75 (resize when size > capacity * load factor). Tune via constructors
                                       (e.g., new HashMap(32, 0.5f)) for performance; higher load factor saves memory but risks collisions.

          4. Resizing: Doubles capacity on threshold, rehashing all entries (O(n)). Pre-size maps (new HashMap(expectedSize)) to minimize resizes in large inserts.

          5. Collision Resolution: Chaining (linked lists per bucket); Java 8+ uses trees if list > 8 nodes, improving worst-case to O(log n).

          6. Unordered Nature: Iteration order unpredictable; use LinkedHashMap for order.

          7. Thread Safety: Not safe for concurrent writes; use Collections.synchronizedMap(new HashMap<>()) (blocks all ops) or ConcurrentHashMap
                            (segmented locking, better scalability).

          8. Memory Footprint: Each entry ~32-64 bytes + key/value sizes; empty buckets add overhead. For huge maps, consider alternatives like Trove for primitives to
                              reduce boxing.

          9. Immutability: Wrap with Collections.unmodifiableMap() for read-only use.

          10. Java Version Notes: Pre-Java 8 had only lists for collisions; post-8 is more robust. Streams work well: map.entrySet().stream().filter(...).


    7. Best Practices in Projects:

        i. Avoid in real-time systems if hash collisions are possible (use TreeMap).
        ii. Profile for hashDoS attacks (malicious keys causing collisions).
        iii. In data structures, combine with arrays for hash tables or in algorithms like two-sum (O(n) time using HashMap).*/ // HASHMAP

/* 1. Structure

   HashMap consists of an array of buckets. Each bucket represents an entry point to a chain (linked list or tree) of nodes. Each node (entry) stores:

     1. The hash code of the key.
     2. The key object.
     3. The value object.
     4. A reference to the next node (for handling collisions).

   2. Hashing

        When you add a key-value pair using put(), Java calculates the hash code of the key using its hashCode() method. This hash code may be any integer, so the
        HashMap converts it into a valid index for the internal array using:

           index=hashCode(key) % (n−1)
           where n is the number of buckets (default is 16).

        This ensures even distribution using bit masking and keeps array size manageable.

   3. Put Operation (Insertion)

      * Calculate the hash code of the key.
      * Derive the index (bucket) where the entry is to be stored.
      * If the bucket is empty, insert the new node.
      * If not, there may be a collision. Traverse the chain:
      * If a node with the same key exists (using equals()), update its value.
      * Otherwise, append the entry to the chain (linked list or balanced tree for high collision rates).

  4. Handling Collisions

      - When two keys have the same hash code and index, it's a collision.
      - Java HashMap uses separate chaining. Multiple nodes are linked in a list (or tree for many collisions, starting with Java 8) at the same index.
      - This ensures that even with collisions, all key-value pairs are accessible.

  5. Get Operation (Retrieval)

      - Calculate the hash code and index for the given key.
      - Go to the bucket (array index) and traverse the chain:
      - Compare all keys using equals() until the match is found.
      - Returns the corresponding value, or null if not found.

  6. Resizing (Rehashing)

      - HashMap resizes (doubles bucket count) when load factor (default 0.75) is exceeded.
      - All existing entries are rehashed and moved to new buckets.
      - This operation is time-consuming, but infrequent with good hash distribution.

  7. Other Features

      - Allows one null key and multiple null values.
      - Not thread-safe by default.
      - Duplicate keys not allowed – adding an existing key replaces its value.

-----------------------------------------------------------------------------------------------------------------------------------------------------------

         Hash functions are crucial in the internal working of a Java HashMap. They are responsible for mapping keys to specific buckets in the underlying array,
         ensuring efficient storage and retrieval. Here are the major types of hash functions and their characteristics, especially relevant for Java HashMap internals:

         1. Division Method -

            How it works: The hash value is calculated as key % table_size.

            Usage: Simple and fast.

            Drawback: Table size should ideally be a prime number to reduce collisions. Otherwise, patterns in keys can lead to clustering.


        2. Multiplication Method -

              How it works: Multiplies the key by a constant between 0 and 1, extracts the fractional part, and multiplies it by table size. The floor of this value is
                            used as the hash value.

              Formula: hash = floor( tableSize * ((key * A) % 1) ) ; Where A is a constant between 0 and 1 (often (sqrt(5) - 1)/2).

              Usage: Less sensitive to patterns in keys than the division method.

              Drawback: Slightly more computationally intensive.


       3. Mid-Square Method -

             How it works: Key is squared, and an appropriate number of middle digits or bits is selected as the hash value.

             Usage: Can help distribute keys more uniformly in some scenarios.

             Drawback: Not as commonly used due to squaring cost and less predictable distribution.


       4. Folding Method -

             How it works: Key is divided into equal parts, and all parts are added together to form the hash value.

             Usage: Useful for keys that are large integers or strings.

             Drawback: May not always provide uniform distribution if input has symmetry.


      5. Cryptographic Hash Functions

            How it works: Uses functions like SHA-256, MD5, etc.

            Usage: Important where security (collision resistance) matters rather than raw speed, such as storing passwords.

            Drawback: Overkill for simple hash tables like HashMap—much slower than simpler functions.


    6. Universal Hashing

           How it works: Family of hash functions chosen randomly at runtime to minimize the chance of worst-case scenarios.

           Usage: Used in theoretical or specialized applications where adversarial inputs are a concern. Java HashMap does not use this.


   7. Java’s HashMap-specific Hash Function (Supplemental Hashing)

       - In JDK 8, HashMap mixes the key’s hashCode() to avoid poor-quality hash distributions.

Example (simplified from source):

static final int hash(Object key) {
    int h;
    return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
}


     - Takes the original hashCode()

     - XORs with shifted version (h >>> 16)

     - This helps in spreading high bits into low bits (important since only low bits decide the bucket index due to power-of-2 table size).

------------------------------------------------------------------------------------------------------------------------------------------------------

   Collision Resolution Techniques

      1. Open Hashing (Chaining)


        Open Hashing (also known as chaining) is a collision resolution technique in which each position in the hash table, known as a bucket, contains a linked list
        (or sometimes another dynamic data structure) that can store multiple entries.

            - How it Works: When multiple keys hash to the same bucket, they are stored in the bucket's list.

            - Search: Hash the key to get the bucket, then linearly search in the bucket's list.

            - Insert/Delete: Also operate by modifying the appropriate list at the bucket.


       Types/Variations in Chaining :

              1. Separate Chaining with Linked Lists: Each bucket holds a linked list. This is the most common method.

              2. Separate Chaining with Other Structures: Instead of lists, buckets could use:

                    - Dynamic arrays (like Java’s ArrayList),
                    - Binary search trees (to improve worst-case time),
                    - Balanced trees (rare; mostly for very high-collision buckets).

      Advantages:

             - Simple to implement.
             - Hash table never fills up—performance depends on the average bucket length.

      Disadvantages:

            - Requires extra memory for pointers.
            - If many collisions, performance degrades to O(n/b), with b = number of buckets.


     2. Closed Hashing (Open Addressing)

         Closed Hashing (also known as open addressing) is a method where all entry records stay within the table and collisions are resolved by hunting for the next
         available slot in the array based on a probing sequence.

             How it Works: If a slot is occupied, the algorithm searches for another slot using a specific method.


         - Types/Techniques in Closed Hashing

                 1. Linear Probing: If a collision occurs at position i, try i+1, i+2, ...

                        Advantage: Simple.
                        Disadvantage: Primary clustering—clusters of filled slots build up, degrading performance.

                2. Quadratic Probing: Check slots i+1², i+2², i+3², ...

                        Reduces clustering but may still have some "secondary clustering."

               3. Double Hashing: Computes a second hash and uses it as the probe step size. Formula: newIndex = (hash1(key) + j * hash2(key)) % tableSize

                                  Advantage:  Best at avoiding clustering among all.

               4. Robin Hood Hashing: On insertion, newer elements can "steal" slots from elements closer to their ideal position, balancing probe lengths.

               5. Cuckoo Hashing: Uses two hash tables; if collision occurs, moves the existing element using another hash, possibly kicking more elements out.

                    Advantages: Doesn’t need pointers, Potentially less memory overhead.
                    Disadvantages: Hash table can become full—load factor must be managed. Performance degrades as load factor approaches 1.

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

🔹 What is Clustering?

When we use open addressing, collisions are handled by probing (searching for the next empty slot in the array).
If many elements end up stored in adjacent positions, they form a cluster — a group of consecutive filled slots.

These clusters make future insertions and lookups slower, because the probing has to skip through the whole block.

Over time, clusters tend to grow bigger and bigger (self-reinforcing effect), degrading performance.

🔹 Types of Clustering
1. Primary Clustering

Happens in Linear Probing.

Once a run of occupied slots forms, any new key that collides with any slot in that cluster will extend the cluster.

Clusters grow into long consecutive segments.

👉 Example:
Array size = 10

Insert 23 → index 3

Insert 33 → index 3 (occupied) → next free is 4

Insert 43 → index 3 (occupied), 4 (occupied) → next free is 5

Now indices [3,4,5] are a cluster.
Future insertions near index 3 will likely add to this same cluster.

2. Secondary Clustering

Happens in Quadratic Probing.

Even though it avoids primary clustering, keys that hash to the same initial position will probe the same sequence of slots.

This causes smaller, dispersed clusters.

👉 Example:
If hash(k1) = hash(k2) = i,
then both will try (i+1²), (i+2²), (i+3²) … in the same order.

3. Double Hashing – Avoids Clustering

Since step size is determined by a second hash function, two keys that collide at the same index will follow different probe sequences.

This greatly reduces clustering problems.


*/ //hashmap Internal working