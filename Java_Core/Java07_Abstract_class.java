package Java_Core;


abstract class headphones{
     int a;
    headphones(){
        System.out.println("I'm a default constructor");
    };
    headphones(int a){
        this.a=a;
        System.out.println("Parameterized constructor here +"+a);
    };
    abstract void music();
    abstract void charging();
    abstract void wire();
    void greeting(){
        System.out.println("Hello moto");
    }
}
class wired extends headphones{

    wired(int a){
        super(a);
        System.out.println("this is child's constructor +"+5);
    }

    @Override
    void music(){
        System.out.println("It does have music facility");
    }
    @Override
    void charging(){
        System.out.println("it does not require charging");
    }

    @Override
    void wire() {
        System.out.println("it does have wire");
    }
}

public class Java07_Abstract_class {
    public static void main(String[]args){
        headphones boat = new wired(5);
        boat.charging();
        boat.greeting();
        boat.music();
        boat.wire();




    }
}
/* abstract means khayali pulav -- having existence only in thoughts not physically
1. abstract class contain abstract methods without implementations (music, wire, charging) or normal method with implementations (greeting)
2. abstract class works as template, any class that is inheriting abstract class must implement (override) abstract methods present
   in that abstract class
3. if child class does not want to implement all abstract methods, it can make it's class abstract
4. abstract class cannot have object but can have reference like above used
 */