package Java_Collections;

import java.util.IdentityHashMap;

public class Java57_Identity_HashMap {
    public static void main(String[] args) {
        IdentityHashMap<String,Integer> newid= new IdentityHashMap<>();
        String a = new String("Prasad");
        String b = new String("Prasad");
        newid.put(a,45);
        newid.put(b,18);
        System.out.println(newid);
    }
}
/*
      1. Identity HashMap is a specialized implementation of the Map interface in Java's java.util package. Unlike standard maps
         like HashMap, which use the equals() method for key comparisons and hashCode() for hashing, IdentityHashMap deliberately
         violates the general Map contract by using reference equality (==) for comparing keys (and in some cases, values).

      2. This means it treats two keys as equal only if they are the exact same object instance in memory, not if they are logically
         equivalent. It uses System.identityHashCode(Object) for hashing, which is based on the object's memory address or a similar
         unique identifier.

      3. This class extends AbstractMap<K, V> and also implements Serializable and Cloneable. It's designed for rare, specialized
         scenarios where object identity matters more than logical equality, such as preserving object graphs during transformations.

      - Properties and Characteristics


          1. Reference Equality for Keys: Keys are compared using == instead of equals(), allowing multiple logically equal (but distinct) objects
                                          as keys. For example, two separate String objects with the same value would be treated as different keys.

          2. Hashing Mechanism: Relies on System.identityHashCode() for key hashing, ignoring the object's hashCode() method. It uses a linear
                                probe technique for handling collisions in the hash table.

          3. Null Support: Permits null as both keys and values.

          4. Thread Safety: Not synchronized or thread-safe by default. For concurrent use, wrap it with Collections.synchronizedMap
                            (new IdentityHashMap<>()). Iterators are fail-fast, throwing ConcurrentModificationException on structural
                            modifications during iteration (best-effort detection).

          5. Order and Views: No guaranteed order of entries, keys, or values. Collection views (keySet(), values(), entrySet()) also use
                              reference equality for their operations.

          6. Mutable Keys: Supports mutable keys effectively, as changes to a key's state don't affect lookup (since it's based on reference,
                           not content). This contrasts with HashMap, where mutating a key can break retrieval if it alters hashCode() or equals().

          7. Capacity Management: Constructors allow specifying an expected maximum size; exceeding this may trigger rehashing, which can
                                  be expensive. Iteration time is proportional to the number of buckets, so oversize expected max size can
                                  waste memory or slow iteration.

          8. Equality and Hash Code: The map's equals() and hashCode() methods use reference equality, which may not be symmetric or transitive
                                     when compared to standard maps.

          9. Cloning: Supports shallow cloning via clone(), but keys and values themselves are not cloned.

          10. Performance Notes: Provides better performance in scenarios with mutable keys or when avoiding equals()/hashCode() overhead,
                                 but it's not for general use due to contract violation.


          - Use cases

          Use Cases


           1. Topology-Preserving Transformations: Ideal for operations like serialization, deserialization, or deep-copying object graphs,
                                                   where maintaining exact object references is crucial to preserve structure without duplicating
                                                   logically equal objects.

           2. Proxy Object Management: Useful for mapping original objects to their proxies, ensuring distinct instances are treated separately even
                                       if logically equal.

           3. Quick Caches Based on Identity: For temporary caches where keys are object references, avoiding issues with mutable keys or broken
                                              equals()/hashCode() implementations.

           4. In-Memory Object Graphs: Maintaining graphs or mappings where object identity matters, such as in frameworks managing singletons
                                       (e.g., Spring beans) or tracking unique instances.

           5. Mutable Key Scenarios: When keys might change state, as reference equality ensures reliable lookups post-mutation.

           6. Example: In a graph transformation, map original objects to their copies:
                       IdentityHashMap<Object, Object> copies = new IdentityHashMap<>(); then use it to avoid cycles by checking if an object has
                       already been copied.
 */