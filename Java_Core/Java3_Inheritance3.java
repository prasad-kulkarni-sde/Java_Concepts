package Java_Core;

public class Java3_Inheritance3 {
    public static class base{
        int a;
        int b;
        public void gett(int a, int b){
            this.a=a;
            this.b=b;
        }
        public void sett(int a, int b){
            System.out.println("value of a is "+a);
            System.out.println("value of b is "+b);
        }
    }
    static class derived extends base{
        int c;
        public void anyway(){
            System.out.println("I don't know why am I writing this");
        }
        public void sett(){
            System.out.println("it is copy of Java_Core.base's sett");
        }
    }
    public static void main(String[] args){
        base b= new base();
        b.gett(5,9);
        b.sett(b.a, b.b);
        derived d = new derived();
        d.sett();
        d.c=5;
        d.sett(5,d.c);
        d.anyway();



    }
}
