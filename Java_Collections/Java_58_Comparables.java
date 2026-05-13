package Java_Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class employee implements Comparable<employee>{
    private int id;
    private String name;
    @Override
//    public int compareTo(employee o) {
//        return o.id-this.id;
//    }
    public int compareTo(employee o) {
        return this.name.compareTo(o.name);
    }

    public employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
public class Java_58_Comparables {
    public static void main(String[] args) {
        List<employee> list= new ArrayList<>();
        list.add(new employee(45,"Hitman"));
        list.add(new employee(18,"King"));
        list.add(new employee(7,"Thala"));
        Collections.sort(list);
        System.out.println(list);

    }
}

/*

       1. In Java, Comparable is an interface defined in the java.lang package. It is used to impose a natural ordering on objects of a class.
          By implementing this interface, a class indicates that its instances can be compared to each other in a consistent, total order
          (e.g., numerical order for numbers, lexicographical order for strings). This natural ordering is often the default way objects of
          that type should be sorted or arranged.

       2. The Comparable interface is generic, written as Comparable<T>, where T is the type of objects being compared (typically the class
          itself). For example, built-in classes like String, Integer, and Date implement Comparable to define their natural order.

      - Use Cases

         The Comparable interface is primarily used in scenarios where objects need to be ordered or sorted automatically, without requiring
         an external comparison logic. Common use cases include:

              1. Sorting Collections: When sorting lists or arrays of objects using methods like Collections.sort() or Arrays.sort().
                                      For instance, sorting a list of Employee objects by their salary or name.

              2. Ordered Data Structures: In structures like TreeSet or TreeMap, which maintain elements in sorted order. These require elements
                                          to be comparable to avoid ClassCastException.

              3. Priority Queues: In PriorityQueue, where elements are ordered based on their natural ordering for efficient retrieval of the
                                  highest/lowest priority item.

              4. Searching Algorithms: Enabling binary search in sorted collections via Collections.binarySearch(), which assumes natural ordering.

              5. Real-World Examples:

                  - Sorting products in an e-commerce app by price (numerical order).
                  - Arranging dates in a calendar app chronologically.
                  - Ordering strings alphabetically in a dictionary or search result.

       If natural ordering isn't sufficient or needs customization, you might use Comparator instead (e.g., for sorting in multiple ways like
       ascending/descending or by different fields).

       Return value:

          Negative integer (e.g., -1) if this is less than o.
          Zero (0) if this is equal to o.
          Positive integer (e.g., 1) if this is greater than o.


      - Properties

         The Comparable interface and its implementations should adhere to these key properties for correct behavior:

            - Total Ordering: Every pair of objects must be comparable (no incomparable elements).
            - Reflexive: For any object x, x.compareTo(x) == 0.
            - Symmetric: If x.compareTo(y) > 0, then y.compareTo(x) < 0 (and similarly for equality and less-than).
            - Transitive: If x.compareTo(y) > 0 and y.compareTo(z) > 0, then x.compareTo(z) > 0.
            - Consistent with Equals: Strongly recommended (though not required) that (x.compareTo(y) == 0) == x.equals(y). Violating this can
                                      lead to issues in sets or maps.
            - Null Handling: compareTo should typically throw NullPointerException for null arguments.
            - Thread-Safety: Not inherently thread-safe; depends on the implementing class.
            - Performance: The compareTo method should be efficient (O(1) ideally) since it's called frequently in sorting algorithms
                           like quicksort (O(n log n) time).

       Violating these properties can cause sorting algorithms to fail, infinite loops, or incorrect results in ordered collections.

        - Importance in Java

             Comparable is fundamental to Java's ecosystem for several reasons:

              - Enables Natural Ordering: It provides a standardized way for objects to define their inherent order, making code reusable and
                                          intuitive (e.g., why String sorts alphabetically by default).

              - Integration with Java Collections Framework: Essential for core utilities like sorting, searching, and ordered sets/maps.
                                                             Without it, you'd need custom Comparator objects everywhere, increasing complexity.

              - Promotes Consistency and Comparability: Encourages developers to think about object equality and ordering early, leading to more
                                                        robust data models.

              - Efficiency in Algorithms: Supports efficient operations in data structures (e.g., balanced trees in TreeSet maintain O(log n)
                                          insertion/lookup).

              - Backward Compatibility and Extensibility: Many Java APIs (e.g., SQL result sets, streams) rely on it. It's been part of Java since
                                                          version 1.2, influencing design patterns like the Strategy pattern (via Comparator as
                                                          an alternative).

              - Error Prevention: Generics in Comparable<T> (since Java 5) prevent type mismatches at compile time.

*/