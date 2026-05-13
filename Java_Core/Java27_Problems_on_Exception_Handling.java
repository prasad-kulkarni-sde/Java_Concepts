package Java_Core;

import java.util.InputMismatchException;
import java.util.Scanner;

//Prob.1 java Program to demonstrate syntax, logical and runtime error
class Prob1 {
    int a =5;
    //int b=2 --- here syntax ";"is missing so it's a syntax error
    int i=0;
    void Logical_error()    {
        while (i > a) {
            System.out.println(i);   // Here, i is smaller than a so there's logic error hence, nothing will print
        }
    }
    public void Runtime_error(int a, int b){
         int c= a/b;                             // here, if b is entered 0, runtime error would occur
        System.out.println(c);
    }

}

/*Prob2. Java program that return hehe in illegal Argument exception, haha during arithmetic exception and hauhau in Input
         mismatch exception */
class Prob2 extends Exception {
    public void Invalid_input_Excep(int a){
        Scanner ssc = new Scanner(System.in);
        System.out.println("Enter the no. that you want to divide a from ");
        int b = ssc.nextInt();
        if (b<0){
            System.out.println();
            throw new IllegalArgumentException("Hehe");
        }
        System.out.println(a/b);
    }
}

// Prob 3. Java program that allows you to keep accessing an array until valid index is given, if max entries 5 exceed, print error
class Prob3 extends Exception {
    public void queries() throws Prob_4 {
        int[] arr = new int[]{1, 2, 3, 4, 5};
        int q = 5;
        while (q > 0) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the index that you want to access");
            int i = sc.nextInt();
            try {
                System.out.println(arr[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array out of bounds you idiot");
                break;
            }
            q--;
            if (q==0){
                throw new Prob_4();}

            }
        }
    }
class Prob_4 extends Exception{
        public String toString(){
            return "Custom Exception Occured";
        }
    }

public class Java27_Problems_on_Exception_Handling  {
    public static void main(String[] args) throws ArithmeticException, Prob_4 {
        Prob1 pro1= new Prob1();

        try{

         pro1.Runtime_error(5,2);}
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception Occurred");
        }
        finally {
            System.out.println("Value of a and b was given something unnatural if code did not run, if code ran, it was normal");
        }
//--------------------------------------------------------------------------------------------------------------------------
       Prob2 pro2= new Prob2();
        try{
        pro2.Invalid_input_Excep(3);}
        catch(ArithmeticException e){
            System.out.println("Haha");
        }
        catch(InputMismatchException e){
            System.out.println("Hauhau");
        }

//--------------------------------------------------------------------------------------------------------------------------
        Prob3 pro3 = new Prob3();
        pro3.queries();
    }
}




/* ✅ 1. IllegalArgumentException
This exception is thrown when a method receives an argument that is not valid or is inappropriate, even though it is not null.

🔸When does it occur?
When the argument passed to a method doesn't meet the expected condition or format.

 2. NullPointerException (NPE)
This exception is thrown when your code tries to use a null object reference, like accessing a method or field of a null object.

🔸When does it occur?
Calling a method on a null object

Accessing fields of a null object

Using null in places where an object is required (e.g., array[null])

3. ✅ What is InputMismatchException?
   InputMismatchException is a runtime exception in Java that is thrown by the Scanner class when the input doesn’t match
     the expected type.

*/