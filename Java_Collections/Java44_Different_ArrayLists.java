package Java_Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Java44_Different_ArrayLists {
    public static void main(String[] args) {
        List<Integer> list3= Arrays.asList(5,7,45,18,333);
        System.out.println(list3.getClass().getName()); // gets you the name of class list3 belongs to

        list3.set(0,10);      // we cannot add or remove element from the list3 as it is asList, but we can replace existing element with
                                 //different element
        System.out.println(list3);

//-------------------------------------------------------------------------------------------------------

        List<Float> list4= List.of(1.25f,5.63f,4.5f,7.0f,1.0f);
        System.out.println(list4);

        // List.of is immutable, we cannot add,remove, replace elements from it

        List<Integer> list5= new ArrayList<>(list3);  //asList cannot be modifed but we can pass it as collection in arrayList to copy its elements
                                                       // in new arrayList
        list5.add(55);
        System.out.println(list5);

        List<Float> list6= new ArrayList<>(list4);   // same for List.of
        //list6.addAll(list4); amother method to add all elements of list4 to list6
        list6.add(2.0f);
        System.out.println(list6);
        System.out.println(list4.getClass().getName());

        Float [] abc= list4.toArray(new Float[0]);
        System.out.println(abc.getClass().getName());

        list6.sort(null);   //sorts the list
        System.out.println(list6);

    }
}
/*
What is Arrays.asList()?

       Definition: Arrays.asList(T... a) is a static utility method in the java.util.Arrays class that converts an array (or varargs) of objects
                   into a List<T>.

       Package: java.util

       Return Type: A List<T> backed by the original array.

       Purpose: It provides a convenient way to create a fixed-size List view of an array, enabling the use of List interface methods on array data
                without copying the elements into a new structure like ArrayList.

Key Characteristics of Arrays.asList():

       1. Fixed-Size List:

             - The returned List is a view of the original array, meaning it is backed by the array. It also allows Modifications to the
                list (e.g., set(int index,T element)), which directly affect the underlying array, and vice versa.

             - The list is fixed-size: you cannot add or remove elements (e.g., add() or remove() throws UnsupportedOperationException).

       2. Type Safety:

             - Uses generics (e.g., List<String>), ensuring type safety at compile time.

             - Works with reference types (e.g., String, Integer) but not primitive types directly (e.g., int[] must be converted to Integer[]).

       3. Null Handling: Allows null elements if the array contains them.

       4. Not a Full ArrayList: The returned List is not an instance of java.util.ArrayList but a private static class Arrays.
                                ArrayList (not to be confused with java.util.ArrayList).

Superclass and Implementation

      i. Superclass/Interface: The List returned by Arrays.asList() implements:

         -  List<T> interface (and thus Collection<T> and Iterable<T>).
         -  The actual implementation is a private static inner class called Arrays.ArrayList (in java.util.Arrays), which is distinct from
            java.util.ArrayList.

     ii. Key Interfaces Implemented:

         - List<T>: Provides methods like get, set, indexOf, contains, and subList.
         - RandomAccess: Indicates efficient index-based access (O(1)), similar to java.util.ArrayList.
         - Serializable: The list is serializable if the elements are.

     iii. Relationship with java.util.ArrayList

        - Not an Instance of java.util.ArrayList:
              The List returned by Arrays.asList() is an instance of Arrays.ArrayList, a lightweight, fixed-size wrapper around the original array.
              java.util.ArrayList is a resizable, general-purpose implementation of the List interface with its own internal dynamic array.

       - Key Differences:

              Size: Arrays.asList() returns a fixed-size list; java.util.ArrayList is resizable.
              Backing: Arrays.ArrayList is directly backed by the input array (modifications reflect in both); java.util.ArrayList creates a copy of
                       data and manages its own array.
              Operations: Arrays.ArrayList does not support add, remove, or other structural modifications; java.util.ArrayList supports all List
                          operations.
              Memory Efficiency: Arrays.ArrayList is more memory-efficient since it reuses the original array; java.util.ArrayList allocates a new array.

        - Conversion to java.util.ArrayList:

             i. To make the list resizable or fully functional, you can wrap the result in a java.util.ArrayList:

List<String> list = new ArrayList<>(Arrays.asList("Apple", "Banana"));

             ii. This creates a new ArrayList that copies the elements from the Arrays.asList() result, allowing structural modifications.


       - Purpose of Arrays.asList()

           1. Bridge Between Arrays and Collections: Converts arrays to List for use with APIs that expect collections
                                                     (e.g., Collections utility methods, stream operations).

           2. Convenience: Simplifies creating a List from an array or varargs without manually adding elements.

           3. Lightweight View: Provides a List interface without copying the array, saving memory for read-only or limited-modification scenarios.

           4. Interoperability: Enables array data to be used with List-based methods like contains, indexOf, or streams.


*/

/*
     The List.of() method is part of the Java Collections Framework, introduced in Java 9, and is a factory method in the List interface
     (located in java.util). It is designed to create immutable lists in a concise and efficient manner.

     What is List.of()?

         Definition: List.of() is a set of static factory methods in the java.util.List interface that create immutable lists from zero or more
                     elements, either specified individually (varargs) or from an array.
         Package: java.util
         Return Type: A List<E> that is immutable (cannot be modified after creation).
         Variants: Multiple overloaded versions exist:
                   1. List.of(): Creates an empty immutable list.
                   2. List.of(E e1): Creates a single-element immutable list.
                   3. List.of(E e1, E e2, ..., E eN): Creates an immutable list with up to 10 elements (varargs).
                   4. List.of(E... elements): Creates an immutable list from a variable number of elements.

    - Purpose of List.of() :

         1. Create Immutable Lists:
                 Provides a concise way to create lists that cannot be modified, ensuring data integrity.
         2. Simplify Code:
                 Replaces verbose constructions like Collections.unmodifiableList(new ArrayList<>(Arrays.asList(...))).
         3. API Compatibility:
                 Returns a List that can be used with any API expecting a List interface, such as stream operations or methods in the Collections class.
         4. Memory Efficiency:
                 Optimized for small, fixed-size lists without the overhead of a resizable structure.
         5. Modern Java Support:
                 Designed for use with Java 9+ features, such as immutable collections and streams.               */