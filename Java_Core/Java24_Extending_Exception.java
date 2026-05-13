package Java_Core;

import java.util.Scanner;

class Myexc extends Exception{
    @Override
    public String toString() {return  "I've caught exception";}

    @Override
    public String getMessage(){
        return  "That's the whole and sole message";
    }
}
public class Java24_Extending_Exception {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. that you want ");
        int a = sc.nextInt();
        if (a>45){
            try{
                throw new Myexc();
            }catch(Exception e){
                System.out.println(e);
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        } else if (a<=0) {
            try{
                throw new ArithmeticException("Arith Exception");
            }catch(Exception e){
                System.out.println(e);
            }

        } else{
            System.out.println("code ran perfectly and result is "+ a + "/"+ a +" which is "+a/2);
        }
    }
}

// The exceptions for which we're forced by the compiler to use throws or try-catch are checked exceptions.

/* What are Custom Exceptions?

         Custom exceptions are classes that extend Throwable (or its subclasses, typically Exception or RuntimeException) to
         represent specific error conditions in your application. They improve code readability and maintainability by
         providing meaningful error messages and context.

        1. Checked Custom Exceptions: Extend Exception. Must be declared in the method signature with throws or handled
                                      in a try-catch block.
        2. Unchecked Custom Exceptions: Extend RuntimeException. No compile-time checking is required.

   - Methods Related to Custom Exceptions

         Custom exceptions inherit methods from the Throwable class (the root class of Exception and RuntimeException).
         Below are the key methods commonly used with custom exceptions:

1. getMessage():
Purpose: Returns the detail message string of the exception, set via the constructor.
Signature: public String getMessage()

2. toString():
Purpose: Returns a string representation of the exception, typically including the class name and the message (from getMessage()).
Signature: public String toString()

3. getCause():
Purpose: Returns the cause of the exception (another Throwable that caused this one) or null if no cause was set.
Signature: public Throwable getCause()

4. printStackTrace():
Purpose: Prints the stack trace of the exception to the standard error stream, showing the sequence of method calls leading to the exception.
Signature: public void printStackTrace()

5. getStackTrace():
Purpose: Returns an array of StackTraceElement objects representing the stack trace, useful for programmatic analysis.
Signature: public StackTraceElement[] getStackTrace()

6. initCause(Throwable cause):
Purpose: Sets the cause of the exception after creation, if not already set via the constructor.
Signature: public Throwable initCause(Throwable cause)

7. Custom Methods:
You can add custom methods to your exception class to provide additional context.*/

/* Throw Keyword

        The throw keyword is used to explicitly throw an exception in Java. It is followed by an instance of a Throwable
         (or its subclass, such as a custom exception). The thrown exception can then be caught in a try-catch block or
          propagated up the call stack.

      - Key Points about throw
             1. Only objects of type Throwable (or its subclasses Error or Exception) can be thrown.
             2. You can throw both checked and unchecked exceptions.
             3. The throw statement interrupts the normal flow of execution and transfers control to the nearest catch block
                that can handle the exception type.*/