package Java_Advanced;

import java.util.ArrayList;
import java.util.List;

class animal1<T>{
    T parameter;
    void setParameter(T parameter){
        this.parameter= parameter;
    }
    T getParameter(){
        return parameter;
    }
}

class dog1 <T> extends animal1{
    T parameter;
    void setParameter1(T parameter){
        this.parameter= parameter;
    }
    T getParameter(){
        return parameter;
    }
}

public class Java37_Genrics_Wildcards {
    static void print_anything(List <?> animal){
        for(Object obj: animal){
            System.out.print(obj + " ");     // wild card is mostly used inside method parameter like this
        }
    }

    /*✅ So what's the use of <?> here?

            1. This is known as a "Unbounded Wildcard", and it means:
            2. I don’t care what the type is — it could be List<String>, List<Integer>, List<Dog>, etc. Just give me some list.”
            3. This is mostly used for retrieving i.e. reading purpose, Because Java doesn’t know the actual type inside the list, so it
               prevents you from adding anything (except null, we can add null) to maintain type safety.

    🧠 So what's the point of <?>?

           1. You use wildcards like <?> when you want to write generic methods that can accept lists of any type — but only when you don't
               need to modify them.
           2. It's great for "read-only" purposes — like printing or calculating something from the elements.*/

    static void display_it(List<? extends animal> animal2){ // here, we used extends keyword, so we were able to use referenc  e as animal now
                                                            // as we used reference of object  last time in print_anything function
        for (animal ani: animal2){
            System.out.println(ani+" ");
        }
    }

    public static void main(String[] args) {

        /* In last code, we said that generics are invariant, here to make them variant, wildcard is used <?>, with the help of this wildcard,
           we can achieve covariance in generics, so if you're creating an object of Integer, you can give the reference of Number class using
           wildcards in generics now */

         /* animal1 <Number> ani= new animal1<Integer>(); here if we want to write it like this, compiler will throw an error
           it is because of invariance in Java generics, it can be corrected using wildcards */

        animal1 <? extends Number> ani= new dog1<Integer>();

        ArrayList<Float> fl= new ArrayList<>();
        fl.add(1.2f);
        fl.add(5.9f);
        fl.add(45.7f);
        List<? extends Float> l= fl;
        for ( Float ml: l) {
            System.out.print(ml + " ");}

//----------------------------------------------------------------------------------------------------------------------------------------------

        List<Integer> newlist= new ArrayList<>();
        newlist.add(25);
        newlist.add(95);
        newlist.add(45);
        List <? extends Integer> li= newlist;
        for (Integer ar: li) {
            System.out.print(ar+" ");   // as you can see, we can retrieve elements using this
        }
        //li.add(2); we can only use li for reading or retrieving purpose and not to add anything because type is unknown


        System.out.println();
        List<animal> al = new ArrayList<>();
        al.add(new dog());
        al.add(new husky());
        al.add(new kalu());
        al.add(new cat());
        // al.add(new Object());  can't add this as object class does not extend animal
        al.add(new animal());
        display_it(al);
        // list al shows that we can retrieve objects from class and use them, which extends animal class

        List<cat> meow= new ArrayList<>();
        meow.add(new cat());
        meow.add(new kalu());
        // meow.add(new dog()); this cannot be used as cat does not extend dog
        display_it(meow); // we can use display function because cat extends animal
    }
}

