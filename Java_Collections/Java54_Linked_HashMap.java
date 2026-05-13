package Java_Collections;

import java.util.LinkedHashMap;
import java.util.Map;

public class Java54_Linked_HashMap {
    public static void main(String[] args) {
        Map<String, Integer> roll= new LinkedHashMap<>(16,0.75f);
        roll.put("Prasad",100);
        roll.put("Pia",95);
        roll.put("Mom",101);
        roll.put("Pappa",97);

        System.out.println(roll); // we get elements according to insertion order

        Map<String, Integer> roll_2= new LinkedHashMap<>(20,0.8f,true);
        //by keeping accessOrder as true (which is false by default), we make sure that element that is least queried stays on top

        roll_2.put("Prasad1",100);
        roll_2.put("Pia1",95);
        roll_2.put("Mom3",101);
        roll_2.put("Pappa4",97);

        roll_2.get("Prasad1");
        roll_2.get("Mom3");
        roll_2.get("Pia1");
        //recently queried element goes at last place

        System.out.println(roll_2);

    }
}

/*
      -  LinkedHashMap is a hash table + doubly-linked list implementation of the Map interface. It is a subclass of HashMap and
         maintains insertion order (or access order if configured).

      ✅ Main Properties & Characteristics

     1. Order Preservation

          - Unlike HashMap (which is unordered), LinkedHashMap maintains a predictable iteration order.
          - By default → maintains insertion order.
          - Can also be configured to maintain access order (when created with a specific constructor).

     2. Underlying Structure

          - Combination of HashMap (for fast lookup) and doubly-linked list (for ordering).
          - Each entry is linked to its predecessor and successor.

     3. Nulls

          - One null key allowed.
          - Multiple null values allowed.

     4. Thread Safety

          - Not synchronized. Must be manually synchronized if used in multi-threaded environments (via Collections.synchronizedMap()
            or external locks).

     5. Performance

          - Slightly slower than HashMap because of the extra linked list maintenance. But iteration is faster than HashMap
           (because order is guaranteed).

-------------------------------------------------------------------------------------------------------------------------------

🔹 Common Methods

    - Since LinkedHashMap extends HashMap, all methods of Map are available. Here are the most relevant basic Operations -

         - put(K key, V value) → Inserts or updates key-value pair.

         - get(Object key) → Returns value for key, or null if not found.

         - remove(Object key) → Removes key-value mapping.

         - clear() → Removes all mappings.

         - size() → Returns number of entries.

         - isEmpty() → Checks if map is empty.

         - containsKey(Object key) → Returns true if key exists.

         - containsValue(Object value) → Returns true if value exists.


    - Iteration & Views

         - keySet() → Returns a Set of keys (ordered).

         - values() → Returns a Collection of values (ordered).

         - entrySet() → Returns a Set of key-value pairs (Map.Entry).


    - Special Methods


         - getOrDefault(Object key, V defaultValue) → Returns value if key exists, else returns defaultValue.

         - putIfAbsent(K key, V value) → Adds mapping if key not already present.

         - replace(K key, V value) → Replaces value for a key if it exists.

         - replace(K key, V oldValue, V newValue) → Replaces only if key maps to oldValue.

         - forEach(BiConsumer<? super K, ? super V> action) → Iterates with lambda.

         - compute, computeIfAbsent, computeIfPresent → Modify values based on computation.

         - merge(K key, V value, BiFunction) → Merge values with function if key exists.


    - Special Overridable Method

         - protected boolean removeEldestEntry(Map.Entry<K,V> eldest) - Can be overridden to implement LRU cache
                                                                        (removes oldest entry when size exceeds a limit).

------------------------------------------------------------------------------------------------------------------------

🔹 Time Complexity

     | Operation       | Complexity                       |
| --------------- | -------------------------------- |
| `get()`         | O(1) (amortized)                 |
| `put()`         | O(1) (amortized)                 |
| `remove()`      | O(1) (amortized)                 |
| `containsKey()` | O(1)                             |
| `iteration`     | O(n) (in insertion/access order) |

🔹 Amortized Time Complexity

When we say an operation (like get() or put()) is O(1) amortized, it means:

Most of the time the operation really does take constant time.

Occasionally, an operation might take longer (e.g., O(n)), but if you average this cost out across many operations, the average per
 operation is still O(1).
----------------------------------------------------------------------------------------------------------------------

Use Cases

Maintaining predictable iteration order
→ e.g., reading data in the same order as inserted.

LRU Cache Implementation
→ using accessOrder = true + overriding removeEldestEntry.

Building ordered dictionaries / lookup tables
→ where both fast lookup and order preservation are needed.

When insertion order matters
→ useful in serialization, JSON parsing, maintaining execution logs, etc.

------------------------------------------------------------------------------------------------------------------------

🔹 Pros & Cons

✅ Pros

 1. Maintains insertion order (or access order).

 2. Predictable iteration order.

 3. Fast lookup, insertion, and deletion (O(1)).

 4. Useful for cache implementations (LRU, FIFO).

 5. Easier debugging compared to unordered HashMap.

❌ Cons

 1. Slightly higher memory usage than HashMap (extra linked list pointers).

 2. Slightly slower than HashMap due to ordering maintenance.

 3. Not thread-safe (need external synchronization).


*/
