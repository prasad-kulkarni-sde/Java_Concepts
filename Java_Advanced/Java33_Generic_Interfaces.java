package Java_Advanced;

interface generic1<T> {

    public T add(T a);
    public T get(T b);
}

public class Java33_Generic_Interfaces<T> implements generic1<T> {
    private T a;
    private T b;
    @Override
    public T add(T a) {
        this.a=a;
        return a;
    }

    @Override
    public T get(T b) {
        this.b=b;
        return b;
    }

    public static void main(String[] args) {

        Java33_Generic_Interfaces <Boolean> gen_inter= new Java33_Generic_Interfaces<>();
        System.out.println(gen_inter.add(true));
        System.out.println(gen_inter.get(false));
    }
}


/*
    Key Properties for Generic Classes

    | Rule / Property                           | Explanation                                                          |
| ----------------------------------------- | -------------------------------------------------------------------- |
| ✅ **Type parameter in angle brackets**    | `T`, `E`, `K`, `V` etc. used for generalization                      |
| ✅ **One or more type parameters**         | `class MyClass<T, U, V>` is valid                                    |
| ❌ **You cannot use primitive types**      | Use wrapper classes like `Integer` instead of `int`                  |
| ✅ **Type is fixed at object creation**    | Once you write `new MyClass<Integer>()`, `T` is `Integer` everywhere |
| ❌ **Cannot create static generic fields** | Because `T` is tied to instance level, not class level               |
| ✅ **Can use generic types in methods**    | `public T getValue() { return value; }`                              |


   Key Properties for Generic Interfaces

   | Rule / Property                                      | Explanation                                                      |
| ---------------------------------------------------- | ---------------------------------------------------------------- |
| ✅ **Same syntax as classes**                         | `interface InterfaceName<T>`                                     |
| ✅ **Can be implemented with specific types**         | `class OrderedPair implements Pair<String, Integer>`             |
| ✅ **Can be used with lambdas**                       | Generic functional interfaces enable flexible lambda expressions |
| ❌ **No primitive types**                             | Same as classes: use wrapper classes                             |
| ✅ **Generic interfaces are often used in Java APIs** | Examples: `Comparable<T>`, `Comparator<T>`                       |
*/