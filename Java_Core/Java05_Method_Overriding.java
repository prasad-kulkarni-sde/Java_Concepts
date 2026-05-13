package Java_Core;

class base{
    void greet(){
        System.out.println("Hello, I'm Java_Core.base");
    }
}
class derived extends base {
    @Override
    void greet() {
        System.out.println("Hello, I'm Java_Core.derived");
    }

    void greet2() {
        System.out.println("greet2 here from dereived");
    }
}
public class Java05_Method_Overriding {
    public static void main(String[]args){
        derived d= new derived();
        base b= new base();
        b.greet();
        d.greet();
        d.greet2();
    }
}
