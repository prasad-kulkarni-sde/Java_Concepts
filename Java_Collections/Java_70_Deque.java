package Java_Collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class Java_70_Deque {
    public static void main(String[] args) {
        Deque<Integer> deque= new ArrayDeque<>();
        deque.add(45);
        deque.addFirst(78);
        deque.addLast(18);

        deque.offerFirst(100);
        deque.offerLast(450);

        System.out.println(deque.getFirst());
        System.out.println(deque.getLast());


        System.out.println(deque.peekLast());
        System.out.println(deque.element());

        System.out.println(deque.removeFirst());
        System.out.println(deque.removeLast());
        System.out.println(deque.poll());
        System.out.println(deque.pollFirst());

        System.out.println(deque.pop());
        deque.push(7);
        System.out.println(deque);

        Deque<Integer>deque1= new LinkedList<>();
        deque1.addLast(45);
        deque1.addFirst(95);
        deque1.offerLast(7);
        System.out.println(deque1.element());

        System.out.println(deque1.peekLast());

        System.out.println(deque1.pollFirst());

        System.out.println(deque1.size());

    }
}


/*       1. The Deque interface in Java (from the java.util package) stands for Double-Ended Queue. It extends the Queue interface
            to allow elements to be added or removed from both the front (head) and the rear (tail) of the queue. This makes it
            versatile for implementing both queues (FIFO: First-In-First-Out) and stacks (LIFO: Last-In-First-Out).

         2. Introduced in Java 6 as part of the Java Collections Framework, Deque provides a more flexible alternative to
            traditional queues or stacks. Deque is an interface, so it cannot be instantiated directly. Common implementations
            include ArrayDeque and LinkedList. It supports operations like pushing/popping from the front (for stack-like behavior)
            and enqueue/dequeue from the rear (for queue-like behavior).


     - Important Properties of Deque


           - Double-Ended Operations: Allows insertion and removal at both ends, enabling it to act as a queue or stack.

           - Null Elements: Behavior depends on the implementation—ArrayDeque does not allow null (throws NullPointerException),
                            while LinkedList does.

           - Dynamic Size: Unbounded by default (can grow as needed), though some implementations may have practical limits based
                           on memory.

           - Not Thread-Safe: Standard implementations like ArrayDeque and LinkedList are not synchronized. For concurrent use,
                              alternatives like ConcurrentLinkedDeque are available.

           - Fail-Fast Iterators: Iterators throw ConcurrentModificationException if the deque is structurally modified during
                                  iteration (except via the iterator's methods).

           - No Indexing: Unlike List, Deque does not support random access by index (though LinkedList does, as it also implements
                          List).

           - Capacity Handling: No fixed capacity; implementations handle resizing internally.

           - Exception vs. Special Value: Provides two sets of methods for operations—one that throws exceptions on failure
                                          (e.g., addFirst) and one that returns special values like null or false
                                          (e.g., offerFirst).


      - Internal Implementation of Deque

          Since Deque is an interface, its internal implementation varies by class. Below, I detail the two primary implementations:
          ArrayDeque and LinkedList.

       - ArrayDeque Implementation


             1. Structure: Backed by a resizable circular array (an array that wraps around when reaching the end). It maintains
                           two pointers: head (points to the front) and tail (points to the next available slot at the rear).

             2. Resizing: Starts with an initial capacity (default 16). When full, the array doubles in size (e.g., from 16 to 32).
                          Resizing involves copying elements to a new array, but this is amortized O(1) due to infrequent
                          occurrences.

             3. Operations:

                         Adding to front/rear: Updates head or tail and places the element in the array slot (modulo array length
                         for circular behavior).

                         Removing from front/rear: Retrieves the element and advances head or decrements tail.

                         No node objects; elements are stored directly in the array, making it memory-efficient.

         -  Null Handling: Prohibits null to avoid ambiguity in methods like pollFirst() (which returns null on empty deque).

LinkedList Implementation

Structure: A doubly-linked list where each element is stored in a Node object containing the element, a reference to the previous
           node (prev), and the next node (next).

Pointers: Maintains first (head) and last (tail) references for quick access to ends.

Operations:

Adding to front/rear: Creates a new Node and updates first or last pointers, linking it to the existing chain.
Removing from front/rear: Retrieves the element from first or last and updates the pointers to the next/previous node.
                          Each node adds overhead (references), increasing memory usage compared to arrays.

Null Handling: Allows null elements, as it doesn't rely on comparisons for ordering.
Additional Interfaces: LinkedList also implements List, Queue, and Serializable, making it more versatile but potentially less
                       optimized for pure deque use.

--------------------------------------------------------------------------------------------------------------------------------

Differences Between ArrayDeque and LinkedList Implementations
While both implement Deque, they differ in structure, performance, and use cases:

----------------------|---------------------------------------------------|------------------------------------------------------
Aspect                |     ArrayDeque                                    |               LinkedList
----------------------|---------------------------------------------------|------------------------------------------------------
Internal Structure,   | Resizable circular array with head/tail pointers. |   Doubly-linked list with node objects and first/last
                      |                                                   |   pointers.
----------------------|---------------------------------------------------|------------------------------------------------------
Memory Efficiency,    | More efficient (no per-element overhead beyond    |   Less efficient (each node requires extra memory
                      | array slots).                                     |   for prev/next references).
----------------------|---------------------------------------------------|------------------------------------------------------
Null Elements         | Not allowed (throws NullPointerException).        |   Allowed.
----------------------|---------------------------------------------------|------------------------------------------------------
Resizing              | Doubles array size when full (amortized O(1)).    |   No resizing needed; grows by adding nodes.
----------------------|---------------------------------------------------|------------------------------------------------------
Random Access         | Not supported (does not implement List).          |   "Supported (implements List), but O(n) time due to
                      |                                                   |    traversal."
----------------------|---------------------------------------------------|------------------------------------------------------
Performance Edge      | Generally faster for most deque operations due    |    "Slower due to node creation and pointer chasing, but
                      | to better cache locality and no node allocation.  |      flexible for list operations.
----------------------|---------------------------------------------------|------------------------------------------------------
Iteration             | Faster (array traversal).                         |     Slower (node traversal).
----------------------|---------------------------------------------------|------------------------------------------------------
Additional Interfaces | Only Deque, Queue, Collection, Iterable.          |     Also List (supports index-based access, though
                      |                                                   |     inefficient)
----------------------|---------------------------------------------------|------------------------------------------------------
Use Preference        | Recommended for pure deque/stack/queue needs      |     Use when you need both deque and list functionality
                      | (Oracle docs suggest it over LinkedList for       |     (e.g., random insertions)
                      | performance).                                     |
----------------------|---------------------------------------------------|------------------------------------------------------
Serialization         |Serializable, but more compact.                    |     Serializable, but includes node structure.
----------------------|---------------------------------------------------|------------------------------------------------------

- Uses of Deque

Deque is versatile and used in scenarios requiring efficient operations at both ends:

Stacks: Use push/pop (or addFirst/removeFirst) for LIFO behavior (e.g., undo/redo in editors, expression evaluation).
Queues: Use offerLast/pollFirst for FIFO behavior (e.g., task scheduling, breadth-first search in graphs).
Deque: For sliding windows or palindromes, where access to both ends is needed (e.g., implementing a cache with LRU eviction).
Algorithmic Problems: In algorithms like finding maximum in a sliding window or simulating a deck of cards.
Browser History: Managing forward/backward navigation (add/remove from front/rear).
Load Balancing: Distributing tasks with priority at ends.

ArrayDeque is preferred for high-performance needs, while LinkedList is useful when list operations are also required.

-------------------------------------------------------------------------------------------------------------------------------

Time Complexity

Time complexities are similar for end operations in both implementations but differ for other aspects. Below is a breakdown for common Deque methods:

Add to Front/Rear (addFirst, addLast, offerFirst, offerLast): O(1) – Constant time for both ArrayDeque (update pointers) and LinkedList (update nodes).
Remove from Front/Rear (removeFirst, removeLast, pollFirst, pollLast): O(1) – Constant time for both.
Peek at Front/Rear (getFirst, getLast, peekFirst, peekLast): O(1) – Direct access via pointers.
Contains (contains): O(n) – Linear traversal for both (scan array or nodes).
Size (size): O(1) – Tracked internally.
Iteration: O(n) – Traverse all elements (ArrayDeque is faster in practice due to array access).
Clear (clear): O(1) – Reset pointers/size.
Remove Specific Element (remove(Object o)): O(n) – Search and remove (linear scan).
Resizing (ArrayDeque only): Amortized O(1) – Occasional O(n) copy during growth.

Space Complexity: O(n) for both – Linear in the number of elements. ArrayDeque is more space-efficient due to no node overhead.
In practice, ArrayDeque often outperforms LinkedList for deque operations due to better locality and fewer allocations.

---------------------------------------------------------------------------------------------------------------------------

Key Methods of Deque

Addition:

addFirst(E e), addLast(E e): Throws exception if fails.
offerFirst(E e), offerLast(E e): Returns false if fails.
push(E e): Equivalent to addFirst (for stack).


Removal:

removeFirst(), removeLast(): Throws exception if empty.
pollFirst(), pollLast(): Returns null if empty.
pop(): Equivalent to removeFirst (for stack).


Examination:

getFirst(), getLast(): Throws exception if empty.
peekFirst(), peekLast(): Returns null if empty.
peek(): Equivalent to peekFirst.


Other:

size(), isEmpty(), contains(Object o), clear().
iterator(), descendingIterator(): For traversal.

------------------------------------------------------------------------------------------------------------------

Limitations

Not Thread-Safe: Use ConcurrentLinkedDeque for concurrency.
No Random Access: For index-based access, use LinkedList (but it's O(n)).
Null Ambiguity: In ArrayDeque, null is reserved for empty indicators.
Performance Overhead: LinkedList has higher memory and time costs for large deques.


- Conclusion

The Deque interface provides a powerful double-ended structure for efficient operations at both ends, with ArrayDeque being
the preferred implementation for performance and LinkedList for additional list capabilities. Both offer O(1) time for key
operations, making them suitable for stacks, queues, and deques in various algorithms and applications. Choose based on your
 needs for null support, memory efficiency, or extra interfaces.
"*/