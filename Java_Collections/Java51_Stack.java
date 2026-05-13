package Java_Collections;

import java.util.LinkedList;
import java.util.Stack;

public class Java51_Stack {
    public static void main(String[] args) {
        Stack<Integer> newStack = new Stack<>();
        newStack.push(45);
        newStack.add(7);
        //we can use both push and add as Stack extends vectors

        newStack.add(1,18);

        System.out.println(newStack.peek()); // peek allows us to see the last element on stack
        System.out.println(newStack);

        newStack.pop();  //to remove last element
        newStack.removeFirst();

        System.out.println(newStack.isEmpty());

        System.out.println(newStack.search(18));
        // search is 1-based indexing method counts from the last the index of specified element

        //we can use linkedList as Stack

        LinkedList<Integer> list=  new LinkedList<>();
        list.addLast(25);
        list.addLast(45);// push
        list.removeLast(); //pop
        list.getLast();//peek
        list.isEmpty();


    }
}

/*

    In Java, Stack is a class in the java.util package that represents a last-in-first-out (LIFO) data structure. It extends the
    Vector class, inheriting its dynamic array behavior, and was introduced in Java 1.0 as part of the original Java Collections API.
    Like Vector, it is considered a legacy class. Stack implements the List interface (since Java 1.2), making it compatible with
    the Java Collections Framework, but it is specifically designed for stack operations.

    Stacks are used in scenarios requiring LIFO access, such as undo mechanisms in editors, parsing expressions
    (e.g., in compilers for parentheses matching), backtracking algorithms (e.g., maze solving), or function call recursion
    simulation. However, due to its legacy nature and performance issues, modern Java recommends using Deque implementations
    like ArrayDeque for stack functionality, as they are more efficient and flexible.

    - Properties of Stack

       LIFO Structure: Elements are added and removed from the top, following last-in-first-out order.
       Dynamic Resizing: Inherited from Vector; automatically grows when full (doubles capacity by default).
       Thread-Safety: All methods are synchronized (inherited from Vector), making it safe for multi-threaded access without
                      external synchronization.
       Order Preservation: Maintains insertion order, but access is primarily from the top.
       Allows Duplicates and Nulls: Can store duplicate elements and null values.
       Initial Capacity: Defaults to 10 (from Vector).
       Capacity vs. Size: Uses Vector's capacity() and size().
       Random Access: Supports index-based access (from Vector), but this violates pure stack principles (you shouldn't access middle elements in a true stack).
       Implements Interfaces: List<E>, RandomAccess, Cloneable, Serializable (inherited).
       Legacy Nature: Includes methods that allow non-stack operations (e.g., inserting in the middle), which can lead to misuse.
       Not Type-Safe by Default: Pre-generics, but supports generics (e.g., Stack<Integer>).

    - Methods of Stack

        Stack inherits all methods from Vector (e.g., add, remove, get, size, etc.), but adds five key stack-specific methods.
        Using Vector's methods for non-LIFO operations is discouraged as it breaks the stack abstraction. Here's a list of
        primary methods:

   1. Stack-Specific Methods

        push(E item): Adds the item to the top of the stack (equivalent to addElement(item) in Vector). Returns the item pushed.
        pop(): Removes and returns the top element. Throws EmptyStackException if empty.
        peek(): Returns the top element without removing it. Throws EmptyStackException if empty.
        empty(): Returns true if the stack is empty (equivalent to size() == 0).
        search(Object o): Returns the 1-based position of the object from the top (1 = top), or -1 if not found. Uses linear search.

   2. Inherited Methods (Commonly Used, but Use with Caution)

        size(): Returns the number of elements.
        clear(): Removes all elements.
        contains(Object o): Checks if the stack contains the element (linear search).
        iterator(): Returns an Iterator for traversal (from bottom to top).
        toArray(): Returns an array of elements.
        Other Vector methods like add(int index, E element), remove(int index), etc., are available but should be avoided to
        maintain LIFO integrity.

        Note: If you need to access elements beyond the top, consider using a different collection like ArrayList or Deque.

   - Time Complexity of Stack Operations

         Stack's implementation is based on Vector's dynamic array, so operations at the end (top of the stack) are efficient.
         Synchronization adds a constant overhead. Here's a table of time complexities for key operations:

| Operation                | Average Time Complexity  | Worst-Case Time Complexity | Notes |
|------------------------  |--------------------------|----------------------------|-------|
| `push(E item)`           | O(1) amortized           | O(n)                       | Adds to end; resizing may copy elements. |
| `pop()`                  | O(1)                     | O(1)                       | Removes from end; no shifting needed. |
| `peek()`                 | O(1)                     | O(1)                       | Direct access to last index. |
| `search(Object o)`       | O(n)                     | O(n)                       | Linear search from top to bottom. |
| `empty()` or `size()`    | O(1)                     | O(1)                       | Constant time. |
| `contains(Object o)`     | O(n)                     | O(n)                       | Linear search. |
| Iteration (via iterator) | O(n)                     | O(n)                       | Traverses all elements. |

     - Amortized O(1) for push accounts for occasional resizing.
     - Non-stack operations (e.g., `add(int index)`) inherit Vector's O(n) for shifts.

  -  Pros and Cons of Stack Over Other Java Collections

        Stack is often compared to `Deque` implementations (e.g., `ArrayDeque` for stack-like behavior), `LinkedList`
        (which can act as a stack), and other lists. Its main advantage is simplicity for basic LIFO, but it's outdated.

   - Pros

       - Simple LIFO Abstraction: Provides dedicated methods like `push`, `pop`, `peek`, making code intent clear for stack operations.
       - Thread-Safety: Synchronized methods (from Vector) allow safe use in multi-threaded environments without extra locks.
       - Dynamic Growth: Automatically resizes, handling variable sizes easily.
       - Backward Compatibility: Useful for legacy code or systems requiring Vector-like behavior with stack semantics.
       - Exception Handling: Throws `EmptyStackException` for invalid pop/peek, promoting safe usage.

  -  Cons

       - Legacy and Deprecated in Practice: Oracle recommends `Deque` over Stack since Java 1.6 due to better design and performance.
                                            Stack allows non-LIFO operations, violating the stack principle.
       - Performance Overhead: Synchronization slows it down in single-threaded apps (similar to Vector); `ArrayDeque`
                               is faster without locks.
       - Inefficient Resizing: Doubles capacity (from Vector), potentially wasting memory; `ArrayDeque` uses a more efficient
                               circular buffer.
       - Linear Search: O(n) for `search` and `contains`, inefficient for large stacks compared to hash-based collections.
       - Not Pure Stack: Inherited methods allow random access/insertion, which can lead to bugs if misused.
       - No Bounded Capacity: No built-in way to limit size (unlike some queue implementations).
       - Poor for Concurrent Heavy Writes: Synchronization can cause contention; better options like `ConcurrentLinkedDeque`
                                           exist for high concurrency.

   Comparison Summary in a Table

| Feature/Collection           | Stack                         | ArrayDeque (as Stack)    | LinkedList (as Stack)         | Vector |
|--------------------|---------|-------------------------------|--------------------------|-------------------------------|
| Underlying Structure         | Dynamic Array                 | Circular Array           | Doubly-Linked List            | Dynamic Array |
| Thread-Safety                | Yes (synchronized)            | No                       | No                            | Yes (synchronized) |
| Push/Pop Efficiency          | Amortized O(1)                | Amortized O(1)           | O(1)                          | Amortized O(1) (but not LIFO-focused) |
| Search Efficiency            | O(n)                          | O(n) (manual)            | O(n)                          | O(n) |
| Memory Efficiency            | Moderate (doubles capacity)   | Good (power-of-2 growth) | Higher per-node overhead      | Moderate (doubles capacity) |
| Allows Non-LIFO Ops          | Yes (inherited)               | No (Deque methods only)  | Yes (List methods)            | Yes (full List) |
| Best Use Case                | Legacy LIFO in multi-threaded | Modern efficient stacks  | Stacks with frequent mid-ops  | Thread-safe dynamic lists |
| Performance in Single-Thread | Slower due to sync            | Fastest                  | Moderate                      | Slower due to sync |
| Recommended                  | No (use Deque instead)        | Yes                      | Yes for dual queue/stack      | No (use ArrayList) |

    In summary, while Stack is functional for basic LIFO needs, prefer `ArrayDeque` for new code
    (e.g., `Deque<String> stack = new ArrayDeque<>();` with `push` as `addFirst`, `pop` as `removeFirst`). For thread-safety,
    wrap with `Collections.synchronizedDeque` or use concurrent alternatives.*/