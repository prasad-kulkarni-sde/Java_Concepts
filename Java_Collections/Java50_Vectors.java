package Java_Collections;

import java.util.Vector;

public class Java50_Vectors {
    public static void main(String[] args) {
        Vector<Integer> new_vector= new Vector<>(18,7);
        //we can also create vector as new_vector.capacity() or new_vector.capacity(18 -- initial capacity));

        new_vector.add(45);
        new_vector.add(333);
        new_vector.add(10);
        new_vector.add(1,69); //we can also add element at our desired index
        System.out.println(new_vector);
        new_vector.remove(Integer.valueOf(333)); //we can remove element by providing either particular index or actual element
        System.out.println("after removal, vector looks like "+new_vector);

        System.out.println(new_vector.get(1));

        new_vector.set(1,333); // we can replace element in particular index using set
        System.out.println(new_vector);

        System.out.println(new_vector.capacity()); //returns capacity
        System.out.println(new_vector.size());  // returns size


    }
}

/*

     1. In Java, Vector is a class in the java.util package that represents a dynamic array or a resizable list of objects. It was
     introduced in Java 1.0 as part of the original Java Collections API and is considered a legacy class. Vector implements the
     List interface (since Java 1.2), making it compatible with the modern Java Collections Framework.

     2. It is similar to ArrayList but with key differences, primarily in thread-safety. Vectors are used when you need a growable
     array that can store elements of any type (including primitives via autoboxing or objects). They are particularly useful in
     scenarios requiring thread-safe operations without external synchronization, such as in multi-threaded environments where
     multiple threads might access the collection concurrently.

     3.However, due to its legacy status and performance overhead, modern Java development often prefers ArrayList for
      single-threaded applications or CopyOnWriteArrayList for thread-safe read-heavy scenarios.

     - Properties of Vectors

         1. Dynamic Resizing: Vectors automatically grow when more elements are added beyond their current capacity.
                              By default, the capacity doubles (100% increase) when full, but you can specify a fixed increment.

         2. Thread-Safety: All methods are synchronized, making Vector safe for use in multi-threaded environments without
                           needing external locks (e.g., synchronized blocks).

         3. Order Preservation: Elements are stored in the order they are added (insertion order).

         4. Allows Duplicates and Nulls: You can add duplicate elements and null values.

         5. Initial Capacity: Defaults to 10 if not specified.

         6. Capacity vs. Size: capacity() returns the current allocated space, while size() returns the number of elements
                               actually stored.

         7. Random Access: Supports fast index-based access.

         8. Implements Interfaces: List<E>, RandomAccess, Cloneable, Serializable.

         9. Not Type-Safe by Default: Like other pre-generics collections, but generics can be used (e.g., Vector<String>).

         10. Legacy Enumeration: Supports Enumeration for iteration, in addition to modern iterators.

---------------------------------------------------------------------------------------------------------------------------------

 - Methods of Vectors

     Vector provides methods from the List interface, plus some legacy methods for backward compatibility. Here's a categorized
     list of key methods:

   1. Addition Methods

     add(E element): Adds the element to the end. Returns true.
     add(int index, E element): Inserts the element at the specified index.
     addElement(E obj): Legacy method equivalent to add(E element).
     addAll(Collection<? extends E> c): Adds all elements from another collection to the end.
     addAll(int index, Collection<? extends E> c): Adds all elements from another collection starting at the specified index.

   2. Removal Methods

     remove(int index): Removes the element at the specified index and returns it.
     remove(Object o): Removes the first occurrence of the specified element. Returns true if found.
     removeElement(Object obj): Legacy method equivalent to remove(Object o).
     removeElementAt(int index): Legacy method equivalent to remove(int index).
     removeAll(Collection<?> c): Removes all elements that are in the given collection.
     clear(): Removes all elements (sets size to 0).
     removeAllElements(): Legacy method equivalent to clear().

   3. Access and Modification Methods

     get(int index): Returns the element at the specified index.
     set(int index, E element): Replaces the element at the specified index and returns the old element.
     setElementAt(E obj, int index): Legacy method equivalent to set(int index, E element).
     elementAt(int index): Legacy method equivalent to get(int index).
     firstElement(): Returns the first element (index 0).
     lastElement(): Returns the last element.
     indexOf(Object o): Returns the index of the first occurrence of the element, or -1 if not found.
     lastIndexOf(Object o): Returns the index of the last occurrence of the element, or -1 if not found.

   4. Size and Capacity Methods

     size(): Returns the number of elements.
     capacity(): Returns the current capacity (allocated space).
     ensureCapacity(int minCapacity): Increases capacity if necessary to at least the specified minimum.
     trimToSize(): Trims the capacity to match the current size (frees unused space).
     setSize(int newSize): Sets the size; if larger, adds nulls; if smaller, removes elements from the end.

   5. Iteration and Search Methods

     iterator(): Returns an Iterator for traversing elements.
     listIterator(): Returns a ListIterator for bidirectional traversal.
     elements(): Returns an Enumeration (legacy iterator) for elements.
     contains(Object o): Returns true if the Vector contains the element.
     containsAll(Collection<?> c): Returns true if the Vector contains all elements in the collection.

   6. Other Methods

     clone(): Returns a shallow copy of the Vector.
     toArray(): Returns an array containing all elements.
     toString(): Returns a string representation of the Vector.

    Note: Many legacy methods (e.g., those ending in "Element") are retained for compatibility but are discouraged in new code.
          Prefer the List interface methods.

----------------------------------------------------------------------------------------------------------------------------------

   Time Complexity

   Operation	       Average Time Complexity	         Notes
     add(E e)	           O(1), Amortized	       O(n) when resize triggered
     add(index, E e)	   O(n)	                   Needs element shifting
     get(index)	           O(1)	                   Array indexed direct access
     set(index, E e)	   O(1)	                   Array indexed direct set
     remove(index)	       O(n)	                   Shifts elements
     contains(Object o)	   O(n)	                   Linear search
     size()	               O(1)
     Iterator traversal	   O(n)

---------------------------------------------------------------------------------------------------------------------------------

    - Pros of Vector Over Other Collections

       1. Thread safety: Methods are synchronized for use as a thread-safe list without external synchronization.
       2. Legacy support: Useful when working with legacy code that uses Vector.
       3. Dynamic Resizing: Grows as needed, so no need to predefine array size.
       4. Insertion order maintained: Like ArrayList, order is preserved.
       5. Supports Enumeration: Can traverse using both Enumeration and Iterator.

    - Cons Compared to Other Collections

       1. Slower Performance: Synchronization overhead makes all operations slower than unsynchronized collections like ArrayList,
                              especially in single-threaded scenarios.
       2. Obsolete for New Code: Preferred only when thread safety is definitively needed; otherwise, ArrayList (for general use)
                                 and CopyOnWriteArrayList or Collections.synchronizedList (for concurrent access) are recommended.
       3. Memory Overhead when Growing: Like other resizing arrays, may incur overhead due to copying elements during resize–tune
                                        the initial capacity wisely.
       4. Bulk Operations Still Linear: Insertions/removals—except at the end—are O(n) time due to needing to shift array elements.

    - When to Use Vector

       Legacy codebases requiring thread-safe collections.
       Scenarios with real multithreaded list access, but note: modern concurrency collections are preferred.
       Situations where Enumeration is needed (rare in modern code).

    - When Not to Use Vector

       New applications: Prefer ArrayList or concurrent collections.
       Single-threaded contexts: Use ArrayList for better performance.
       High concurrency: Use specialized concurrent collections like CopyOnWriteArrayList or ConcurrentLinkedQueue for better scalability.

     Vectors remain in Java for backward compatibility and very specific thread-safety use cases, but for most new desktop/server
      applications, modern alternatives are better suited.       */