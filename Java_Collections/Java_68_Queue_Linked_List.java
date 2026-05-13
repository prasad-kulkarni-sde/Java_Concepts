package Java_Collections;

import java.util.LinkedList;
import java.util.Queue;

public class Java_68_Queue_Linked_List {
    public static void main(String[] args) {
        Queue<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list.poll());
        System.out.println(list.remove());
        System.out.println(list.offer(45));
        System.out.println(list.add(25));
        System.out.println(list.peek());
        System.out.println(list.element());



        
    }
}

/* Linked List as Queue

      1. LinkedList implements the Queue interface, which defines a FIFO structure where elements are added to the rear
         (via offer or add) and removed from the front (via poll or remove). Additionally, because LinkedList implements Deque
         (double-ended queue), it supports operations at both ends, making it a flexible choice for queue-like behavior.

      - Important Properties of LinkedList (as a Queue)

          - FIFO Behavior: When used as a Queue, LinkedList follows First-In-First-Out semantics, where the first element added
                           is the first to be removed.

          - Dynamic Size: The size of the LinkedList grows or shrinks dynamically as elements are added or removed, with no fixed
                          capacity.

          - Null Elements Allowed: Unlike some other Queue implementations (e.g., ConcurrentLinkedQueue), LinkedList permits null
                                   elements.

          - Not Thread-Safe: LinkedList is not synchronized, so it is not thread-safe by default. For concurrent use, you can wrap
                             it with Collections.synchronizedList(new LinkedList<>()) or use alternatives like
                             ConcurrentLinkedQueue.

          - Doubly-Linked: As a doubly-linked list, it supports efficient insertions and deletions at both ends, making it suitable
                           for both queue (Queue) and deque (Deque) operations.

          - Fail-Fast Iterators: Iterators returned by LinkedList are fail-fast, throwing ConcurrentModificationException if the
                                 list is structurally modified during iteration (except via the iterator’s own methods).

          - Random Access Inefficiency: While LinkedList supports random access (via List methods), it is inefficient for this
                                        purpose compared to ArrayList due to its linked structure.


   - Uses of LinkedList as a Queue

LinkedList is suitable as a Queue in scenarios where:

         FIFO Processing: You need a queue for tasks like job scheduling, message processing, or event handling.
         Flexible End Operations: When you need a double-ended queue (Deque) for operations at both ends (e.g., stacks or queues).
         Dynamic Growth: When the queue size is unpredictable, as LinkedList grows without a fixed capacity.
         Simple Non-Concurrent Use: When thread safety is not required, and a lightweight queue implementation is sufficient.

Example Use Cases:

        Implementing a task queue in a single-threaded application (e.g., processing user requests in order).
        Managing a queue of messages in a non-concurrent messaging system.
        Using as a deque for algorithms requiring access to both ends (e.g., sliding window problems or palindrome checking).
        Temporary storage for breadth-first search (BFS) in graph algorithms, where elements are enqueued and dequeued.

-----------------------------------------------------------------------------------------------------------------------

Time Complexity

The time complexity of LinkedList operations when used as a Queue is based on its doubly-linked list structure:

Add to Rear (offer, add): O(1) – Adds a node at the tail by updating the last pointer.
Remove from Front (poll, remove): O(1) – Removes the head node and updates the first pointer.
Peek (peek): O(1) – Accesses the head element without removal.
Contains (contains): O(n) – Requires linear traversal to find an element.
Size (size): O(1) – Returns the tracked size field.
Iteration: O(n) – Traverses all nodes from head to tail.
Clear (clear): O(1) – Resets first, last, and size to null/zero (nodes are garbage-collected).
Random Access (get(int index)): O(n) – Requires traversal to the specified index (not typical for queue use).

Space Complexity: O(n) – Each of the n elements is stored in a node with references to the element, previous node, and next node.

------------------------------------------------------------------------------------------------------------------------

Key Methods of LinkedList as a Queue
When used as a Queue, LinkedList supports the following key methods:

offer(E e): Adds an element to the rear (O(1)).
poll(): Removes and returns the front element, or returns null if empty (O(1)).
peek(): Returns the front element without removal, or null if empty (O(1)).
add(E e): Adds an element to the rear, throwing an exception if it fails (O(1)).
remove(): Removes and returns the front element, throwing NoSuchElementException if empty (O(1)).
size(): Returns the number of elements (O(1)).
isEmpty(): Checks if the queue is empty (O(1)).
contains(Object o): Checks if an element exists (O(n)).

Deque-Specific Methods (since LinkedList implements Deque):

offerFirst(E e), offerLast(E e): Add to front or rear (O(1)).
pollFirst(), pollLast(): Remove from front or rear (O(1)).
peekFirst(), peekLast(): Access front or rear without removal (O(1)).
-------------------------------------------------------------------------------------------------------------------
Limitations

Not Thread-Safe: LinkedList is not suitable for concurrent access without external synchronization. For concurrent queues, use
                 ConcurrentLinkedQueue or BlockingQueue implementations.

Inefficient Random Access: Operations like accessing or modifying elements by index are O(n), making it unsuitable for use cases
                           requiring frequent random access.

Memory Overhead: Each node requires additional memory for prev and next references, compared to array-based structures
                 like ArrayDeque.

No Capacity Restriction: Unlike some Queue implementations (e.g., ArrayBlockingQueue), it has no fixed capacity, which may lead
                         to memory issues if unchecked.

-------------------------------------------------------------------------------------------------------------------------------

Uses in Practice

LinkedList as a Queue is a good choice when:

You need a simple, non-thread-safe queue or deque in a single-threaded application.
You require flexibility to operate at both ends (e.g., deque operations).
The queue size is dynamic, and memory constraints are not critical.
You may also need List functionality (e.g., random access, though inefficient).

For thread-safe or high-performance queue scenarios, alternatives like ArrayDeque (for single-threaded) or
ConcurrentLinkedQueue (for concurrent) are often preferred.*/