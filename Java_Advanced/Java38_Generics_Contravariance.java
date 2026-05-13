package Java_Advanced;

import java.util.ArrayList;
import java.util.List;

public class Java38_Generics_Contravariance {
    static void covariance(List <animal> li1){
        li1.add(new dog());
        li1.add(new cat());
        for (animal a: li1) {
            System.out.print(a+" ");

        }
        // as you can see, using invariance, we can achieve both, read-write operation
        // using covariance (? extends animal) we can achieve read operation only
    }
    static void contravariance(List <? super animal > li2){
        li2.add(new cat());
        li2.add(new animal());
        li2.add(new husky());
//        for (animal b : li2){
//            System.out.print(b);       Read operation cannot be done, unless instead of animal b, we write Object b, but then it isn't type safe
//        }
        //li2.add(new creature()); cannot be done
    }
    /* 1. Contravariance uses super keyword, with this, we can make list by using Type element or superclasses of type element
    *  2.  We can set subclasses of type element as objects
    *  3. Point 1 and 2 means that, we can define Creature, Object, animal list using above method, and as object, we can use new animal. new dog etc.
    *  4. because creature, object are superclasses of animal and dog, cat are subclasses of animal.
    *  5. So, with contravariance, we can only achieve write operation and not read.*/

    public static void main(String[] args) {

        List<? super creature> cr1= new ArrayList<>();
        cr1.add(new dog());
        contravariance(cr1);
        for (Object cr : cr1){
            System.out.print(cr + " ");
        }

        List<cat> c1= new ArrayList<>();
        c1.add(new kalu());
        /* contravariance(c1); this won't wort because contravariance can only use list of its super element, though as seen above, it  can use cat
           as object*/
        System.out.println();

        List<Object> o1= new ArrayList<>();
        o1.add(new husky());
        o1.add(new animal());
        contravariance(o1);
        for (Object o : o1){
            System.out.print(o + " ");
        }

    }
}

/*  In Java generics, the lower-bounded wildcard (? super Type) is used to specify that a generic type can be Type or any of its supertypes.
     It is primarily used for write-only operations, allowing safe addition of elements of Type or its subtypes to a generic structure while
     maintaining type safety. Lower-bounded wildcards are particularly useful in scenarios where you need to write to a collection or pass
     objects to methods that accept a broader range of types, following the PECS principle (Producer Extends, Consumer Super).
    
### **General and Important Properties of Lower-Bounded Wildcards (`? super Type`)**

0. You cannot use functions or fields defined in superclass, as at compile time we don't know what superclass's reference going to be used
1. Represents a Type or Its Supertypes:

   - A lower-bounded wildcard (`? super Type`) indicates that the generic type can be `Type` or any of its supertypes
       (e.g., parent classes or interfaces).
   - Example: `List<? super Integer>` can hold `List<Integer>`, `List<Number>`, or `List<Object>`, because `Number` and `Object` are
              supertypes of `Integer`.

2. Write-Only Access (Consumer Role):

   - Lower-bounded wildcards are used when you need to write to a generic structure, following the PECS principle (Producer Extends, Consumer Super).
   - You can safely add elements of `Type` or its subtypes to the structure because any supertype of `Type` can accept such elements.
   - Example:

     public void addIntegers(List<? super Integer> list) {
         list.add(1);
         list.add(2);
     }

     - This method can add `Integer` objects to `List<Integer>`, `List<Number>`, or `List<Object>`.

3. Restricted Reading:

   - When reading from a structure with `? super Type`, the compiler only knows that the elements are of type `Object`,
       because the structure could be holding any supertype of `Type`.
   - Example:

     List<? super Integer> list = new ArrayList<Number>();
     Object obj = list.get(0); // Safe, but returns Object
     Integer num = list.get(0); // Compile-time error: Can't guarantee Integer

   - You can read elements as `Object` (or cast them, though this is risky), but you cannot assume they are of type `Type`.

4. Type Safety for Writing:

   - The compiler ensures that only `Type` or its subtypes can be added to a structure with `? super Type`, preventing type mismatches.
   - Example:
     List<? super Integer> list = new ArrayList<Number>();
     list.add(42); // Safe: Integer is a subtype of Number
     list.add("Hello"); // Compile-time error: String is not a subtype of Integer


5. Flexible Method Parameters:

   - Lower-bounded wildcards make method signatures more flexible by allowing a range of supertypes, which is useful when you want to write to a
     collection that can accept `Type` objects.
   - Example:
     public void addNumbers(List<? super Number> list) {
         list.add(1);
         list.add(2.5);
     }
     - This method accepts `List<Number>`, `List<Object>`, etc., and allows adding `Number` or its subtypes (e.g., `Integer`, `Double`).

6. Inheritance Support:

   - Lower-bounded wildcards respect the inheritance hierarchy by allowing supertypes of `Type`, enabling polymorphic behavior.
   - Example: For `List<? super Integer>`, you can add `Integer` objects to `List<Number>` or `List<Object>`, as both can hold `Integer` instances.

7. Type Erasure Impact:
   - Due to type erasure, the wildcard `? super Type` is erased to `Type` at runtime, but the compiler enforces type safety for writes at compile time.
   - Example: A `List<? super Integer>` is treated as a `List<Integer>` at runtime, but the compiler ensures only `Integer` or its subtypes are added.

8. Safe Addition of Subtypes:

   - You can add objects of `Type` or any subtype of `Type` to a structure with `? super Type`, because the structure’s actual type is guaranteed
      to accept such objects.
   - Example:
     List<? super Number> list = new ArrayList<Object>();
     list.add(new Integer(1));
     list.add(new Double(2.5));


9. Use in Collections and APIs:

   - Lower-bounded wildcards are used in Java’s Collections API and libraries for methods that write to collections.
   - Example: `Collections.copy(List<? super T>, List<? extends T>)` uses `? super T` for the destination list to allow writing `T` objects.

10. Null is Always Safe:
    - You can add `null` to a structure with `? super Type`, as `null` is compatible with any type.

11. Limited Use in Return Types:

    - Lower-bounded wildcards are rarely used in return types because reading returns `Object`, which is often too broad to be useful.
    - They are primarily used in method parameters for writing.

12. Nested Wildcards:

    - Lower-bounded wildcards can be nested, though this can make code harder to read.
    - Example: `List<? super List<? super Integer>>` represents a list of lists, where each inner list can accept `Integer` or its subtypes.

---

    Why These Properties Matter

The properties of lower-bounded wildcards make them ideal for scenarios where:
- You need to write data to a generic structure that can accept `Type` or its subtypes.
- You want to write flexible methods that can operate on a range of supertypes (e.g., `List<Number>`, `List<Object>`).
- You want to ensure type safety when adding elements to a collection in a polymorphic hierarchy.

They align with the PECS principle, where `? super Type` is used for “consumer” roles (writing data) because it guarantees that the
 structure can accept `Type` or its subtypes.

---

### **Best Practices**
1. Use for Write-Only Operations**: Use `? super Type` when you need to add `Type` or its subtypes to a structure.
2. Follow PECS: Use `? super Type` for consumers (writing) and `? extends Type` for producers (reading).
3. Avoid Reading: Since reading returns `Object`, use `? super Type` only when writing is the primary goal.
4. Keep Code Readable: Avoid excessive nesting of wildcards to maintain clarity.
5. Combine with Upper-Bounded Wildcards When Needed: Use `? super Type` with `? extends Type` in methods like `Collections.copy`.

*/