package Java_Collections;

import java.util.LinkedHashSet;

public class Java_63_Linked_HashSet {
    public static void main(String[] args) {
        LinkedHashSet<Integer> set= new LinkedHashSet<>();
        /// linked hashset does not have access order property like linked hashmap, if we want that, we would need to create
        ///  our own hashset class with access order property

        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);
        System.out.println(set.size());
        System.out.println(set.getFirst());
        System.out.println(set.getLast());
        System.out.println(set.reversed());
        System.out.println(set.contains(45));
    }
}

/*
     1. LinkedHashSet is a concrete class in Java's Collections Framework (in the java.util package) that extends HashSet and implements
        the Set interface. It combines the features of a hash table (for uniqueness and fast lookups) with a doubly-linked list
        (to maintain insertion order).

     2. This makes it suitable for scenarios where you need a set that preserves the order in which elements were added, while ensuring
        no duplicates. Unlike HashSet, iteration over a LinkedHashSet is predictable and follows the insertion sequence.

     - Key features:

        - Uniqueness with order: No duplicates (based on equals() and hashCode()), but elements are ordered by insertion.
        - Null support: Allows one null element.
        - Generics: Type-safe, e.g., LinkedHashSet<Integer>.
        - Capacity and growth: Similar to HashSet, starts with default capacity (16) and load factor (0.75); resizes when needed.
        - Iteration: Order is stable (insertion order), making it useful for ordered traversal.

    LinkedHashSet is not thread-safe; for concurrency, use Collections.synchronizedSet(new LinkedHashSet<>()).


    - Properties (Characteristics) of LinkedHashSet

         - Ordered: Maintains insertion order via a linked list; iteration reflects the sequence of additions.
         - Duplicate rejection: Uses hashing (hashCode() for bucket placement, equals() for comparisons).
         - Null allowance: Supports a single null.
         - Dynamic sizing: Resizes like HashSet, but also updates the linked list during operations.
         - Overhead: Slightly higher memory usage than HashSet due to the linked list (each entry has prev/next pointers).
         - Immutability options: Can be wrapped with Collections.unmodifiableSet().
         - Serialization: Implements Serializable and Cloneable.
         - Fail-fast iterators: Throws ConcurrentModificationException if modified during iteration.
         - No positional access: No direct indexing, but ordered iteration allows predictable access.

   For custom objects, properly override equals() and hashCode() to ensure correct behavior.


   - Internal Working of LinkedHashSet

         LinkedHashSet is backed by a LinkedHashMap<E, Object> (which extends HashMap), where elements are keys, and values are a
         dummy object. The "linked" part comes from maintaining a doubly-linked list across all entries.

           - Hashing Mechanism:

               - Similar to HashSet: Compute hashCode(), apply supplemental hashing, and find bucket index (hash & (capacity - 1)).
               - Buckets handle collisions via linked lists (or trees in Java 8+ if thresholds are met: TREEIFY_THRESHOLD=8,
                 UNTREEIFY_THRESHOLD=6).


           - Linked List Integration:

              - Each entry in the hash table is also a node in a doubly-linked list (with before and after references).
              - A header node acts as the list's sentinel.
              - On addition: If unique, insert into hash table and append to the end of the linked list.
              - On removal: Remove from hash table and unlink from the list (update prev/next pointers).
              - Iteration uses the linked list for O(n) traversal in insertion order, not bucket order.


           - Operations:

Add: Hash lookup to check uniqueness; if new, add to table and link to list tail.
Remove/Contains: Hash-based lookup; removal also updates links.
Resize: Rehash table entries, but the linked list order remains intact (entries are relinked in the same order).



This hybrid structure ensures hash-based efficiency with ordered iteration. Memory overhead is about 50% more than HashSet due
 to extra pointers.

            */ // Linked HashSet