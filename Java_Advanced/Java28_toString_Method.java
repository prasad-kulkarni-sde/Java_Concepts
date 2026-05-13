package Java_Advanced;
class toString_method{
    public String name ="prasad";
    public int id =50;
    @Override

    public String toString() {
        return "toString_method{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
public class Java28_toString_Method {
    public static void main(String[] args) {
        toString_method to= new toString_method();
        System.out.println(to);
        //if we wouldn't have overriden toString method, output for the code without that methopd would look like:
//        Java_Advanced.toString_method@6acbcfc0

    }
}

/*✅ What is toString() in Java?

     toString() is a method defined in the Object class, which is the parent class of every class in Java.It returns a string
      representation of an object. When you print an object, Java internally calls its toString() method.

   -   Need for the toString Method

1. Human-Readable Representation:

    i. The toString method is used to convert an object into a meaningful string representation that describes its state or content.
       This makes it easier for developers to understand the object when it is printed or logged.

    ii. For example, instead of seeing a cryptic memory address like ClassName@1a2b3c4d, you can define a toString method to
        return something like Person[name=John, age=30].

2. Debugging and Logging:

   i. When debugging or logging, toString provides a way to inspect the state of an object. Without an overridden toString,
      the default implementation in the Object class returns a string that is often not useful for debugging
      (e.g., ClassName@hashCode).

3. Default Behavior in Java:

   i. Many Java APIs and frameworks (e.g., System.out.println, StringBuilder, or logging libraries) implicitly call an object's
    toString method when they need to represent the object as a string. Customizing toString ensures these operations produce
     meaningful output.

4. Interoperability:

  i When objects are used in contexts like string concatenation (+ operator) or displayed in UI components, the toString method
    determines how the object is represented as a string.

5. Consistency:

  i. Overriding toString ensures that objects of your class provide consistent and meaningful output across different parts of
     an application.

 -   Usage of the toString Method

1. Default Implementation:

   i. The Object class provides a default toString implementation:
   eg-

   public String toString() {
       return getClass().getName() + "@" + Integer.toHexString(hashCode());
}

   ii. This returns a string consisting of the class name, an @ symbol, and the object's hash code in hexadecimal. For example:

   Object obj = new Object();
   System.out.println(obj.toString()); // Output: java.lang.Object@1a2b3c4d

2. Overriding toString:

   i. You can override the toString method in your class to return a custom string representation of the object. This is done by
      defining a method with the signature, just like in above-mentioned real code.

3. Common Use Cases:

    i. Printing Objects: When you pass an object to System.out.println, toString is called automatically.
   ii. String Concatenation: When an object is concatenated with a string using +, toString is invoked.
  iii. Logging: Logging frameworks like SLF4J or Log4j call toString when logging objects.
   iv. Debugging: Tools like debuggers often use toString to display object information.
    v. Collections: When printing collections (e.g., ArrayList, HashMap), the toString method of the contained objects is called to generate the string representation.

*/