package Java_Core;

import java.util.Scanner;

public class Java26_Using_Finally {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. for division of 10");
        int n=sc.nextInt();
        int m=10;
        int o=0;
        try{
            o= m/n;
            System.out.println(o);
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
        finally {
                    System.out.println("the value of o is " +o);
                }
            }
    }

/* The finally block ensures that a specific section of code executes no matter what happens in the try or catch blocks.
   Its primary purposes are:

1. Resource Cleanup: To release resources like file streams, database connections, or network sockets.
2. Guaranteed Execution: To execute code that must run regardless of whether an exception occurs or not.
3. Preventing Resource Leaks: To ensure resources are properly closed, even if an exception is thrown or a return statement is executed.

- How the finally Block Works
The finally block is executed in the following scenarios:

1. No exception occurs: If the try block executes successfully, the finally block runs after the try block completes.
2. An exception is thrown and caught: If an exception is thrown in the try block and caught in a catch block, the finally block
   runs after the catch block.
3. An exception is thrown but not caught: If an exception is thrown in the try block and not caught
   (e.g., no matching catch block or it’s an unchecked exception), the finally block still runs before the exception propagates
    up the call stack.
4. A return statement is executed: If the try or catch block contains a return statement, the finally block executes before the
   method returns.
5. System.exit() is called: The only case where finally does not execute is if System.exit() is called, as it terminates the JVM immediately.*/