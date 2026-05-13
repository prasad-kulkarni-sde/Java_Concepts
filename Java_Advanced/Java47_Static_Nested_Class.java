package Java_Advanced;

class school{
    private String teacher;
    private int Students;

    school(String teacher, int Students, String wing){
        this.Students=Students;
        this.teacher=teacher;
        System.out.println("School has "+Students+" Number of students, their teacher's name is "+teacher+ " building wing is "+wing);
    }
    static class building{
        private String wing;
        building(String wing){
            this.wing=wing;
        }

        public String getWing() {
            return wing;
        }
    }
}
public class Java47_Static_Nested_Class {
    public static void main(String[] args) {
        school sc= new school("Sonvalkar Sir",61,"A");
        school.building ABC= new school.building("A");
        System.out.println(ABC.getWing());

    }
}

/*

  1. A static nested class is a class defined inside another class and marked as static. It behaves like a top-level class but is scoped within the
     outer class for organizational purposes. Since it is static, it is associated with the outer class itself rather than any specific instance of
     the outer class.

-----------------------------------------------------------------------------------------------------------------------------------
  2. Static nested classes are used when you need a class that is logically related to the outer class but does not depend on an instance of the outer
     class. They provide a way to organize code while keeping related classes together without the overhead of maintaining a reference to an outer class
     instance.

-----------------------------------------------------------------------------------------------------------------------------------
  3. The primary needs include:

         A. Logical Grouping:

         Static nested classes group related functionality within the outer class’s namespace, improving code organization and readability.
         Example: A Builder class inside a Car class to construct Car objects.


         B. Independence from Outer Class Instance:

         Unlike member inner classes, static nested classes do not require an outer class instance, making them more lightweight and reusable.
         Example: A utility class that performs operations related to the outer class but doesn’t need its instance state.


         C. Encapsulation:

         Static nested classes can be declared private or protected to restrict access, encapsulating helper logic within the outer class.
         Example: A private static nested class to represent a node in a data structure like a tree.


         D. Static Context:

         They are useful when the nested class needs to operate in a static context, such as accessing static fields or methods of the outer class.
         Example: A static nested class to manage a shared resource or configuration.

-----------------------------------------------------------------------------------------------------------------------------------
   4. Special Properties of Static Nested Classes:

        A. No Outer Class Instance Required:

              A static nested class does not hold an implicit reference to an instance of the outer class, making it independent.
              Instantiation: OuterClass.StaticNestedClass nested = new OuterClass.StaticNestedClass();

        B. Access to Static Members Only:

             A static nested class can only access the static fields and methods of the outer class, not its instance (non-static) members.
             To access instance members, you would need to pass an instance of the outer class explicitly.

        C. Static Members Allowed:

             Unlike member inner classes, static nested classes can have static fields, methods, and initializers, as they are not tied to an instance.

        D. Access Modifiers:

             Like member inner classes, static nested classes can have access modifiers (public, protected, private, or package-private) to control
             their visibility.

        E. Memory Efficiency:

             Since they don’t maintain a reference to an outer class instance, static nested classes are more memory-efficient than member inner
             classes.

        F. Top-Level Class Behavior:

             A static nested class behaves like a top-level class scoped within the outer class. It can be used independently of the outer class’s
             lifecycle.

-----------------------------------------------------------------------------------------------------------------------------------
   5.  When to Use Static Nested Class vs. Member Inner Class

        Use a Static Nested Class when:

           The nested class does not need to access instance-specific data of the outer class.
           The nested class is logically related to the outer class but can operate independently.
           You need to define static members or methods in the nested class.
           Examples: Builder classes, utility classes, or configuration holders.


        Use a Member Inner Class when:

           The nested class needs to access instance-specific (non-static) fields or methods of the outer class.
           The nested class is tightly coupled to an instance of the outer class.
           The nested class represents an entity that only makes sense in the context of the outer class instance.
           Examples: Nodes in a data structure, event listeners, or part-whole relationships.          */