package Java_Collections;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class Java_64_TreeSet {
    public static void main(String[] args) {
        NavigableSet<Integer> set= new TreeSet<>();
        set.add(45);
        set.add(20);
        set.add(55);
        set.add(7);
        System.out.println(set);
        System.out.println(set.reversed());
        System.out.println(set.ceiling(8));
        System.out.println(set.higher(20));
        System.out.println(set.lower(7));
        System.out.println(set.floor(19));
        System.out.println(set.first());
        System.out.println(set.last());

        SortedSet<Integer>set1= new TreeSet<>();
        set1.add(18);
        set1.add(333);
        set1.add(100);
        set1.add(1);
        set1.add(50);
        System.out.println(set1.tailSet(45));
        System.out.println(set1.headSet(100));
        System.out.println(set1.subSet(2,1000));
    }
}

/*
      1. TreeSet is a class in the java.util package that implements the Set interface. It stores unique elements in a sorted order and
         does not allow duplicates. The elements are ordered either by their natural ordering (if they implement the Comparable interface)
         or by a Comparator provided at the time of creation.

      2. Properties of TreeSet

           - Sorted Order: Elements are stored in ascending order by default (natural ordering) or according to a custom Comparator.

           - No Duplicates: Like all Set implementations, TreeSet does not allow duplicate elements. If you try to add a duplicate, the
                            operation is ignored.

           - Null Elements: TreeSet does not allow null elements (since Java 7), as it relies on comparisons for ordering, and null
                            cannot be compared.

           - Non-Synchronized: TreeSet is not thread-safe. For thread-safe operations, you can use Collections.synchronizedSortedSet
                               (new TreeSet<>()).

           - Fail-Fast Iterator: The iterator returned by TreeSet is fail-fast, meaning it throws a ConcurrentModificationException if
                                 the set is modified structurally during iteration (except via the iterator's own remove method).

           - Balanced Tree: Internally, TreeSet uses a Red-Black Tree, ensuring efficient operations with logarithmic time complexity..


     - Internal Implementation

                 - TreeSet is implemented using a TreeMap internally, where:

                         1.  The elements of the TreeSet are stored as keys in the TreeMap.
                         2.  The values in the TreeMap are dummy objects (typically null or a constant object).
                         3.  The TreeMap is a self-balancing Red-Black Tree, a type of binary search tree where each node has an extra bit
                             to denote its color (red or black). This ensures the tree remains balanced, guaranteeing logarithmic time
                             complexity for operations.

                 - Key aspects of the internal implementation:

                 - Red-Black Tree: The Red-Black Tree ensures that the height of the tree is always O(log n), where n is the number of
                                 elements. This is achieved through properties like:

                 - Every node is either red or black.
                 - The root is black.
                 - All leaves (NIL nodes) are black.
                 - If a node is red, both its children are black.
                 - Every path from a node to its descendant leaves contains the same number of black nodes.


                 - Comparison Mechanism: Elements are compared using either the compareTo method (for Comparable objects) or a provided
                   Comparator.

                 - Storage: Only unique elements are stored, and duplicates are discarded by checking equality via comparisons.

---------------------------------------------------------------------------------------------------------------------------------------

        - Interfaces Implemented by TreeSet

             TreeSet implements the following interfaces:

Set: Provides the basic set operations (no duplicates).
SortedSet: Adds the ability to maintain elements in sorted order and provides methods like first(), last(), headSet(), tailSet(), and subSet().
NavigableSet: Extends SortedSet to provide navigation methods like lower(), floor(), ceiling(), higher(), pollFirst(), and pollLast().
Collection: Inherited indirectly via Set, providing general collection methods.
Iterable: Allows iteration over the elements.
Serializable and Cloneable: TreeSet supports serialization and cloning.

----------------------------------------------------------------------------------------------------------------------------------

    - Uses of TreeSet

         TreeSet is used in scenarios where you need:

            - Sorted Unique Elements: When you need a collection of unique elements in sorted order (e.g., maintaining a sorted list of
                                      names or numbers).

            - Range Queries: To efficiently retrieve subsets of elements within a range (e.g., all elements between 10 and 20).

            - Navigational Operations: To find elements like the smallest value greater than or equal to a given value (ceiling) or the
                                       largest value less than or equal to a given value (floor).

            - Efficient Searching: To perform fast searches, insertions, and deletions with logarithmic time complexity.

            - Priority Queue Alternative: When you need a sorted collection with unique elements but don’t require the full functionality
                                          of a priority queue.


       - Example Use Cases:

            - Storing a list of unique student roll numbers in sorted order.
            - Implementing a dictionary where words are stored in alphabetical order.
            - Finding elements within a specific range (e.g., all transactions between two dates).

-----------------------------------------------------------------------------------------------------------------------------

       - Time Complexity

          The time complexity of common operations in TreeSet is based on the Red-Black Tree implementation:

                - Add (add): O(log n) – Inserts an element and rebalances the tree if necessary.
                - Remove (remove): O(log n) – Removes an element and rebalances the tree.
                - Search (contains): O(log n) – Searches for an element using binary search tree properties.
                - Size (size): O(1) – Returns the number of elements.
                - Iteration: O(n) – Iterating over all elements.
                - Subset Operations (subSet, headSet, tailSet): O(log n) – For creating views of the set.
                - Navigational Methods (ceiling, floor, higher, lower): O(log n) – To find elements relative to a given value.
                - Poll Operations (pollFirst, pollLast): O(log n) – Retrieves and removes the first or last element.

       - Space Complexity:

                - O(n) – Storage for n elements in the Red-Black Tree.

-----------------------------------------------------------------------------------------------------------------------------

                Key Methods of TreeSet

Basic Operations:

add(E e): Adds an element if it’s not already present.
remove(Object o): Removes the specified element.
contains(Object o): Checks if the set contains the element.
size(): Returns the number of elements.
clear(): Removes all elements.


Navigational Methods:

first(): Returns the first (lowest) element.
last(): Returns the last (highest) element.
ceiling(E e): Returns the smallest element >= e.
floor(E e): Returns the largest element <= e.
higher(E e): Returns the smallest element > e.
lower(E e): Returns the largest element < e.


Subset Methods:

subSet(E from, boolean fromInclusive, E to, boolean toInclusive): Returns a view of the portion of the set.
headSet(E to, boolean inclusive): Returns elements < to (or <= if inclusive).
tailSet(E from, boolean inclusive): Returns elements >= from (or > if not inclusive).


Poll Methods:

pollFirst(): Retrieves and removes the first element.
pollLast(): Retrieves and removes the last element.*/ // Tree set