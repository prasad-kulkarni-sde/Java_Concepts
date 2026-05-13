package Java_Collections;

import java.util.WeakHashMap;

public class Java56_Weak_HashMap {
    public static void main(String[] args) throws InterruptedException {
        WeakHashMap<String,Integer> weak= new WeakHashMap<>();
        weak.put(new String("Prasad"),55);
        weak.put(new String("Pia"),11);
        System.out.println(weak);
        System.gc();
        Thread.sleep(10000);
        System.out.println(weak);

    }
}

/*

     1. WeakHashMap<K, V> is a specialized implementation of the Map interface in Java's java.util package. It functions
        similarly to a HashMap but with a key difference: its keys are held using weak references. This means that if a key object
        is no longer strongly referenced elsewhere in the application (i.e., it's only referenced weakly by the map), it becomes
        eligible for garbage collection.

     2. When the garbage collector reclaims such a key, the corresponding entry (key-value pair) is automatically removed from the
        map. This behavior helps prevent memory leaks in scenarios where keys might otherwise linger unnecessarily.

     3. Unlike standard maps, entries in a WeakHashMap can disappear "magically" due to garbage collection, as if an invisible
        thread is pruning the map. The values, however, are held with strong references, so they remain in memory as long as the
        entry exists. This class is particularly useful when you want a map that doesn't prevent its keys from being
        garbage-collected, allowing the map to shrink dynamically based on the lifecycle of key objects.


        - Properties and Characteristics


             1. Weak Keys: Keys are stored as WeakReference objects. An entry is removed when the key is no longer reachable via
                           strong references, after the garbage collector clears the weak reference.

             2. Strong Values: Values are strongly referenced, so if a value inadvertently holds a strong reference back to its key
                               (e.g., via a field), it could prevent the key from being garbage-collected, defeating the purpose.

             3. Null Support: Allows null as both keys and values.

             4. Thread Safety: Not synchronized or thread-safe by default. For concurrent access, wrap it with
                               Collections.synchronizedMap(new WeakHashMap<>()) or ConcurrentHashMap, but note that automatic entry
                               removal due to GC can still occur unpredictably.

             5. Capacity and Load Factor: Configurable initial capacity (default 16) and load factor (default 0.75), similar to
                                          HashMap. When the load exceeds the factor, the map resizes.

             6. Iteration Behavior: Views like keySet(), values(), and entrySet() return iterators that are fail-fast, throwing
                                    ConcurrentModificationException if the map is modified structurally during iteration
                                    (excluding automatic GC removals).

             7. Size Volatility: Methods like size() and isEmpty() provide snapshots; the actual size can change due to GC between
                                 calls.

             8. Key Equality: Works with any key type, but is most effective when keys use object identity (==) for equals(), rather
                              than value-based equality (e.g., avoid using re-creatable objects like String as keys if you expect
                              automatic removal).

             9. No Order Guarantee: Does not maintain insertion order or any other ordering, like HashMap.


   - Use Cases


         Caching: Ideal for caches where keys represent temporary objects (e.g., file handles or metadata). Entries are auto-removed
                  when keys are no longer used, preventing unbounded growth. For example, a canonical mapping where objects are
                  keys, and you want to discard entries when objects are GC'd.

         Listener Registrations: In event systems, use it to map listeners to sources without strong references, allowing listeners
                                 to be GC'd if unreferenced elsewhere.

         Avoiding Memory Leaks: In scenarios like associating extra data with objects without extending their lifetime
                                (e.g., thread-local variables or debug info).

         Example Scenario: If values might reference keys, wrap values in WeakReference
                           (e.g., map.put(key, new WeakReference<>(value))) and unwrap on get() to ensure proper GC. Avoid for keys
                           like String if re-creatable, as interning might keep them alive unexpectedly.           */

