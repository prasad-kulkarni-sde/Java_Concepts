package Java_Access_modifiers;
import  Java_Access_modifiers.Java12_Access_modifiers.checking_access;
class abc extends checking_access{
    void print(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
      //  System.out.println(d); see, private field not allowed
    }
}
public class Java13_access_modifiers_test {
    public static void main(String[] args) {
    abc ab= new abc();
    ab.print();
    }
}


// as you can see we've successfully imported and used fields having public, protected and default access modifier in same package