package Java_Collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class Java_69_Priority_Queue {
    public static void main(String[] args) {
        Queue<Integer> queue= new PriorityQueue<>();
        queue.add(45);
        queue.offer(25);
        queue.offer(255);
        System.out.println(queue.peek());
        System.out.println(queue.remove());
        System.out.println(queue.element());
        System.out.println(queue.poll());

    }

}

/*
     1. PriorityQueue is a class in the java.util package that implements the Queue interface. It is a priority-based queue where
        elements are ordered according to their natural ordering (via Comparable) or a custom Comparator provided at creation time.

     2. Unlike a standard FIFO (First-In-First-Out) queue, elements are removed from a PriorityQueue based on their priority, with
        the highest-priority element (smallest by default) dequeued first. It is particularly useful for scenarios where elements
        need to be processed in a specific order rather than their insertion order.

     - Properties

     Important Properties of PriorityQueue


        - Priority-Based Ordering: Elements are ordered by their natural ordering (if they implement Comparable) or by a
                                   Comparator. By default, it acts as a min-heap (smallest element has the highest priority), but a
                                   custom Comparator can create a max-heap.

        - No Duplicates Restriction: Unlike a Set, PriorityQueue allows duplicate elements.

        - Null Elements Not Allowed: PriorityQueue does not permit null elements, as they cannot be compared for ordering.

        - Dynamic Size: The queue grows dynamically, with an initial capacity (default is 11) that doubles when needed.

        - Not Thread-Safe: PriorityQueue is not synchronized, making it unsuitable for concurrent access without external
                           synchronization (e.g., Collections.synchronizedCollection(new PriorityQueue<>())).

        - Fail-Fast Iterators: Iterators are fail-fast, throwing ConcurrentModificationException if the queue is structurally
                               modified during iteration (except via the iterator’s own remove method).

        - Unbounded Queue: It is an unbounded queue, meaning it can grow until memory is exhausted, unlike bounded queues like
                           ArrayBlockingQueue.

        - Weakly Consistent Iterators: Iterators reflect the queue’s state at some point but may not capture all concurrent
                                       changes.

----------------------------------------------------------------------------------------------------------------------

       - Internal Implementation

              PriorityQueue is implemented using a binary heap (specifically a min-heap by default), which is stored as an array.
              The key aspects of its internal implementation are:

         Binary Heap Structure:

              A binary heap is a complete binary tree where each parent node is less than or equal to its children (for a min-heap).
              For a max-heap, the parent is greater than or equal to its children. The heap is represented as an array, where for an
              element at index i:

              Left child is at 2*i + 1.
              Right child is at 2*i + 2.
              Parent is at (i-1)/2.

              This ensures efficient access and maintenance of the heap property.

              Heap Operations:

              Insertion (offer or add): Adds an element to the end of the array and performs a "sift-up" operation
                                        (swapping with its parent if necessary) to restore the heap property.

              Removal (poll or remove): Removes the root (highest-priority element), moves the last element to the root, and
                                        performs a "sift-down" operation (swapping with the smaller child) to restore the heap
                                        property.

              Peek: Accesses the root element (O(1)).


              Array-Based Storage: The heap is stored in a resizable array (Object[] queue), which grows dynamically when the
                                   capacity is exceeded (typically doubling in size).

              Comparator or Comparable: Elements are compared using either a provided Comparator or the elements’ compareTo method
                                        (if they implement Comparable). This determines the priority order.

              Rebalancing: The heap is automatically rebalanced after insertions and deletions to maintain the heap property,
                           ensuring logarithmic time complexity for these operations.

-----------------------------------------------------------------------------------------------------------------------------

        - Uses of PriorityQueue

             PriorityQueue is ideal for scenarios where elements need to be processed based on priority rather than insertion
             order. Common use cases include:

               - Task Scheduling: Prioritizing tasks based on urgency or importance (e.g., operating system process scheduling).
               - Graph Algorithms: Used in algorithms like Dijkstra’s shortest path or Prim’s minimum spanning tree, where the next
                                   node/edge with the minimum cost is processed.

               - Event-Driven Systems: Managing events with timestamps or priorities (e.g., simulation systems where events are
                                       processed in chronological order).

               - Huffman Coding: Building a Huffman tree for data compression, where nodes with the lowest frequencies are
                                 combined first.

               - Top-K Problems: Finding the top or bottom k elements in a dataset (e.g., top-k frequent words).

               - Load Balancing: Distributing tasks to servers based on their current load or priority.


----------------------------------------------------------------------------------------------------------------------------

       - Time Complexity

         The time complexity of PriorityQueue operations is based on its binary heap implementation:

          - Add (offer, add): O(log n) – Adds an element to the end and performs sift-up to restore the heap property.
          - Remove (poll, remove): O(log n) – Removes the root, moves the last element to the root, and performs sift-down.
          - Peek (peek): O(1) – Accesses the root element (highest priority).
          - Contains (contains): O(n) – Requires linear search through the array, as the heap is not optimized for searching.
          - Size (size): O(1) – Returns the tracked size field.
          - Iteration: O(n) – Traverses all elements (not in priority order).
          - Clear (clear): O(1) – Resets the array and size.
          - Remove(Object o): O(n) – Linear search to find the element, followed by O(log n) rebalancing after removal.

          - Space Complexity: O(n) – Stores n elements in the array, with additional temporary space during resizing.


-------------------------------------------------------------------------------------------------------------------------------

       - Key Methods of PriorityQueue

Queue Operations:

offer(E e): Adds an element (O(log n)).
poll(): Removes and returns the highest-priority element, or null if empty (O(log n)).
peek(): Returns the highest-priority element without removal, or null if empty (O(1)).
add(E e): Adds an element, throwing an exception if it fails (O(log n)).
remove(): Removes and returns the highest-priority element, throwing NoSuchElementException if empty (O(log n)).


Other Operations:

size(): Returns the number of elements (O(1)).
isEmpty(): Checks if the queue is empty (O(1)).
contains(Object o): Checks if an element exists (O(n)).
clear(): Removes all elements (O(1)).
comparator(): Returns the Comparator used, or null if natural ordering.

------------------------------------------------------------------------------------------------------------------------

Limitations

Not Thread-Safe: Requires external synchronization for concurrent use. Alternatives like PriorityBlockingQueue are better for
                 multithreaded environments.

No Nulls: Cannot store null elements due to comparison requirements.

Unordered Iteration: Iterators do not guarantee priority order, traversing the internal array instead.

O(n) for Contains/Remove: Operations like contains or removing a specific element are slow due to linear search.

Unbounded Nature: Can grow indefinitely, risking memory issues if not managed.

------------------------------------------------------------------------------------------------------------------------

Conclusion

PriorityQueue is a powerful data structure for managing elements based on priority, implemented as a binary heap for efficient
 O(log n) insertions and removals. It is ideal for applications like task scheduling, graph algorithms, or top-k problems where
 ordering matters.

 However, it is not thread-safe, does not allow null elements, and is less efficient for operations like
 contains. For concurrent use, PriorityBlockingQueue is a better alternative, while LinkedList or ArrayDeque may suffice for
  FIFO needs.

  */