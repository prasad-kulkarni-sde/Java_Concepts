package Java_Core;

import java.util.Scanner;

class Exp extends Exception{
    public String getMessage(){
        return "This class indicates exception";
    }
}
class abc123 {
    public int a;
    Scanner sc = new Scanner(System.in);
    int b = sc.nextInt();
    public float thr(int a) {
        return (float) a / b;
    }
}
public class Java25_Using_Throws{
    public static void main(String[] args) throws ArithmeticException, Exp {
       abc123 ab = new abc123();

        try {
            float x = ab.thr(-5);
            if (x < 0) {
                throw new Exp(); // Checked exception thrown
            } else {
                System.out.println("Result: " + x);
            }
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (Exp e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}

/*  Using try-catch is not always mandatory when using throw or throws in Java, but whether it’s required depends on the type
     of exception being thrown and how the code is structured.

     - When is try-catch Mandatory?

1. When a method throws a Checked Exception:

   If a method declares a checked exception using throws in its signature (e.g., throws IOException), the calling code must either:
       a. Catch the exception using a try-catch block.
       b. Declare the exception in its own method signature using throws.

2. When explicitly throwing a Checked Exception with throw:

   If your code uses throw to throw a checked exception, the method must either:
       a. Declare the exception with throws in the method signature.
       b. Handle it within a try-catch block inside the method.

3. When the compiler enforces exception handling:

   The Java compiler enforces handling of checked exceptions. If you call a method that declares a checked exception (via throws),
    you must either catch it or declare it in the calling method’s signature. Failing to do so will result in a compile-time error.

          - When is try-catch Not Mandatory?

1. When throwing or handling Unchecked Exceptions:

      Unchecked exceptions (subclasses of RuntimeException) do not need to be declared with throws or caught with try-catch.
      The compiler does not enforce handling them. The calling code can choose to catch the ArithmeticException, but it’s not required

2. When the exception is already handled in the method:

        If a method throws an exception but catches it internally using try-catch, there’s no need to declare throws or force
        the caller to handle it. Here, the caller doesn’t need to use try-catch because the exception is handled within the method.

3. When propagating exceptions up the call stack:

       If a method declares a checked exception with throws, the calling method can choose to propagate it further by declaring
       throws instead of catching it. Eventually, some method in the call stack (or the JVM) must handle the exception,
       or the program will terminate.

 -  Best Practices

1. Use try-catch for specific exception handling: Catch only the exceptions you expect and can handle meaningfully.

2. Propagate when appropriate: Use throws to let higher-level code handle exceptions if your method can’t deal with them logically.

3. Avoid catching unchecked exceptions unless necessary: Since they’re typically programming errors (e.g., NullPointerException),
   it’s often better to fix the root cause than catch them.

4. Document exceptions: Always use throws in the method signature for checked exceptions to make it clear to callers what
   exceptions they need to handle.*/