/* 1. In Java generics, wildcards (?, ? extends Type, ? super Type) provide flexibility when working with generic types, allowing
      methods and classes to operate on a range of types rather than a specific one.

   2. While type parameters (<T>) are powerful, they are not always sufficient or practical for certain scenarios. Wildcards address
      specific use cases where type parameters are too rigid or restrictive, particularly when dealing with collections or methods
      that need to work with unknown or partially known types.

   3. They are typically used in method parameters, return types, or variable declarations when you want to work with generic types
      flexibly without committing to a specific type.

   There are three types of wildcards:

1. Unbounded Wildcard (?):

       - Represents any type (equivalent to ? extends Object).
       - Used when you don’t care about the specific type but want to work with any generic type.

2. Upper-Bounded Wildcard (? extends Type):

       - Represents a type that is Type or a subtype of Type.
       - Used when you need to read from a generic structure (e.g., a List<? extends Number> can hold List<Integer> or
         List<Double>).

3. Lower-Bounded Wildcard (? super Type):

       - Represents a type that is Type or a supertype of Type.
       - Used when you need to write to a generic structure (e.g., a List<? super Integer> can hold List<Integer>, List<Number>,
         or List<Object>).

 - Why Use Wildcards Instead of <T>?

   The type parameter <T> is a placeholder for a specific type that is defined when a generic class or method is used. While <T> is
    great for defining generic classes or methods that operate on a consistent type, it is not always flexible enough for scenarios
    you need to work with a range of types or an unknown type. Wildcards provide this flexibility, especially in method signatures
    and when dealing with collections.

- Upper bounded wildcard (? extends animal)

1. Represents a Type or Its Subtypes:

       - An upper-bounded wildcard (? extends Type) indicates that the generic type can be Type or any class/interface that extends or implements Type.
       - Example: List<? extends Number> can hold List<Number>, List<Integer>, List<Double>, etc., because Integer and Double are subtypes of Number.

2. Read-Only Access (Producer Role):

       - Upper-bounded wildcards are used when you need to read from a generic structure, following the PECS principle (Producer Extends, Consumer Super).
       - You can safely retrieve elements as Type (the upper bound) because all elements in the structure are guaranteed to be instances of
          Type or its subtypes.
       - This method can accept List<Integer>, List<Double>, etc., and read elements as Number.

3. No Writing (Except null):

       - You cannot add elements to a structure with an upper-bounded wildcard (except null), because the exact type is unknown, and adding an
          element could violate type safety.

       Reason: The compiler doesn’t know whether list is a List<Integer>, List<Double>, etc., so it prevents additions to avoid type mismatches.

4. Type Safety for Reading:

      - When reading from a structure with ? extends Type, the compiler guarantees that all elements are of type Type or its subtypes, so you
         can treat them as Type.

5. Flexible Method Parameters:

      - Upper-bounded wildcards make method signatures more flexible by allowing a range of types rather than a specific type.

           eg- public double sum(List<? extends Number> list) {
               double total = 0.0;
               for (Number num : list) {
                   total += num.doubleValue();
               }
               return total;
           }

        - This method accepts List<Integer>, List<Double>, List<Float>, etc., without needing a specific type parameter.

6. Inheritance Support:

        - Upper-bounded wildcards respect the inheritance hierarchy of the bound type.

               Example: If Integer and Double extend Number, a List<? extends Number> can hold either, and you can call methods defined in
                        Number (e.g., doubleValue()).
7. Type Erasure Impact:

        - Due to type erasure, the wildcard ? extends Type is erased to Type at runtime. This means the runtime type of the structure is Type,
           but the compiler enforces type safety at compile time.

          Example: A List<? extends Number> is treated as a List<Number> at runtime, but the compiler prevents unsafe operations.

8. Cannot Instantiate Generic Type:

         - You cannot create instances of the wildcard type (e.g., new T() where T is ? extends Type) because the exact type is unknown.
         - Workaround: Use factories or pass a Class object.

9. Use in Collections and APIs:

         - Upper-bounded wildcards are commonly used in Java’s Collections API and other libraries for methods that need to read from collections
           of related types.
         - Example: Collections.max(Collection<? extends Comparable>) accepts any collection of Comparable objects or their subtypes.

10. Compatibility with Polymorphism:

         - Upper-bounded wildcards align with Java’s polymorphic behavior, allowing methods to work with a hierarchy of types without needing
           to know the exact subtype.
         - Example:

         - public void process(List<? extends Shape> shapes) {
              for (Shape shape : shapes) {
                  shape.draw(); // Calls draw() on any Shape subtype
                  }
              }
         - Works with List<Circle>, List<Rectangle>, etc., where Circle and Rectangle extend Shape.

11. Limitations on Method Calls:

         - You can only call methods defined in the upper bound (Type) or its superclasses/interfaces.
         - Example: For List<? extends Number>, you can call Number methods like doubleValue(), but not Integer-specific methods unless you cast.

12. Nested Wildcards:

         - Upper-bounded wildcards can be nested, though this can reduce readability.
         - Example: List<? extends List<? extends Number>> represents a list of lists, where each inner list contains elements that are subtypes
            of Number.

- Why These Properties Matter

       The properties of upper-bounded wildcards make them ideal for scenarios where:

        - You need to read data from a generic structure without modifying it.
        - You want to write flexible methods that can handle a range of related types (e.g., any subtype of Number).
        - You want to ensure type safety while working with polymorphic hierarchies.

        They align with the PECS principle (Producer Extends, Consumer Super), where ? extends Type is used for “producer” roles (reading data)
         because it guarantees that the elements are of type Type or its subtypes.
 */