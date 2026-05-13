package Java_Core;

import java.util.Scanner;

public class Java22_Specific_Exceptions {
    public static void main(String[] args) {
        int[]arr= new int[]{1,5,6,9,8,7,4,5};
        System.out.println("Enter the array index that you want to operate on ");
        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("Enter the number that you want to divide array index with ");
        int b = sc.nextInt();
        try {
           int c= arr[a]/b;
            System.out.println("the resultant number is "+c);
        }
        catch (ArrayIndexOutOfBoundsException m){
            System.out.println("Exception occurred: Array Index Out of Bounds");
        }
        catch (ArithmeticException m){
            System.out.println("Exception occurred: Arithmetic Exception");
        }
        catch (Exception n){
            System.out.println("Some Other Exception occurred");
        }
    }
}

/*  In Java, the Throwable class is the root class of the exception hierarchy, serving as the superclass for all errors and exceptions.
    It is defined in the java.lang package and is the base class for any object that can be thrown using the throw statement and
    caught using a try-catch block. The Throwable class has two direct subclasses: Error and Exception, which categorize different
    types of issues that can occur during program execution.

    1. The Throwable Class
         The Throwable class is the top-level class in Java’s exception hierarchy. It represents any object that can be
         thrown and caught during exception handling. Only objects that are instances of Throwable (or its subclasses) can be
         thrown by the throw statement or caught in a try-catch block.

       - Key Characteristics of Throwable
           - Package: java.lang
           - Direct Subclasses: Error and Exception
           - Constructors:
                  i) Throwable(): Creates a Throwable object with no message or cause.
                  ii) Throwable(String message): Creates a Throwable with a specified error message.
                  iii) Throwable(String message, Throwable cause): Creates a Throwable with a message and a cause
                                                                   (another Throwable that caused this one).
                  iv) Throwable(Throwable cause): Creates a Throwable with a specified cause.

         - Key Methods:
                  i)   String getMessage(): Returns the detail message of the Throwable.
                  ii)  Throwable getCause(): Returns the cause of the Throwable or null if none.
                  iii) void printStackTrace(): Prints the stack trace to the standard error stream, showing the sequence of
                                               method calls leading to the exception.
                  iv)  StackTraceElement[] getStackTrace(): Returns an array of stack trace elements for debugging.
                  v) Throwable initCause(Throwable cause): Initializes the cause of the Throwable (if not already set).
                  vi) String toString(): Returns a string representation of the Throwable, including its class name and message.

         - Role of Throwable

                 1. Acts as the common ancestor for all exceptions and errors.
                 2. Provides methods to store and retrieve information about the error (e.g., message, cause, stack trace).
                 3. Enables exception chaining, where one Throwable can specify another as its cause (introduced in Java 1.4).*/