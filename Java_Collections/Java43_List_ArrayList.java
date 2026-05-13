package Java_Collections;
import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Field;

public class Java43_List_ArrayList {
    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {

//-------------------------------------1. Basic Methods in ArrayList-----------------------------------------------------------------------

       ArrayList<Integer> list= new ArrayList<>();  // we can also write this as List<Integer> list= new ArrayList<>();
       list.add(45);  // use "add(e)" to add element e at last index in arraylist
       list.add(2);
       list.add(10);
       System.out.println(list.get(1)); // we use get and write index in bracket to get element at that index
       System.out.println("Size of ArrayList is "+list.size());  // use size to get the size of ArrayList

        for (Integer i: list){
            System.out.print(i+" ");  // we can use for-each loop to get elements in List, we could've used int instead of Integer here as well
        }

        System.out.println(list.contains(5)); // contains returns boolean value, checks if element written in bracket exists in ArrayList

        list.add(1,7); // use add(i,e) to add element e at i th index of ArrayList

        for (Integer i: list){
            System.out.print(i+" ");  // we can see e is added at i th index
        }

        list.remove(1); //with this, we can remove element present at given index, so element 7 is removed now
        list.remove(Integer.valueOf(10));  // this will remove element 10 present in list, index will not be considered
        System.out.println();
        System.out.println("removed 10");

        list.set(1,18); //use set(i,e) to replace element at ith index with element e, so element 2 at first index will be replaced with 18

        System.out.println("updated list "+list); // we can see e is added at i th index, also it's another method to print entire list

// ------------------------- capacity and size properties of ArrayList----------------------------------------------------------------------------

        ArrayList<Integer> new_list= new ArrayList<>(11); // here we've set initial capacity as 11

        Field field = ArrayList.class.getDeclaredField("elementData");
        field.setAccessible(true);
        Object[] elementData = (Object[]) field.get(new_list);
        System.out.println("Initial Capacity : " + elementData.length);

        new_list.add(45);
        new_list.add(18);
        new_list.add(7);
        for (int i = 0; i < 12; i++) {   // but as we're adding more numbers than capacity 11, size will auto-grow
            new_list.add(i);
        }

        elementData = (Object[]) field.get(new_list);
        System.out.println("Capacity after adding elements more than 11 : " + elementData.length);  // actual capacity
        //if more elements gets added than predefined 11 capacity, arraylist increases capacity by 1.5 * current capacity (11)
        System.out.println("Size: " + new_list.size());     // current size


        for (int i = 10; i >= 0; i--) {
            new_list.remove(i);
        }
        elementData = (Object[]) field.get(new_list);
        System.out.println("Capacity after removing element: " + elementData.length);  // actual capacity
        //even after removing elements, arraylist's capacity won't decrease automatically, but we need to call a method as below
        System.out.println("Size: " + new_list.size());     // current size

        new_list.trimToSize(); /* this changes the capacity of Array List and makes it equal to size, to save space, works only when reference
                                  is ArrayList and not List  */
        elementData = (Object[]) field.get(new_list);
        System.out.println("Capacity after using trim to size: " + elementData.length);  // actual capacity


    }
}

