package Java_Core;
import Java_Access_modifiers.Java12_Access_modifiers.checking_access;

class acc_test extends checking_access {
    void print2(){
        System.out.println(a);
       // System.out.println(b);  as we can see, it ain't running in another package, even it's a subclass of checking access as its access modifier is default
        System.out.println(c);
       // System.out.println(d);  as we can see, it ain't running in another package, even it's a subclass of checking access as its access modifier is default
    }
}

public class Java14_Access_modifier_test_different_package {
    public static void main(String[] args) {
       acc_test ac= new acc_test();
       ac.print2();

        checking_access a = new checking_access();
        System.out.println(a.a);  // we can also access public field throughout the world
    }

}
