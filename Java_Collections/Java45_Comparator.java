package Java_Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

class studentINTcomparator implements Comparator<Integer>{

    @Override
    public int compare(Integer o1, Integer o2) {
        return o2-o1;
    }
}

class student_STR_comparator implements Comparator<String>{

    @Override
    public int compare(String o1, String o2) {
        return o1.length() - o2.length();  // if we changed this to o2-o1, we can make sure that string with the highest characters is first
    }
}

class student{
    private double gpa;
    private String name;

    public student( String name,double gpa) {
        this.gpa = gpa;
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public String getName() {
        return name;
    }
}
public class Java45_Comparator {
    public static void main(String[] args) {
        List<Integer> abc= new ArrayList<>();
        abc.add(5);
        abc.add(45);
        abc.add(7);
        abc.sort(null);   // this returns natural sorting in ascending order
        System.out.println(abc);

        abc.sort(new studentINTcomparator()); // now this will return list in descending order
        // another way to print list in reverse order without the need of defining class is abc.sort(Comparator.reverseOrder());
        System.out.println(abc);
//----------------------------------------------------------------------------------------------------------------------------------------------------
        List<String> str= new ArrayList<>();
        str.add("Prasad");
        str.add("Pia");
        str.add("Anita");
        str.add("Pavya");
        str.sort(null); // normal sort will return list sorted in ascending order, to change that, we need to create new class just like above
        System.out.println(str);

        str.sort(Comparator.reverseOrder()); // this will print list in descending alphabetical order, we can custom change the sorting order
                                             //   by defining class
        System.out.println(str);

        str.sort(new student_STR_comparator()); // this will make sure string with the lowest characters is first
        System.out.println(str);

//----------------------------------------------------------------------------------------------------------------------------------------------------
         List<student> students= new ArrayList<>();
         students.add(new student("Prasad",10));
         students.add(new student("Pia",2.5));
         students.add(new student("Mom",2.5));
         students.add(new student("Pavya",4.4));

        //   students.sort(null);  this will throw an error because null here represents natural sorting, but natural sort  isn't available here

        // using below method, we can achieve the sorting as per the gpa received

//        students.sort(((o1, o2) -> {
//            if (o1.getGpa()-o2.getGpa() >0){
//                return -1;
//            }
//            else if(o1.getGpa()-o2.getGpa() <0){
//                return 1;
//            }
//            else{return o1.getName().compareTo(o2.getName());}            /here, we can further sort this, as two students have same gpa, then we can
//                                                                           sort them based on name
//        }));

        // another way to achieve above result is as follows:

        students.sort(Comparator.comparing(student::getGpa).reversed().thenComparing(student::getName));

        for (student i : students){
            System.out.println(i.getName() + " : "+ i.getGpa());
        }


    }

}

/*
     1.  The Java Comparator interface is a powerful tool in the java.util package that allows for custom and flexible ordering of objects in
         Java collections. Unlike the Comparable interface, which defines a natural ordering within the class itself, Comparator provides an
         external mechanism to define one or more custom sorting orders without modifying the class. This makes it particularly useful for
         scenarios where multiple sorting criteria are needed or when the class cannot be modified to implement Comparable.

     2. The Comparator interface is defined in the java.util package and declares two primary methods:

        i. compare(T o1, T o2): Compares two objects (o1 and o2) and returns:

                                Negative integer (e.g., -1): If o1 is less than o2. return O1,O2
                                Zero (0): If o1 is equal to o2.
                                Positive integer (e.g., 1): If o1 is greater than o2. return O2,O1


       ii, equals(Object obj): Inherited from Object. Implementing it is optional since it’s rarely overridden explicitly. Additionally, Comparator
           includes default methods (introduced in Java 8) like reversed(), thenComparing(), and static utility methods like comparing() to simplify
           comparator creation.

    3. Why is Comparator Needed?

        The Comparator interface is needed for the following reasons:

           a. Custom Sorting: Allows sorting objects based on criteria different from their natural ordering (if they implement Comparable) or when
                              no natural ordering exists.
           b. Flexibility: Enables multiple sorting strategies for the same class without modifying its source code.
           c. External Control: Useful for sorting classes that cannot be modified (e.g., third-party classes or final classes).
           d. Dynamic Sorting: Allows sorting logic to be defined at runtime, unlike Comparable, which is fixed at compile-time.
           e. Collections Support: Many Java collections (e.g., TreeSet, TreeMap) and utility methods (e.g., Collections.sort()) accept a
                                   Comparator to define custom ordering.

          Without Comparator, you’d be limited to the natural ordering defined by Comparable, which may not suit all use cases or may not exist
          for some classes.

    4. Key Features of Comparator (Java 8+)

        Java 8 introduced several enhancements to Comparator, making it more concise and flexible:

           a. Static Method: Comparator.comparing

                Creates a Comparator based on a key extracted from the objects.
                  eg - Comparator<Student> rollNoComparator = Comparator.comparing(Student::getRollNo);

           b. Default Method: reversed()

               Reverses the order of an existing Comparator.
                eg - Comparator<Student> reverseNameComparator = Comparator.comparing(Student::getName).reversed();

           c. Default Method: thenComparing

                Chains multiple comparators for multi-level sorting.
               eg - Comparator<Student> combinedComparator = Comparator.comparing(Student::getRollNo).thenComparing(Student::getName);
                This sorts by rollNo first, then by name if rollNo values are equal.

           d. Static Method: nullsFirst and nullsLast

             Handles null values gracefully.
              Comparator<Student> nameComparatorWithNulls = Comparator.comparing(Student::getName, Comparator.nullsLast(String::compareTo)

      5. Best Practices

          1. Use Java 8+ Features: Leverage Comparator.comparing, lambdas, and method references for concise code.
          2. Handle Nulls: Use nullsFirst or nullsLast to handle null values explicitly.
          3. Chain Comparators: Use thenComparing for multi-level sorting.
          4. Avoid Overflow: Use Integer.compare, Double.compare, etc., instead of subtraction (a - b).
          5. Consistency: Ensure the compare method is transitive, symmetric, and reflexive, similar to Comparable.
          6. Immutability: Make Comparator instances immutable to avoid unexpected behavior in concurrent environments.
          7. Reuse Comparators: Define reusable Comparator instances for common sorting criteria.

     6. Real-World Use Cases

         1. E-commerce: Sort products by price, rating, or name dynamically based on user preferences.
         2. Employee Management: Sort employees by salary, department, or hire date in a reporting system.
         3. Task Scheduling: Use a PriorityQueue with a custom Comparator to prioritize tasks by urgency or deadline.
         4. Search Results: Sort search results by relevance, date, or other criteria in a search engine.
         5. Leaderboard Systems: Rank players by score, time, or other metrics in gaming applications.
         6. Third-Party Classes: Sort objects of classes that cannot be modified to implement Comparable.

    7. Limitations of Comparator

        1. Verbosity for Simple Cases: If a class already implements Comparable for the desired ordering, using a Comparator adds unnecessary
                                       complexity.
        2. Runtime Overhead: Creating Comparator instances dynamically (e.g., lambdas) may introduce slight overhead compared to Comparable.
        3. No Default Ordering: Unlike Comparable, Comparator doesn’t provide a default order unless explicitly defined.


);
*/