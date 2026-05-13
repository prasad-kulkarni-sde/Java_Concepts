package Java_Advanced;

class No_generic{
    <T> No_generic(T a, T b){
        System.out.println("Value of a is " +a +" and b is "+ b);  //we can use generic constructor for non-generic classes
    }
}
public class Java32_Generics <T,T1> {
    private final T id;
    private final T1 name;
    Java32_Generics(T id, T1 name){
        this.id= id;
        this.name= name;
    }

    public T getId() {
        return id;
    }

    public T1 getName() {
        return name;
    }


    public static void main(String[] args) {
        Java32_Generics <Integer, String> gen= new Java32_Generics<>(32, "Prasad");
        System.out.println(gen.getId());
        System.out.println(gen.getName());

        Java32_Generics<Float, Boolean> gen2= new Java32_Generics<>(1.32f,true);
        System.out.println(gen2.getId());
        System.out.println(gen2.getName());

        No_generic non= new No_generic("Prasad",45);
    }

}


/* Naming conventions

   Type parameters are placeholders for actual types (e.g., T, K, V).
   1. T - For one type (general type parameter)
   2. E - For elements in collections
   3. K - Key (Used in maps)
   4. V - Value (Used in maps)
   5. N - Number (used for numeric types) */

/*

  1. Generics allow you to define classes, interfaces, and methods with a placeholder for the type(s) they will operate on. These
     placeholders, called type parameters, are replaced with actual types when the code is used. For example, instead of using raw
     types like ArrayList to store objects of any type (requiring casting), you can use ArrayList<String> to specify that the list
     will only hold String objects.

     The primary goals of generics are:

       i. Type Safety: Ensure that only the specified type is used, catching errors at compile time.
      ii. Code Reusability: Write flexible, reusable code that works with different types.
     iii. Eliminate Casting: Avoid explicit type casting when retrieving elements from generic collections.

   2. Generics use type parameters, which are specified in angle brackets (<T>).

        i. Generic Class

             a. A generic class is defined with a type parameter after the class name.
             b. T is a type parameter (a placeholder for a type).
             c. When using the class, you specify the actual type: Box<String> stringBox = new Box<>();

        ii. Generic Method

             a. A generic method declares a type parameter before the return type.
             b. The <T> before the return type (void) indicates that this is a generic method.
             c. You can call it with any array type: printArray(new Integer[]{1, 2, 3}); or printArray(new String[]{"a", "b"});.

        iii. Generic Interface

             a. A generic interface is similar to a generic class.
             b. Example implementation: class MyPair<K, V> implements Pair<K, V> { ... }    */