/*
       The List interface in the Java Collections Framework is a fundamental part of the java.util package, representing an ordered collection
       (or sequence) of elements that allows duplicates and provides positional access. The List interface defines a collection that maintains
       elements in the order they are inserted, allows duplicates, and supports index-based access (e.g., get(int index)).

       Key Methods of List:

          1. Add/Remove: add(E e), add(int index, E element), remove(int index), remove(Object o).
          2. Access: get(int index), set(int index, E element), indexOf(Object o), lastIndexOf(Object o).
          3. SubList: subList(int fromIndex, int toIndex) for accessing a portion of the list.
          4. Iteration: iterator(), listIterator() (supports bidirectional iteration).
          5. Bulk Operations: addAll(Collection<? extends E> c), containsAll(Collection<?> c).
          6. Stream Support: stream(), parallelStream() (Java 8+).

      Characteristics of List:

          1. Ordered: Elements maintain insertion order (unless explicitly modified).
          2. Indexed: Elements can be accessed, inserted, or removed by their index.
          3. Duplicates Allowed: Multiple identical elements are permitted.
          4. Null Elements: Most implementations, including ArrayList, allow null elements.

-------------------------------------------------------------------------------------------------------------------------------------------

     ArrayList: Detailed Explanation -

         ArrayList is the most widely used implementation of the List interface, backed by a dynamic array that grows or shrinks as needed.
         It is a general-purpose, resizable list suitable for many scenarios.

      - Crucial Properties of ArrayList

         1. Underlying Data Structure: Dynamic array (resizable array).
         2. Internally, ArrayList uses an Object[] array to store elements.
         3. The array grows (by 50% of its current size) when it runs out of space and shrinks when elements are removed to optimize memory.
         4. Capacity:
                  Initial Capacity: Default is 10 (can be specified in the constructor).
                  Dynamic Resizing: Automatically increases capacity when needed (via ensureCapacity(int minCapacity)).
         5. Null Handling: Allows null elements.
         6. Random Access: Implements RandomAccess marker interface, indicating efficient index-based access (O(1) for get and set).
         7. Java Version Enhancements:
                  Java 5: Added generics support.
                  Java 8: Added stream support (stream(), parallelStream()).

      - Characteristics of ArrayList:

         1. Ordered: Maintains the order of insertion unless modified (e.g., via sorting).
         2. Fast Random Access: Accessing elements by index (get(int index)) is O(1) due to the array-based structure.
         3. Dynamic Size: Grows or shrinks automatically as elements are added or removed.
         4. Allows Duplicates: Multiple identical elements are supported.
         5. Null Elements: Can store null values.
         6. Not Thread-Safe: Must be explicitly synchronized (e.g., using Collections.synchronizedList) for multithreaded use.
         7. Performance:
                   Fast for: Random access (get, set), adding/removing elements at the end.
                   Slow for: Insertions/deletions in the middle (O(n) due to array shifting).

      - Advantages of ArrayList:

        1. Fast Random Access: O(1) time for get and set operations due to direct array indexing.
        2. Dynamic Resizing: Automatically adjusts size, making it flexible for varying data sizes.
        3. Memory Efficiency: Uses less memory compared to LinkedList (no node pointers).
        4. Versatility: Suitable for most general-purpose list operations, such as storing, retrieving, and iterating over elements.
        5. Stream Support: Integrates with Java streams for functional-style operations (e.g., filtering, mapping).
        6. Type Safety: Generics ensure compile-time type checking, reducing runtime errors.
        7. Rich API: Inherits List methods for sorting, sublist creation, and bulk operations.

       - Disadvantages of ArrayList

        1. Slow Insertions/Deletions in Middle: Inserting or removing elements at arbitrary indices requires shifting elements, resulting in O(n)
                                                time complexity.
        2. Not Thread-Safe: Requires external synchronization (e.g., Collections.synchronizedList) for concurrent access, which adds overhead.
        3. Memory Overhead for Resizing: Resizing the internal array (when capacity is exceeded) involves creating a new array and copying
                                         elements, which can be costly for large lists.
        4. No Built-in Immutability: ArrayList is mutable by default; creating an immutable view requires Collections.unmodifiableList.
        5. Inefficient for Frequent Modifications at Start: Adding/removing elements at the beginning is O(n) due to shifting all elements.
        6. Primitive Type Overhead: Requires boxing/unboxing for primitives (e.g., int to Integer), which can impact performance in high-performance
                                    scenarios.

       - Use Cases for ArrayList

ArrayList is ideal for scenarios where:

       1. Random Access is Frequent: When you need to access elements by index (e.g., retrieving the 5th element).
                                     Example: Storing a list of user records for quick lookup by ID.
       2. Data is Mostly Appended: Adding elements at the end (e.g., logging events in a sequence).
                                   Example: Maintaining a list of transactions in a banking application.
       3. Order Matters: When insertion order needs to be preserved.
                                   Example: A playlist of songs where order is significant.
       4. Duplicates are Allowed: When multiple identical elements are valid.
                                   Example: A shopping cart with multiple instances of the same item.
       5. General-Purpose Lists: When you need a flexible, resizable list without specific performance constraints for insertions/deletions in the middle.
                                   Example: Storing search results in a web application.

ArrayList is not ideal for:

      1. Frequent insertions/deletions in the middle (use LinkedList instead).
      2. Thread-safe applications without synchronization (use Vector or CopyOnWriteArrayList).
      3. Priority-based processing (use PriorityQueue).
*/
