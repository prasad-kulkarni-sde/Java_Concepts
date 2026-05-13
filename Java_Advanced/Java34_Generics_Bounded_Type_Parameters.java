package Java_Advanced;

class first_bound <T extends Number> {
    private T a;
    private T b;

    public first_bound(T a) {
        this.a = a;
        System.out.println(a);
    }
}

interface Generic_interface{
    void set(int a);
}

class my_value extends Number implements Generic_interface{
    private  int value;
    @Override
    public void set(int value) {
    this.value=value;
    }

    @Override
    public int intValue() {
        return value;
    }

    @Override
    public long longValue() {
        return 0;
    }

    @Override
    public float floatValue() {
        return 0;
    }

    @Override
    public double doubleValue() {
        return 0;
    }
}
class second_bound <T extends Number & Generic_interface> {
   private int item;
    public second_bound(int item){
        this.item=item;
    }
    public void display(){
        System.out.println(item);
    }
}



public class Java34_Generics_Bounded_Type_Parameters{


    public static void main(String[] args) {
       first_bound <Integer> fir= new first_bound<>(5);
       first_bound <Float> fir1= new first_bound<>(1.5f);

       my_value myv= new my_value();
       second_bound<my_value> sec= new second_bound<>(45);
       sec.display();
       myv.set(15);


    }
}


/*  1. I can't use fields in Generic Interfaces because Interface fields are not instance variables as they're public,
       static and final by default
    2. That means: You’re not allowed to have instance variables in interfaces.
    3. You also can’t assign non-constant values, or values based on type T (which is generic and unknown at compile-time).

| Context               | Can you use `T a;`? | Why?                                                |
| --------------------- | ------------------- | --------------------------------------------------- |
| Generic **interface** | ❌ No                | Fields in interfaces are `public static final` only |
| Generic **class**     | ✅ Yes               | Class allows instance variables                     |



| Type                            | Declared in...          | Belongs to...                | Example             |
| ------------------------------- | ----------------------- | ---------------------------- | ------------------- |
| **Instance variable**           | Class (outside methods) | Each object                  | `String name;`      |
| **Static variable**             | Class (with `static`)   | Class itself (shared)        | `static int count;` |
| **Final constant in interface** | Interface               | Interface (shared, constant) | `int MAX = 100;`    |


These are the numeric wrapper classes in Number class:

Character, String are not numbers, hence not allowed in Number class

Wrapper Class	Inherits from Number?
Byte	              ✅ Yes
Short	              ✅ Yes
Integer	              ✅ Yes
Long	              ✅ Yes
Float	              ✅ Yes
Double	              ✅ Yes*/



/* Key Properties of Bounded type parameters


 ✅ Key Properties
Rule / Property	                                      Explanation
✅ Upper bound with extends	                      T extends Number allows Integer, Double, etc.
✅ You can chain multiple bounds	              T extends Number & Comparable<T>
❌ Can’t use both extends and super	              Only one extends with interfaces
❌ Only one class in multiple bounds	          The first type must be a class; rest must be interfaces
✅ Enables access to superclass methods	          You can call num.doubleValue() if T extends Number
✅ Generic methods can also be bounded	          public <T extends Comparable<T>> T max(T a, T b)


✅ Quick DOs & DON'Ts Summary

| ✅ DOs                                                   | ❌ DON'Ts                                     |
| ------------------------------------------------------- | -------------------------------------------- |
| Use diamond operator (`<>`)                             | Use raw types (e.g., `List list`)            |
| Use wrapper types (`Integer`)                           | Use primitives (`int`, `double`)             |
| Use bounds when you want limits                         | Declare static members with generics         |
| Use meaningful type names (`T`, `K`, `V`)               | Overcomplicate with unnecessary type params  |
| Use wildcards in method args when flexibility is needed | Avoid wildcard in return types unless needed |

*/