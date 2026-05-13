package Java_Collections;

import java.util.Arrays;
import java.util.LinkedList;

public class Java49_Linked_Lists {
    public static <List> void main(String[] args) {
        LinkedList<Integer> new_list= new LinkedList<>();
        new_list.add(45); // We can add elements in linkedList using normal add method
        new_list.add(7); // tc for this is O(1)
        new_list.add(1,18); // We can add elements in linkedList on any index we want
        System.out.println(new_list.get(2)); // we can get any elements present at specified index, tc for this is O(n)
        new_list.addFirst(10); ///we can add the element at first index
        new_list.addLast(333);  ///we can add the element at last index
        System.out.println(new_list);

        LinkedList<Integer> newlist2= new LinkedList<>(Arrays.asList(5,0,99,222));
        new_list.addAll(newlist2);  // we can add another linked list to existing linked list
        System.out.println(new_list.contains(45)); // returns true or false

        System.out.println(new_list.get(2));

    }
}

/*

   LinkedList in Java is part of the java.util package and implements both the List and Deque interfaces. It internally uses a
   doubly linked list data structure, where each node holds references to both the previous and next nodes, allowing bidirectional
   traversal.

   Each node consists of:

       1. Data field: Actual data stored.

       2. Prev pointer: Reference to the previous node.

       3. Next pointer: Reference to the next node.

   Properties

      1. Non-contiguous storage: Elements are scattered in memory, not stored contiguously as in arrays.

      2. Dynamic sizing: No need to specify capacity; grows/shrinks as elements are added/removed.

      3. Allows duplicates and nulls: Supports duplicate elements and can store null values.

      4. No random access: Cannot access elements by index efficiently; sequential access required.

      5. Serializable and Cloneable: Implements Serializable and Cloneable interfaces in Java.

      Method	         Description
       add(E e)	         Add element to end
       add(int, E)	         Insert at specific index
       addFirst(E)	         Insert at beginning
       addLast(E)	         Insert at end
       get(int)	         Get element at index
       getFirst()	         Get first element
       getLast()	         Get last element
       remove()	         Remove head (first element)
       remove(int)	         Remove at index
       removeFirst()	         Remove first
       removeLast()	         Remove last
       size()	         Number of elements
       contains(E)	         Checks if element exists
       clear()	         Removes all elements
       iterator()	         Returns an iterator

       Operation	                Time Complexity
add(E e)(end)	                     O(1)
addFirst(E)/addLast(E)	             O(1)
add(int, E)(index)	                 O(n)
removeFirst()/removeLast()	         O(1)
remove(int)	                         O(n)
get(int)	                         O(n)
contains(E)	                         O(n)
iteration	                         O(n)

   - Compared to ArrayList

      1. ArrayList: Fast random access (O(1)), but slow insert/remove except at the end (O(n)).

      2. LinkedList: Fast insertion/removal at ends (O(1)), slow random access and insert/remove at arbitrary positions (O(n)).

   - Pros of LinkedList over Other Java Collections

      1. Efficient insertions/deletions: Especially at the head/tail and arbitrary positions—no need to shift elements as in ArrayList.

      2. No resizing: Growing/shrinking is done by updating pointers, not by copying arrays.

      3. Deque operations: Doubly linked list allows efficient queue-like operations at both ends (FIFO, LIFO).

   - Cons Compared to ArrayList/Other Collections

      1. Slow access by index: Needs traversal from head/tail—inefficient for random access.

      2. Higher memory overhead: Each node stores two pointers (prev, next), so more memory per element compared to an array.

      3. Poor cache locality: Nodes may be scattered in memory, less cache-friendly than arrays.

      4. Sequential traversal required for most search/access operations

   - When to Use LinkedList

      1. Frequent insertions/deletions anywhere in the list (except at end or beginning): Use LinkedList.

      2. Rare/random access required; mostly sequential processing: LinkedList can suffice.

      3. Large datasets where shifting for insert/delete is expensive: LinkedList is preferable.

      4. Queue and Deque use-cases: LinkedList supports FIFO/LIFO easily.

    - When NOT to Use It

         Frequent random access (get(index)): Use ArrayList instead.


     */

