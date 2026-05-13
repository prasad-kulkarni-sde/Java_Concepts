package Java_Core;

class vehicle{
    void wheels(){
        System.out.println("I have wheels starting from 2 to 8");
    }
    void engine(){
        System.out.println("I can have small to large engine");
    }
}
class car extends vehicle{
    void wheels(){
        System.out.println("I have four wheels only");
    }
    void average(){
        System.out.println("I can provide average from 15-20 kmph");
    }
}

public class Java06_Dynamic_method_dispatch {
    public static void main(String[]args){
        vehicle maruti = new car();
        maruti.engine();
        maruti.wheels();

        /* here we can see that we can create new object of class in inheritance, by taking reference of Java_Core.base class and
           object of Java_Core.derived class
        // here after doing that functions of Java_Core.base class can be ran and not function of Java_Core.derived class
        // however, if there's function that's getting override, then function from Java_Core.derived class will run*/
    }
}
