package Java_Advanced;
interface payment{
     void pay(int a);
}
public class Java48_Anonymous_class {
    private int a;
    Java48_Anonymous_class(int a){
        this.a=a;
    }
    void process_payment(payment Payment){
        Payment.pay(this.a);
    }
    public static void main(String[] args) {
        Java48_Anonymous_class jva= new Java48_Anonymous_class(25000);
        jva.process_payment(new payment() {
            @Override
            public void pay(int a) {
                System.out.println("Payment of Rs."+a+" Successfully received.....");
            }
        });

        Java48_Anonymous_class jva2= new Java48_Anonymous_class(50000);
        jva2.process_payment(new payment() {
            @Override
            public void pay(int a) {
                System.out.println("Payment of Rs."+a+" Successfully received. Thank you for banking with us : )");
            }
        });

    }
}

/*
      1. An anonymous class in Java is a special type of inner class that is defined and instantiated in a single expression without
         a name. It is typically used for one-time use cases where you need to create an object of a class or interface with specific
         behavior, often for implementing interfaces or extending classes inline. Anonymous classes are closely related to anonymous
         inner classes, as they are inherently inner classes (non-static) defined within a method or block, tied to an instance
          of the enclosing class.

      2. You can use anonymous classes as subclasses of both:

            i. Abstract classes, and
            ii. Concrete (normal) classes.

          This is one of the most powerful uses of anonymous classes in Java — to instantiate an abstract class or override methods
           of a class/interface without having to write a separate named subclass.

     3. When you create an anonymous class by extending a normal (non-abstract) class, you can:

✅ 1. Override existing methods
You can override any non-final method of the parent class.

✅ 2. Add new methods
Yes, but with a big caveat (explained below ⬇️).

✅ 3. Access fields (private/public) of parent class
Yes, but:

Direct access depends on visibility (private, protected, etc.)

You usually access private fields via public/protected getters or methods, unless you're inside the same class or package
 (in case of package-private).
*/
