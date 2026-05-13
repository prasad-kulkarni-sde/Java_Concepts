package Java_Advanced;

public class Java31_Wrapper_Classes {
    public static void main(String[] args) {
        Integer i= 5;
        Integer o=50;
        System.out.println("max value is "+Integer.max(i,o)); // getting max value
        System.out.println("min value is "+Integer.min(i,o)); // getting min value
        System.out.println("binary conversion looks like "+Integer.toBinaryString(i));   // converting into binary
        System.out.println(i.hashCode());   /// getting hashcode
        System.out.println(o.hashCode());
        System.out.println(i.equals(o)); // checking if they're equal

        String a= "454";
        System.out.println(Integer.valueOf(a));
        Integer m= Integer.valueOf(0); //autoBoxing
        int i1 = o.intValue();// unboxing


    }
}

/*  What is a Wrapper Class?

-  In Java, wrapper classes are used to wrap primitive data types into objects. This is useful because:

1. Java is an object-oriented language, and some APIs (like collections) only work with objects, not primitives.
2. Wrapper classes provide utility methods to work with the data.
3. They support features like autoboxing and unboxing.

| Primitive Type | Wrapper Class |
| -------------- | ------------- |
| `byte`         | `Byte`        |
| `short`        | `Short`       |
| `int`          | `Integer`     |
| `long`         | `Long`        |
| `float`        | `Float`       |
| `double`       | `Double`      |
| `char`         | `Character`   |
| `boolean`      | `Boolean`     |


✅ Autoboxing
Java automatically converts a primitive to its wrapper class.

✅ Unboxing
Java automatically converts a wrapper object to a primitive.


🛠️ When are Wrapper Classes Useful?
    1. Working with collections like ArrayList<Integer>, which can't store primitives.
    2. Performing null checks (primitives can't be null).
    3. Converting String to number and vice versa.
    4. Using utility methods provided in the class.

 Notes:

    1. Wrapper classes are immutable.
    2. Integer has a special caching range from -128 to 127, so equality (==) works only within that range.




*/