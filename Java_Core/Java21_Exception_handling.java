package Java_Core;

import java.util.Scanner;

public class Java21_Exception_handling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =10;
        System.out.println("Enter the no. through which you want to divide a");
        int b = sc.nextInt();
        try {
            int c=a/b;
            System.out.println(c);
        }
        catch (Exception e){
            System.out.println("There's an unexpected error as "+ e);
        }
        System.out.println("End of the program");

    }
}
/* - An exception is an event that disrupts the normal flow of a program during execution. It’s typically caused by errors like:

1. Dividing by zero (ArithmeticException)
2. Accessing an invalid array index (ArrayIndexOutOfBoundsException)
3. Trying to open a non-existent file (FileNotFoundException)
4. Null pointer dereference (NullPointerException)
5. Java represents exceptions as objects, derived from the Throwable class, which has two main subclasses:
        a) Error: Represents serious issues that a program usually cannot recover from, e.g., OutOfMemoryError or StackOverflowError.
                   These are typically not caught or handled.
        b) Exception: Represents recoverable issues, e.g., IOException, SQLException. These are the focus of exception handling.

 - Types of Exceptions in Java

Java exceptions are categorized into two types based on when they are checked:

1. Checked Exceptions
       Definition: These are exceptions that the compiler forces the programmer to handle at compile time.
                   They are checked at compile time, meaning you must either catch them or declare them in the method’s throws clause.
       Examples:
                    i) IOException: Thrown when an I/O operation (e.g., reading/writing a file) fails.
                    ii) SQLException: Thrown when database operations fail.
                    iii) FileNotFoundException: Thrown when trying to access a non-existent file.
                    iv) ClassNotFoundException: Thrown when a class is not found during reflection.

        Usage: Checked exceptions are typically used for recoverable conditions outside the programmer’s immediate control,
               like file or network operations.

2. Unchecked Exceptions

         Definition: These are exceptions that are not checked at compile time. The compiler does not force you to handle
                     them, and they typically indicate programming errors.

         Examples:
                   i)NullPointerException: Thrown when accessing a method or field on a null object.
                   ii)ArrayIndexOutOfBoundsException: Thrown when accessing an invalid array index.
                   iii)ArithmeticException: Thrown for invalid arithmetic operations, like division by zero.
                   iv)IllegalArgumentException: Thrown when a method receives an invalid argument.
                   v) ClassCastException: Thrown when an invalid type cast is attempted.

         Usage: Unchecked exceptions usually arise due to logical errors in the code, and fixing the code is often the best solution.

- 4. Try-Catch Block

        The try-catch block is the primary construct for handling exceptions in Java. It allows you to define a block
         of code that might throw an exception (try) and a block to handle the exception if it occurs (catch).

         1. try: Contains the code that might throw an exception.
         2. catch: Specifies the exception type to catch and the code to handle it. Multiple catch blocks can handle different
                   exception types.
         3. finally: (Optional) Contains code that executes regardless of whether an exception occurs (e.g., closing resources).
                      It runs even if the try or catch block contains a return statement.
 */