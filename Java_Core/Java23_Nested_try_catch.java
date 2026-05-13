package Java_Core;

import java.util.Scanner;

public class Java23_Nested_try_catch {
    public static void main(String[] args) {
        int [] arr= new int[]{1,2,6,7,8,9,2,4};
        System.out.println("Enter the array index that you want operate against ");
        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("Enter the number that you want divide array element with ");
        int b= sc.nextInt();
        try {
            System.out.println("It is outside try-catch");
            try {
                System.out.println("It is inside try-catch");
                int d= arr[a]/b;
                System.out.println("Result is "+d);
            } catch(ArrayIndexOutOfBoundsException e){

                System.out.println("Array index was out of bounds");
                System.out.println("It is level 2");
            }
        } catch (ArithmeticException e){
            System.out.println("It is level 1");
            System.out.println("Arithmetic error occurred");
        }

    }
}

/*2. The Error Class
     The Error class is a direct subclass of Throwable and represents serious problems that a reasonable application should not
      try to catch. Errors typically indicate issues that are outside the control of the program, such as JVM failures
      or system-level problems.

   - Key Characteristics of Error
         1. Unchecked: Errors are not checked at compile-time, meaning the compiler does not require you to handle or declare them.
         2. Unrecoverable: Errors usually indicate conditions from which recovery is not feasible (e.g., running out of memory).

   - Examples:
         1. OutOfMemoryError: Thrown when the JVM cannot allocate more memory.
                              Example: Creating an excessively large array (int[] arr = new int[Integer.MAX_VALUE]);.
         2. StackOverflowError: Thrown when the call stack overflows, often due to infinite recursion.
         3. NoClassDefFoundError: Thrown when a class definition is missing at runtime.
                                  Example: A required class is not found in the classpath.
         4. VirtualMachineError: Thrown for critical JVM issues (e.g., OutOfMemoryError is a subclass).
         5. LinkageError: Thrown for issues related to class loading or linking (e.g., IncompatibleClassChangeError).

    - When to Handle Error:

         1. Errors are rarely caught because they indicate severe, often unrecoverable issues.
         2. In rare cases, you might catch an Error for logging or cleanup before termination, but this is uncommon.

  - Errors are typically handled by the JVM or system, not the application. Catching Error is discouraged unless you have
    a specific reason (e.g., logging for diagnostics).           */

/* 3. The Exception class

        It is the other direct subclass of Throwable and represents conditions that a program might want to
        catch and handle. Exceptions are used for errors that are recoverable or manageable within the application.

   - Key Characteristics of Exception
       1. Subdivided into Checked and Unchecked Exceptions:

          A. Checked Exceptions: Subclasses of Exception (but not RuntimeException). The compiler enforces handling or
                                 declaring these exceptions.
          B. Unchecked Exceptions: Subclasses of RuntimeException (which extends Exception). These are not checked at compile-time.

       2. Recoverable: Exceptions represent issues that can often be handled to allow the program to continue running.

       3.Examples:
          i. Checked Exceptions:
              a. IOException: Thrown during I/O operations (e.g., file not found, network issues).
                               Example: new FileInputStream("nonexistent.txt"); throws FileNotFoundException.
              b. SQLException: Thrown for database-related errors.
              c. ClassNotFoundException: Thrown when a class is not found during reflection.

         ii. Unchecked Exceptions (RuntimeException):
              a. NullPointerException: Thrown when accessing a method or field of a null object.
                                       Example: String s = null; s.length();
              b. ArrayIndexOutOfBoundsException: Thrown when accessing an invalid array index.
                                       Example: int[] arr = new int[3]; arr[5] = 10;
              c. ArithmeticException: Thrown for arithmetic errors (e.g., division by zero).
                                       Example: int result = 10 / 0;
              d. IllegalArgumentException: Thrown when a method receives an invalid argument.
                                       Example: Thread.sleep(-1);

        iii.  Handling Exceptions

              Checked Exceptions: Must be caught in a try-catch block or declared in the method signature using throws.
              Unchecked Exceptions: Optional to handle, but catching them can prevent program crashes.*/